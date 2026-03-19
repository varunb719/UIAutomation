package com.interra.baton.testcaseSuite.Dashboard;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN213 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	/** Checker stopped testcases. **/
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Task tab present in Baton Health page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN213, POS_GUI_AN208");
		attributeMap.put("SVN_REVISION", "63054");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN213(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN213, POS_GUI_AN208", 1);

		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
//		String localIP = SuiteUtility.accessSuiteUtility().localChecker();
		// make checker secondary
		HashMap<String, Integer> checkerIds_List= RestApiCaller.accessRestApiCaller().getListOfAllCheckers(token);
		JSONArray checkerIDs = new JSONArray(checkerIds_List.values());
		RestApiCaller.accessRestApiCaller().make_Checker_Primary_Secondary(checkerIDs, "secondary", token);
		
//		Checkers.accessCheckers().makecheckerSecondary(localIP + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		Browser.getBrowserInstance().delay(10);
		int count = 0;
		// schedule file and cancel it
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump" + File.separator
				+ "TestStreams" + File.separator + "MP3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);

		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(10);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		int flag = 0;
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Tasks");	
		for (String str : list) {
			if (str.contains(
					"4 tasks are stuck in queue.")) {
				flag++;
				break;
			}
		}
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
//		ElementParser parser = ElementParser.accessParser().processElementAsForm("BATONHEALTH_TASK");
//		WebElement elem = parser.getElementObj();
//		int flag = 0;
//		for (WebElement elements : ElementParser.accessParser().getListOfElements("ALL", elem)) {
//			System.out.println(elements.getText());
//			if (elements.getText().contains("4 tasks are stuck in queue.")) {
//				flag++;
//				break;
//			}
//		}
		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_AN213 ] : The correct alert is shown Under Baton Helath Task table when tasks are in queue",
				1, "EQ", flag, 1);
		
//		MonitorTask.accessMonitorTask().CancelAllTaskinQueue();
//		Browser.getBrowserInstance().delay(10);
//		// make checker primary
//		Checkers.accessCheckers().makecheckerPrimary(localIP + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
//		Browser.getBrowserInstance().delay(10);
//		// schedule large files and abort it
//		String largefilepath = SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()+File.separator + "MP4" + File.separator
//				+ "DeluxeDigital" + File.separator + "a1-9605_s1-178234_Output.MP4";
//		verifyFileParams.clear();
//		verifyFileParams.addElement("Global Test Plan");
//		verifyFileParams.addElement("");
//		verifyFileParams.addElement("High");
//		verifyFileParams.addElement(largefilepath);
//
//		try {
//			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
//		} catch (Exception e2) {
//			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
//					1);
//			return;
//		}
//		Browser.getBrowserInstance().delay(10);
//		
//		
//		MonitorTask.accessMonitorTask().AbortAllTaskInProgress();
//		
//		Browser.getBrowserInstance().delay(20);
//		
//		//Verify the value in Baton Health page
//		//SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
//		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
//		int flag1 = 0;
//		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Task Alerts");	
//		for (String str : list1) {
//			if (str.contains(
//					"4 tasks are in cancelled state") && str.contains("A task is in aborted state.")) {
//				flag1 = 1;
//				break;
//			}
//		}
////		 parser = ElementParser.accessParser().processElementAsForm("BATONHEALTH_TASK");
////		elem = parser.getElementObj();
////		 flag = 0;
////		for (WebElement elements : ElementParser.accessParser().getListOfElements("ALL", elem)) {
////			System.out.println(elements.getText());
////			if (elements.getText().contains("4 tasks are in cancelled state") && elements.getText().contains("A task is in aborted state.")) {
////				TLM.accessTLM().addReport(elements.getText(), 1);
////				flag++;
////				break;
////			}
////		}
//		System.out.println(flag);
//		TLM.accessTLM().addReport(
//				" [ REPORT | POS_GUI_AN213 ] : The correct alert is shown Under Baton Health Task table when task are in cancel and aborted state",
//				1, "EQ", flag1, 1);
		
		
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN209.", 1);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		HashMap<String, Integer> checkerIds_List= RestApiCaller.accessRestApiCaller().getListOfAllCheckers(token);
		JSONArray checkerIDs = new JSONArray(checkerIds_List.values());
		RestApiCaller.accessRestApiCaller().make_Checker_Primary_Secondary(checkerIDs, "primary", token);
	}

}
