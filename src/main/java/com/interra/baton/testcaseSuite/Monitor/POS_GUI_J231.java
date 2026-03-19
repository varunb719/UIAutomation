package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.google.common.io.Files;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J231 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the Baton “Change Priority” functionality is working fine for the task having  very large name( Baton Limit) with large test plan name (80Char).");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J231");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J231(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J231.", 1);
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
		 * Register Content Location.
		 */
		Navigator.navigateTo("SETUP");
		/**
		 * Register the above created directory as Content Location
		 */
		String LocalDirpath = SuiteUtility.accessSuiteUtility().getLocalDumpPath();
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "TestLocation");
		map.put("Location *", LocalDirpath);
		if (ContentLoc.accessContentLoc().isContentLocationExists(LocalDirpath, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("Local", map, 1);
			Browser.getBrowserInstance().delay(5);
		}
		/**
		 * Scheduling same file 9 times.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+ "MP3" +File.separator+ "Main Hoon Don.mp3";
		//String originalLocalPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "WatchDump" +File.separator+ "play_1"+File.separator+"testingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofbtestingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofbtestingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofbatonte.mp3";
		String originalLocalPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "WatchDump" +File.separator+ "play_1"+File.separator+"testingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofb.mp3";
		
		/**
		 * Copy file from source to destination (in local location so as to rename later).
		 */
		File srcFile = new File(Path);
		File destFile = new File(originalLocalPath);
		try{
			Files.copy(srcFile, destFile);
			if(destFile.exists()){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is copied successfully. ", 1);
			} else {
				TLM.accessTLM().addReport("[MESS | executeTestcase] : File is not copied successfully. ", 1);
				return;
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : File is not copied successfully. Exception occurred while performing copy operation.", 1);
			return;
		}
		/**
		 * Copy a Test Plan with name of length 80 chars.
		 */
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().copyTestplan("Global Test Plan", "testingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofb", "OK");
		Browser.getBrowserInstance().delay(3);
		Navigator.navigateTo("TASKS");
		Vector verifyFileParams;
		int count = 1;
		while (count<10) {
			verifyFileParams = new Vector();
			verifyFileParams.addElement("testingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofb");
			verifyFileParams.addElement("");
			verifyFileParams.addElement("High");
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
		verifyFileParams.addElement("testingofbatontestingofbatontestingofbatontestingofbatontestingofbatontestingofb");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(originalLocalPath);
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
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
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
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Arrow Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Select the updated priority from the list.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("PRIORITY_BUTTON_PANEL").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("PriorityNormal")
					&& elem.getText().contains("Normal")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on Normal Priority.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Navigate back to Tasks.
		 */
		Navigator.navigateTo("TASKS");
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
		Navigator.navigateTo("TASKS");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		TreeMap<String, TreeMap<String, String>> minutes = new TreeMap<String, TreeMap<String, String>>();
		minutes = MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
		System.out.println(minutes);
		String priority = minutes.get("Task Information").get("Priority");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Priority on Recent Tasks Page is changed from High to Normal. ", 1, "EQ", (priority.contains("Normal"))?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J231.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,
		String>(); variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
	}
}