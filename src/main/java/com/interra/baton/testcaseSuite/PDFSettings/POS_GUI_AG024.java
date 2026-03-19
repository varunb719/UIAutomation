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

public class POS_GUI_AG024 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that newly created report template in unicode are also displayed in the dropdown for "
				+ "configure report display and VR is changed according to the settings done.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG024");
	}

	public POS_GUI_AG024(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG024", 1);
		String Path =SuiteUtility.accessSuiteUtility().getFTPLocation() +"TestStreams/MXF/¥«¹«§.mxf";
		Folders.accessFolders().scheduleTask(Path,"Material eXchange Format (MXF) Test Plan","null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Audio Errors Report", "ÕªØªÛªÒªãª", "copy", null);
		
		HashMap<String, String> reportTemplateMap = RestApiCaller.accessRestApiCaller().getReportTemplate(null);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S489 ] : Report tempate is created successfully...", 1, "EQ",reportTemplateMap.keySet().contains("ÕªØªÛªÒªãª") ? 1 : 0 , 1);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "ÕªØªÛªÒªãª");
		Map<String, List<String>> tableOfContent  = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : Clicked on < Configure Report Display > option  ..... ", 1,
				"EQ", tableOfContent.keySet().size(), 4);
		String [] Arr = {"3. BWF Audio (ID=3,Parent=2)__Information", "3. BWF Audio (ID=3,Parent=2)__Audio Description Errors", 
				"4. BWF Audio (ID=4,Parent=2)__Information", "4. BWF Audio (ID=4,Parent=2)__Audio Description Errors"};
		int flag = 0;
		Map<String, Object> contentDetails = RMLParser.accessRMLParser().getHeaderChildren(rml_filename, "Content Details");
		for (String key : Arr) {
			if (contentDetails.keySet().contains(key))
				flag += 1;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : [PDF error is only displayed for audio Errors]  ..... ", 1,
				"EQ", flag, 4);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
	}
 
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG024 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("ÕªØªÛªÒªãª", null);
	}
}
