package com.interra.baton.testcaseSuite.Dashboard;

import java.io.File;
import java.io.IOException;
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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN156 {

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
				"Verify that Baton shows the alert on Baton Health page if it is unable to send the TCP alert.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN156, POS_GUI_AN160");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN156(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN156 ..... ", 1);
		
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
		
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		String page = "Task Alerts";
		HashMap<String, String> alertInfo = new HashMap<String, String>();
		alertInfo.put("Name", "POS_GUI_AN156");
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
		
//		POS_GUI_AN160 Here
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		Browser.getBrowserInstance().delay(200);
//		TO-DO - Here dynamic wait must be used by reading the logs(Inside alert_cleanup_handler cron.) take the time out this log and then wait accordingly.
		HashMap<String,String> tcp = new HashMap<String,String>();
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if(tcp.get("eventName").equals("Task is Completed") && tcp.get("eventCode").equals("TaskCompleted")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved post initiating hte TCP listener.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved post initiating hte TCP listener.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		Browser.getBrowserInstance().delay(30);
		WebUtility.accessWebUtility().refreshBrowser();
		list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		Browser.getBrowserInstance().delay(3);
		expectedString = "Unable to send TCP alert to " + Localchecker + ":1729";
		count =0;
		for (String str : list1) {
			if (str.contains(expectedString)) {
				count = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport("System Alert is Removed when Baton after Baton sends the TCP Alert.", 1, "EQ",
				count, 0);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN156 ..... ",
				1);

//		Delete TCP Alerts from Table
		try {
			Alerts.accessAlerts().removeAllRowsFromAlertsBackUpTable();
		} catch (Exception e) {
			e.printStackTrace();
		}
		try {
			Dashboard.accessDashBoards().removeTCPAlertsMessagesFromDatabase();
			SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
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
