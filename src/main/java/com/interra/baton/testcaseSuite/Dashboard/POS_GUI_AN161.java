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

public class POS_GUI_AN161 {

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
				"Verify that  for TCP 'Smart folder alerts'(Pre-QC), if TCP listener is down, Baton shows the alert on Baton Health page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN161");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN161(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN161 ..... ", 1);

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

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		SuiteUtility.accessSuiteUtility().filecopy(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg",
				path);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Global Test Plan" });
		outermap.put("Perform this action", inneMap2);

		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send a TCP Alert:", new String[] { SuiteUtility.accessSuiteUtility().getSystemIP(), "1729" });
		outermap1.put("Task is completed", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap, outermap1, path, "Pre QC");

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("CSM_MultitaskingKids.mpg")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed..................",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct Files are Processed   " + list + ".................", 1, "EQ", 0,
					1);
		}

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

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN161 ..... ",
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
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

	}
}
