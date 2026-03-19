package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S598 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Rating should be shown in the report if Rating check is disabled in Exclude following sections from PDF and XLS reports");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S598");
	}

	public POS_GUI_S598(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S598", 1);
		ArrayList<String> TPNameArr = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\MXF_AllLogsFeatureEnabled.xml";
		TPNameArr.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TPNameArr, null);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Copy_Template", "copy",
				null);
		
		JSONObject changeMap = new JSONObject();
		JSONObject innerMap = new JSONObject();
		innerMap.put("Report Rating", false);
		changeMap.put("exclude_from_pdf_and_xls", innerMap);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"MXF_AllLogsFeatureEnabled","Normal");
		Browser.getBrowserInstance().delay(2);
		
		String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(mediaFilePath, null);
		
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		
		RestApiCaller.accessRestApiCaller().reviewButtonAction("Start Review", taskID);
		Browser.getBrowserInstance().delay(4);

		RestApiCaller.accessRestApiCaller().addReportComment(taskID, "my comment" , "4");
		RestApiCaller.accessRestApiCaller().reviewButtonAction("Finish Review", taskID);
		
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Copy_Template");
		
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContents);
		int flag = 0;
		for (String key : tableOfContents.keySet()) {
			if(key.contains("Rating"))
				flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S592 ] : PDF is not showing [Rating].....", 1, "EQ",flag, 1);

		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
		Map<String, Map<Integer, List<Object>>> xlsDataMap = SuiteUtility.accessSuiteUtility()
				.readExcelAsMap(FolderName + File.separator + new File(mediaFilePath).getName() + ".xls");
		System.out.println(xlsDataMap.get("Comments and Rating"));
		flag = 0;
		for (Integer num : xlsDataMap.get("Comments and Rating").keySet()) {
			for (int i = 0; i < xlsDataMap.get("Comments and Rating").get(num).size(); i++) {
				if(xlsDataMap.get("Comments and Rating").get(num).get(i).toString().equals("my comment")) {
					flag = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S596 ] : XLS is showing  [The chroma format of the video does not match the specified criteria.]without comment.....", 1, "EQ",
				flag, 1);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S598 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null); 	 
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("MXF_AllLogsFeatureEnabled", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}
}
