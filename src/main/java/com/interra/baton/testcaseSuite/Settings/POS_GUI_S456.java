package com.interra.baton.testcaseSuite.Settings;
import java.util.ArrayList;
import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S456 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that the checker application.exe priority is shown as\"Normal\" ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S456");
	}

	public POS_GUI_S456(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S456", 1);
		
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
		try {
	        String processName = "BatonCSservice.exe";
	        Process p = Runtime.getRuntime().exec(
	                "wmic process where name=\"" + processName + "\" get Name,Priority"
	        );
	        java.io.BufferedReader reader = new java.io.BufferedReader(
	                new java.io.InputStreamReader(p.getInputStream())
	        );
	        String line;
	        while ((line = reader.readLine()) != null) {
	            if (line.contains("BatonCSservice.exe")) {
	                System.out.println("Output: " + line.trim());

	                String[] parts = line.trim().split("\\s+");
	                String priorityValue = parts[parts.length - 1];

	                if ("32".equals(priorityValue) || "8".equals(priorityValue)) {
	                	TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S456 ] : Priority is NORMAL...", 1 , "EQ",1 , 1);
	                } else {
	                	TLM.accessTLM().addReport(" [ SETTINGS | POS_GUI_S456 ] : Priority is NORMAL...", 1 , "EQ",1 , 0);
	                }
	            }
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S456 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("ALLTypeSeverityTP", null);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
