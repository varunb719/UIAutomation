package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG069 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that PDF,XLS reports open successfully when \"Audio Program Configuration\" is applied.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG069");
	}

	public POS_GUI_AG069(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase Garima
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG069.", 1);
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump\\TestPlan\\POS_GUI_AG069.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		String folderPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "/Baton Customer/JIRA/Viacom/BTN-18200/KUNGFUPANDA_OPEN.mxf";
		Folders.accessFolders().scheduleTask(Path, "POS_GUI_AG069", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		Map<String, List<String>> tableOfContent = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
				"EQ", tableOfContent.keySet().size(), 17);
		
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		String xlsPath = folderPath+File.separator+"KUNGFUPANDA_OPEN.mxf.xls";
		Map<String, Map<Integer, List<Object>>> xlsData = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsPath);
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : XLS data is present   ..... ", 1,
				"EQ", xlsData.keySet().size(), 14);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG069 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("POS_GUI_AG069", null);
	}

}
