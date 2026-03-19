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

public class POS_GUI_S488 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that VR is getting displayed properly with renamed report template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S488");
	}

	public POS_GUI_S488(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S488", 1);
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
		
		RestApiCaller.accessRestApiCaller().actionOnReportTemplate("Detailed Report", "Copy_Template", "copy", null);
		
		JSONObject changeMap = new JSONObject();
		changeMap.put("template_name", "Interra_Name_Template");
		RestApiCaller.accessRestApiCaller().updateReportTemplate("Copy_Template", changeMap);
		
		HashMap<String, String> reportTemplateMap = RestApiCaller.accessRestApiCaller().getReportTemplate(null);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S488 ] : Report tempate is created successfully...", 1, "EQ",reportTemplateMap.keySet().contains("Interra_Name_Template") ? 1 : 0 , 1);
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Interra_Name_Template");
		Map<String, String> coverPagesData = RMLParser.accessRMLParser().getCoverPageData(rml_filename);
        System.out.println(coverPagesData);
        TLM.accessTLM().addReport(
				" [ Settings | POS_GUI_S489 ] : PDF is haveing data ...", 1, "EQ", coverPagesData.keySet().size()> 0 ? 1: 0, 1);
	
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "PDF");
		File file = new File(SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT/CSM_MultitaskingKids.mpg.pdf");
        // File size in bytes
        long fileSize = file.length();
    	TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S488 ] : PDF report is getting dummped with size grated than 1KB...", 1, "EQ",fileSize > 1024 ? 1 : 0 , 1);
    	
    	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(Path, "XLS");
    	String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT/CSM_MultitaskingKids.mpg.xls";
		Map<String, Map<Integer, List<Object>>> data = SuiteUtility.accessSuiteUtility().readExcelAsMap(filePath);
		System.out.println(data);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S488 ] : XLS reports is having data...", 1, "EQ", data.containsKey("Compact Report")? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S488 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Copy_Template", null);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Interra_Name_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
