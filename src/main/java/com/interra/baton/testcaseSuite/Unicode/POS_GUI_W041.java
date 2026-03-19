package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W041 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that PDF report is generated for streams scheduled by profiler if streams are named in Unicode characters.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W041");
	}

	public POS_GUI_W041 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W041.",1);
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+ "/BatonDump/TestStreams/UniCodeMP3/";
		Browser.getBrowserInstance().delay(4);;
		Folders.accessFolders().profileTask(Path + "¥«¹«§.mxf", new String[] { "ALL" });
		//clear folder
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		System.out.println(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		/** Wait for profiling. **/
		Browser.getBrowserInstance().delay(20);
		Profiler.accessProfiler().gotoProfiler();
		WebUtility.accessWebUtility().refreshBrowser();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().clickOnMoreOptionsActionForTask("1", "PDF Report");
		Browser.getBrowserInstance().delay(30);
		
		HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(path+File.separator+"¥«¹«§_mxf.pdf");
		System.out.println(pdfData.get("text").contains("¥«¹«§.mxf"));
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_F495 ] :  PDF report is generated for streams scheduled by profiler if streams are named in Unicode characters....",
				1, "EQ", pdfData.get("text").contains("¥«¹«§.mxf") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W041.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		//clear folder
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}
