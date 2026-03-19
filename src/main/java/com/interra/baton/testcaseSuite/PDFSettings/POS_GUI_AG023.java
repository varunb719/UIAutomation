package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG023 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that the layout of the PDF changes when report template is changed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG023");
	}

	public POS_GUI_AG023(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG023", 1);
		String Path =SuiteUtility.accessSuiteUtility().getFTPLocation() +"TestStreams/MXF/¥«¹«§.mxf";
		Folders.accessFolders().scheduleTask(Path,"Material eXchange Format (MXF) Test Plan","null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
		Map<String, List<String>> tableOfContent  = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContent.keySet().size());
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
				"EQ", tableOfContent.keySet().size(), 7);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
		rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Detailed Report");
		tableOfContent  = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContent.keySet().size());
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
				"EQ", tableOfContent.keySet().size(), 11);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}
 
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG023 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
