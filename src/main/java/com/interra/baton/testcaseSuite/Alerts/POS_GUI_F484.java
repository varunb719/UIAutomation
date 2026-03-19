package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F484 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that user can edit the color of different severity and it is reflected properly in PDF reports"
				+ "Check that settings of PDF reports color is maintained if we export and then import the report template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F484, POS_GUI_F487");
	}

	public POS_GUI_F484(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F484", 1);
		ReportTemplates.accessReportTemplates().ImportReportTemplate("Color_Template", true);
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
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Color_Template");
        int flag = 0;
        List<Map<String, String>> colorInfoList = RMLParser.accessRMLParser().getParaTextAndColor(rml_filename);
        HashMap<String, Integer> colorMatchMap = new HashMap<>();
        for (Map<String, String> m : colorInfoList) {
            if(m.get("text").equals("Warning") && m.get("textColor").equals("#008000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Serious") && m.get("textColor").equals("#0000ff")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Info") && m.get("textColor").equals("#800080")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Fatal") && m.get("textColor").equals("#ff0000")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
        }
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F485 ] : After editing the color of different severity and it is reflected properly in PDF reports...",
				1, "EQ",colorMatchMap.keySet().size() , 4);
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F484 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("Color_Template", null);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
