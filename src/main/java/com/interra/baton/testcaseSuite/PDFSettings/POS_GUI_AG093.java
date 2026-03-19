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

public class POS_GUI_AG093 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify rating should be displayed properly in PDF report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG093");
	}

	public POS_GUI_AG093(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG093", 1);
		ArrayList<String> TPNameArr = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\MXF_AllLogsFeatureEnabled.xml";
		TPNameArr.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TPNameArr, null);
		
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"MXF_AllLogsFeatureEnabled","Normal");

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

		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(mediaFilePath, "Task", "Detailed Report");
		
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContents);
		int flag = 0;
		for (String key : tableOfContents.keySet()) {
			if(key.contains("Rating"))
				flag = 1;
		}
		TLM.accessTLM().addReport(
				" [ SETTINGS | POS_GUI_S592 ] : PDF is not showing [Comments and Ratings].....", 1, "EQ",flag, 1);
		
	}
	

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG093 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("MXF_AllLogsFeatureEnabled", null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}
}
