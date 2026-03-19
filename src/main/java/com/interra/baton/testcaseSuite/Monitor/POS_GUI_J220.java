package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J220 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"In Baton task in queue page, verify that user is able to select the multiple files and change the priority from low  to high selecting” Change Priority” button. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J220");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J220(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J220.", 1);
		/**
		 * Make the Checker Server as Secondary so that tasks remain in queue.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Delete all the previous files.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Scheduling same file 9 times.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+ "MP3" +File.separator+ "Main Hoon Don.mp3";
		Vector verifyFileParams;
		int count = 1;
		while (count<10) {
			verifyFileParams = new Vector();
			verifyFileParams.addElement("Global Test Plan");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("Low");
			verifyFileParams.addElement(Path);
			try {
				AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
						1);
				return;
			}
			count ++;
		}
		/**
		 * Scheduling a different file to change the priority.
		 */
		String Path1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+ "MXFStreams" +File.separator+ "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Low");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Navigate to Tasks in Queue Page.
		 */
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("Tasks in Queue"));
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
//		Navigator.navigateTo("Tasks in Queue");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on the checkbox for the filename whose priority needs to be
		 * updated.
		 */
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase ]: Clicked on the checkbox against file with name : " + "10 minutes.mxf",
				1, "EQ", WebUtilityNew.accessWebUtilityNew()
						.clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("10 minutes.mxf")),
				1);

		/**
		 * Verify 'Change Priority' Button appears and click on the arrow to
		 * change the priority.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if (null != elem.getAttribute("name") && elem.getAttribute("name").equals("Priority")
					&& elem.getAttribute("class").contains("arrowicon")) {
				if(elem.isEnabled()) {
					TLM.accessTLM().addReport("[Report | executeTestcase] : Arrow icon is enabled. ", 1);
				}
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Arrow Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**
		 * Select the updated priority from the list.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("PRIORITY_BUTTON_PANEL").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("PriorityHigh")
					&& elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("High"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on High Priority.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Navigate back to Tasks.
		 */
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks");
//		Navigator.navigateTo("TASKS");
		/**
		 * Update the checker server as primary.
		 */
		Browser.getBrowserInstance().delay(2);
		HashMap<String, String> variable1 = new HashMap<String, String>();
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
		/**
		 * Wait for the task to finish.
		 */
//		Navigator.navigateTo("TASKS");
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TreeMap<String, TreeMap<String, String>> minutes = new TreeMap<String, TreeMap<String, String>>();
		minutes = MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
		System.out.println(minutes);
		String priority = minutes.get("Task Information").get(SuiteUtility.accessSuiteUtility().getValue("Priority"));
		System.out.println("Priorirty  = " +  priority);
		System.out.println("High =  " + SuiteUtility.accessSuiteUtility().getValue("High"));
		System.out.println(priority.contains(SuiteUtility.accessSuiteUtility().getValue("High")));
		System.out.println(priority.contains("Alta"));
		System.out.println(priority.contains("Alto"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Priority on Recent Tasks Page is changed from Low to High. ", 1, "EQ", (priority.contains(SuiteUtility.accessSuiteUtility().getValue("High")))?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J220.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Update the checker server as primary.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Browser.getBrowserInstance().delay(2);
		HashMap<String, String> variable1 = new HashMap<String, String>();
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
	}
}