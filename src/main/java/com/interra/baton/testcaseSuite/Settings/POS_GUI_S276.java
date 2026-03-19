package com.interra.baton.testcaseSuite.Settings;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S276 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if these Two option are Enabled then it Should be Reflected in PDF of Verification Reports");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S276");
	}

	public POS_GUI_S276(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S276", 1);
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Baton Compact Report", "Copy_Template", "copy", null);
		JSONObject changeMap = new JSONObject();
		changeMap.put("show_toc", true);
		changeMap.put("show_cover_page", true);
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		ArrayList<String> TP = new ArrayList<>();
		String TPName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\ALLTypeSeverityTP.xml";
		TP.add(TPName);
		RestApiCaller.accessRestApiCaller().importTestplan(TP, null);
		/** Schedule file. **/
		String Path =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "ALLTypeSeverityTP");
        taskMap.put("needed_cores", "2");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Copy_Template");
        RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
		Map<String, List<String>> tableOfContents = RMLParser.accessRMLParser().getTableOfContents(rml_filename);
		System.out.println(tableOfContents);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : cover Page Data is not available with compact PDF reports...",
				1, "EQ",tableOfContents.size() , 1);
		Map<String, String> coverPageData = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S269 ] : cover Page Data is not available with compact PDF reports...",
				1, "EQ",coverPageData.get("File Name").equals("CSM_MultitaskingKids.mpg")? 1 : 0 , 1);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S276 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT");
	}
}
