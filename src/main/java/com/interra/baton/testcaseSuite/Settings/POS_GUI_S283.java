package com.interra.baton.testcaseSuite.Settings;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S283 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Start time And End Time of Scheduling is Correct");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S283");
	}

	public POS_GUI_S283(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_S283", 1);
		String mediaFilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/MXFStreams/10 minutes.mxf";
		Folders.accessFolders().scheduleTask(mediaFilePath,"Material eXchange Format (MXF) Test Plan","Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Navigator.navigateTo("TASKS");
		Object data = RestApiCaller.accessRestApiCaller().getReportPrviewTaskInformation(mediaFilePath);

        // Example: Get Start Time
        String CompletedAt = getValue(data, "Completed At");

        // Example: Get Start Time
        String startedAt = getValue(data, "Started At");
		
        TreeMap<String, String> summaryData = VerificationReport.accessVerificationReport().getVRSumarryData(mediaFilePath);
        System.out.println(summaryData);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S283 ] : End Time in Report preview and VR task informationn is same .....",
				1, "EQ",summaryData.get("Completed At").equals(CompletedAt)? 1 : 0 , 1);
		TLM.accessTLM().addReport(
				" [ ALERTS | POS_GUI_S283 ] : Start Time in Report preview and VR task informationn is same .....",
				1, "EQ",summaryData.get("Started At").equals(startedAt)? 1 : 0 , 1);
	}
	
	
	public static String getValue(Object data, String keyName) {
		ArrayList<Object> arr = (ArrayList<Object>) data;
		for (Object key : arr) {
			if (key.getClass().toString().contains("LinkedHashMap")) {
				Map<Object, Object> map = (Map<Object, Object>) key;
				if (map.get("name").equals(keyName)) {
	                return map.get("value").toString();
	            }
			}
		}
        return null;
    }

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S283 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
	}
}
