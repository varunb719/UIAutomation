package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.RMLParser;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AG092 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify status of errors in case of Fatal/warning.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG091, POS_GUI_AG092");
	}

	public POS_GUI_AG092(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_AG092", 1);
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
		
		File rml_filename = RestApiCaller.accessRestApiCaller().getRMLPath(Path, "Task", "Baton Default Report");
        int flag = 0;
        Map<String, Map<String, List<String>>> parseTemplatesData = RMLParser.accessRMLParser().parseTemplates(rml_filename);
        System.out.println("parseTemplatesData ::: "+parseTemplatesData);
        for (String path : parseTemplatesData.get("normalPage").get("images")) {
        	if(path.contains("ReportBackground.jpg")) {
        		flag = 1;
        	}
        }
        TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_F485 ] : Styling(for contuation) at top-left of every page is present...",
				1, "EQ",flag, 1);
        
        List<Map<String, String>> colorInfoList = RMLParser.accessRMLParser().getParaTextAndColor(rml_filename);
        HashMap<String, Integer> colorMatchMap = new HashMap<>();
        
        for (Map<String, String> m : colorInfoList) {
        	System.out.println(m.get("text"));
            if(m.get("text").equals("Warning")) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Serious") ) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Info") ) {
            	colorMatchMap.put(m.get("text"), 1);
            }
            if(m.get("text").equals("Fatal")) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AG092 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
