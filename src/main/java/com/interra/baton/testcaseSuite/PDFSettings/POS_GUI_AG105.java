package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG105 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that \"Compact Report\" shown in PDF report is correct for Package stream");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG105");
	}

	public POS_GUI_AG105(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG105", 1);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\OnlyBlockiness_WarningTestPlan.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + "\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\StreamsForQualityChecks\\InternallyGenerated\\VideoQualityChecks\\Blockiness\\Cartoon.m2v";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "OnlyBlockiness_WarningTestPlan");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		
		RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Compact Report");
		WebUtility.accessWebUtility().refreshBrowser();
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(20);
		Map<String, List<List<String>>> data = new TreeMap<String, List<List<String>>>();
		String pdfFilePath = downloadFolderPath + File.separator + "Cartoon_m2v.pdf";
		
		try {
			data = SuiteUtility.accessSuiteUtility().extractTablesToJson(pdfFilePath);
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
		}
		
		System.out.println(data.get("table_8").get(1).toString());
		TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S581 ] :  Warnings for Blockiness should be shown here...", 1, "EQ", data.get("table_8").get(1).toString().contains("Blockiness, Warning")? 1: 0, 1);
        
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG105 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(Browser.getBrowserInstance().getDownloadFolderPath());
	}
}
