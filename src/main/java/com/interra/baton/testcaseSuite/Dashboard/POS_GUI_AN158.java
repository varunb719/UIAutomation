package com.interra.baton.testcaseSuite.Dashboard;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN158 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton shows the alert on Baton Health page if it is unable to send the TCP alert for testplan alert.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN158");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN158(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN158 ..... ", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		String page = "Test Plan Alerts";
		HashMap<String, String> alertInfo = new HashMap<String, String>();
		alertInfo.put("Name", "POS_GUI_AN158");
		alertInfo.put("Test Plan","Global Test Plan");
		alertInfo.put("When", "Task is Completed");
		alertInfo.put("Send a TCP Message", "ON," + Localchecker + ",1729");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);

		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		HashMap<String, String> taskMap = new HashMap<>();
		taskMap.put("media_file", Path);
		taskMap.put("priority", "Normal");
		taskMap.put("test_plan", "Global Test Plan");
		taskMap.put("needed_cores", "1");
		RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int count = 0;
//		
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		Browser.getBrowserInstance().delay(3);
		String expectedString = "Unable to send TCP alert to " + Localchecker + ":1729";
		for (String str : list1) {
			if (str.contains(expectedString)) {
				count = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport("System Alert is coming when Baton is unable to send TCP Alert.", 1, "EQ",
				count, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN158 ..... ",
				1);

//		Delete TCP Alerts from Table
		try {
			Alerts.accessAlerts().removeAllRowsFromAlertsBackUpTable();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			Dashboard.accessDashBoards().removeTCPAlertsMessagesFromDatabase();
		} catch (Exception e) {
			e.printStackTrace();
		}

		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		try {
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}
