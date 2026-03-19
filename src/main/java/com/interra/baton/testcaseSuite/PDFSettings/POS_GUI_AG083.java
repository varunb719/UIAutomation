package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG083 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that \"Report Statistics\" section is shown correctly in PDF.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG083");
	}

	public POS_GUI_AG083(Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG083.", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		
		/*Import Testplan*/
		ArrayList<String> tpList = new ArrayList<String>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+ "batonDump"+File.separator+"TestPlan"+File.separator+"All_LogsAndChecksEnabled_Testplan.xml";
		tpList.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\GXFStreams\\trailer.gxf";
		Folders.accessFolders().scheduleTask(Path, "All_LogsAndChecksEnabled_Testplan", "none");

		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(Path, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		
		Map<Integer, Map<String, String>> StaticalData = RMLParser.accessRMLParser().parseReportStatistics(rml_filename);
		System.out.println(StaticalData);
		int flag = 0;
		for (Integer key : StaticalData.keySet()) {
			if(StaticalData.get(key).get("Item").equals("Audio Quality")) {
				flag ++;
			}
			if(StaticalData.get(key).get("Item").equals("Video Quality")) {
				flag ++;
			}
			if(StaticalData.get(key).get("Item").equals("Images")) {
				flag ++;
			}
		}
		TLM.accessTLM().addReport(
				" [ POS_GUI_AG083 ] : Statical data is showing in the PDF ...", 1, "EQ", flag , 3);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}

	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG083 ..... ",
				1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("All_LogsAndChecksEnabled_Testplan", null);
	}

}
