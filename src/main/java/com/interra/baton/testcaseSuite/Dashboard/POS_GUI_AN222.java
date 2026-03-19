package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN222 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	/** Checker stopped testcases. **/
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify working of Checker Server page inside Baton Health Page"
						+ "Verify working of Baton -> Baton Health -> Content Location Connectivity"
						+ "Verify working of Baton -> Baton Health -> Resource Usage");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID",
				"POS_GUI_AN222, POS_GUI_AN221, POS_GUI_AN220, POS_GUI_AN226, POS_GUI_AN227, POS_GUI_AN217");
		attributeMap.put("SVN_REVISION", "63054");
		attributeMap.put("Edition", "NotStandard");

	}

	public POS_GUI_AN222(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		// testing with checker created as checker missing in flow.
		try {
			Checkers.accessCheckers().registerChecker_UsingAPI(SuiteUtility.accessSuiteUtility().localChecker(),
					"9000");
		} catch (Exception e) {
		}

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN222, POS_GUI_AN221, POS_GUI_AN220, POS_GUI_AN226, POS_GUI_AN227, POS_GUI_AN217, POS_GUI_AN246",
				1);

		/** Get detail for default checker. */
		HashMap<String, String> data1 = null;
		HashMap<String, ArrayList<String>> Data = new HashMap<>();
		String HomePage = objBrowser.getDriverInstance().getWindowHandle();
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		data1 = Checkers.accessCheckers().getCheckerDetails(Localchecker);
		String tmp = "";
		tmp = tmp + data1.get("Total Cores") + ", " + data1.get("Allocated Cores");

		ArrayList<String> data = new ArrayList<String>();
		int flag = 0;
		Dashboard.accessDashBoards().goToBatonHealthPage("Verification Manager");
		data = Dashboard.accessDashBoards().gettextfromBatonHealth();
		String localIP = SuiteUtility.accessSuiteUtility().localChecker();
		for (int iter = 0; iter < data.size(); iter++) {
			if (data.get(iter).contains(localIP + ":" + SuiteUtility.accessSuiteUtility().getBatonPort())
					&& data.get(iter).contains("Online (active)") && data.get(iter).contains("Active")) {
				flag=1;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : All the values of verification Manager has been found", 1, "EQ",
				flag, 1);
		if (!HomePage.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(HomePage);
		}
		Browser.getBrowserInstance().delay(5);
		String HomePage1 = objBrowser.getDriverInstance().getWindowHandle();
//		String location = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		String Version = SuiteUtility.accessSuiteUtility().getBatonVersion();

		flag = 0;
		data.clear();
		Dashboard.accessDashBoards().goToBatonHealthPage("Checker Server");
		data = Dashboard.accessDashBoards().gettextfromBatonHealth();
		for (int i = 0; i < data.size(); i++)
			if (data.get(i).contains("true") && data.get(i).contains("Active") && data.get(i).contains("0")
					&& data.get(i).contains("Local") && data.get(i).contains(Version)
					&& data.get(i).trim().contains(tmp.trim())) {
				flag=1;
			}
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Checker Server Tabs successfully shows all the information", 1, "EQ",
				flag, 1);
		if (!HomePage1.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(HomePage1);
		}
		Browser.getBrowserInstance().delay(5);
		String HomePage2 = objBrowser.getDriverInstance().getWindowHandle();
		flag = 0;
		Data.clear();

		Dashboard.accessDashBoards().goToBatonHealthPage("Resource Usage");
		Data = Dashboard.accessDashBoards().getBatonHealthDetailByColumns();
		System.out.println(Data);
		ArrayList<String> id = Data.get("Installation Drive");
		ArrayList<String> ts = Data.get("Total Space (GB)");
		ArrayList<String> FS = Data.get("Free Space (GB)");
		ArrayList<String> fs = Data.get("Free Space (%)");
		ArrayList<String> tm = Data.get("Total Memory (MB)");
		ArrayList<String> fm = Data.get("Free Memory (MB)");
		if (id.size() != 0 && ts.size() != 0 && FS.size() != 0 && fs.size() != 0 && tm.size() != 0 && fm.size() != 0) {
			flag = 1;
		}
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] :The given headers are present in the Resource Usage Tabs", 1, "EQ",
				flag, 1);
		if (!HomePage2.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(HomePage2);
		}
		String HomePage3 = objBrowser.getDriverInstance().getWindowHandle();

		flag = 0;
		Data.clear();
		Dashboard.accessDashBoards().goToBatonHealthPage("Runtime Information");
		Data = Dashboard.accessDashBoards().getBatonHealthDetailByColumns();
		System.out.println(Data);
		if ((Data.containsKey("Uptime")) && (Data.containsKey("System Platform"))
				&& (Data.containsKey("Python Version")) && (Data.containsKey("Django Version"))
				&& (Data.containsKey("Process Id")) && (Data.containsKey("Hyperthreading"))) {
			flag = 1;
		}
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] :The information is correctly displayed in Runtime Information Tab", 1,
				"EQ", flag, 1);
		if (!HomePage3.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(HomePage3);
		}
		String HomePage4 = objBrowser.getDriverInstance().getWindowHandle();

		flag = 0;
		Data.clear();
		Dashboard.accessDashBoards().goToBatonHealthPage("Database");
		Data = Dashboard.accessDashBoards().getBatonHealthDetailByColumns();
		System.out.println("DATA 3 IS " + Data);
		ArrayList<String> name = Data.get("Name");
		System.out.println(Data.size());
		System.out.println(name);
		for (int i = 0; i < name.size(); i++) {
			if (name.get(i).toString().equals("Baton Database"))
				flag=1;
		}
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] :The information is correctly displayed in Database Tab", 1, "EQ",
				flag, 1);
		if (!HomePage4.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(HomePage4);
		}

		/*
		 * POS_GUI_AN246, Verify that “Content Location Connectivity” tab is
		 * working fine.
		 */
		String HomePage5 = objBrowser.getDriverInstance().getWindowHandle();
		flag = 0;
		Data.clear();
		Dashboard.accessDashBoards().goToBatonHealthPage("Content Location Connectivity");
		Data = Dashboard.accessDashBoards().getBatonHealthDetailByColumns();
		System.out.println(Data);
		ArrayList<String> checkerserver = Data.get("Checker Server");
		ArrayList<String> contentlocation = Data.get("Content Location");
		if ((Data.containsKey("Checker Server")) && (Data.containsKey("Content Location"))
				&& Data.containsKey("Connected")
				&& checkerserver.contains(localIP + ":" + SuiteUtility.accessSuiteUtility().getCheckerport())
				&& contentlocation.contains("\\\\192.168.4.90")) {
			flag = 1;
		}

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] :The information is correctly displayed in Content Location Connectivity  Tab",
				1, "EQ", flag, 1);
		if (!HomePage5.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(HomePage5);
		}
		/* POS_GUI_AN271, Verify that “License” tab is working fine. */
		flag = 0;
		Data.clear();
		Dashboard.accessDashBoards().goToBatonHealthPage("License");
		Data = Dashboard.accessDashBoards().getBatonHealthDetailByColumns();

		System.out.println("DATA license IS " + Data);
		ArrayList<String> message = Data.get("Message");
		System.out.println(message);
		for (int i = 0; i < message.size(); i++)
			if (message.get(i).toString().equals("License is valid.") || message.get(i).toString().contains("License will expire")) {
				flag = 1;
			}

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] :The information is correctly displayed in License  Tab", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN222.", 1);
	}

}
