package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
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

public class POS_GUI_J240 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 'To Top' functionality in 'Task in Queue' page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J240");
		attributeMap.put("SVN_REVISION", "74176");
		attributeMap.put("Edition", "NotStandard,NotSL8");
	}

	public POS_GUI_J240(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J240", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Edit Checker core per task. */
		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/** Make checker secondary. **/
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Schedule three tasks.
		 */
		List<String> fileList = new ArrayList<String>();
		fileList.add("10 minutes.mxf");
		fileList.add("Main Hoon Don.mp3");
		fileList.add("dv.gxf");

		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan With all check enable");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Immediate");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String secondPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP3"
				+ File.separator + "Main Hoon Don.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan With all check enable");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("Normal");
		verifyFileParams2.addElement(secondPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String thirdPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "GXFStreams"
				+ File.separator + "dv.gxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement("Global Test Plan With all check enable");
		verifyFileParams3.addElement("");
		verifyFileParams3.addElement("High");
		verifyFileParams3.addElement(thirdPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Navigate to Tasks in Queue.
		 */
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
//		Navigator.navigateTo("Tasks in Queue");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verify the immediate task present earlier before changing normal
		 * priority task to immediate.
		 */
		int immediate = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("priority_immediate")) {
				immediate++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : count of immediate task :" + immediate, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase ] : One immediate task is present already. ", 1, "EQ",
				immediate, 1);
		/**
		 * Verify if the tasks list is available inside 'Tasks in Queue'
		 */
		int count = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink")
					&& fileList.contains(elem.getText())) {
				count++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tasks are present in Tasks in Queue.", 1, "EQ",
				(count > 0) ? 1 : 0, 1);
		/**
		 * Click on the checkbox for the filename whose priority needs to be
		 * updated.
		 */
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase ]: Clicked on the checkbox against file with name : " + "Main Hoon Don.mp3",
				1, "EQ", WebUtilityNew.accessWebUtilityNew()
						.clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Main Hoon Don.mp3")),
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
					&& elem.getAttribute("data-dojo-attach-point").equals("PrioritytoTop")
					&& elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("To Top"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on Normal Priority.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Verify that the priority becomes 'Immediate' for which we have
		 * selected 'To Top'.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("priority_immediate")) {
				immediate++;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Priority of To Top task has become immediate.", 1,
				"EQ", immediate, 2);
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
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().refreshBrowser();
		/** Get starting time for all tasks. **/
		TreeMap<String, TreeMap<String, String>> minutes = new TreeMap<String, TreeMap<String, String>>();
		minutes = MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
		System.out.println(minutes);
		TreeMap<String, TreeMap<String, String>> Don = new TreeMap<String, TreeMap<String, String>>();
		Don = MonitorTask.accessMonitorTask().getReportPreviewInfo("Main Hoon Don.mp3", "Task Information");
		System.out.println(Don);
		TreeMap<String, TreeMap<String, String>> dv = new TreeMap<String, TreeMap<String, String>>();
		dv = MonitorTask.accessMonitorTask().getReportPreviewInfo("dv.gxf", "Task Information");
		System.out.println(dv);
		/** Validate them. **/
		Date minutesdate = null;
		Date Dondate = null;
		Date dvdate = null;
		minutesdate = ConvertIntoDate(minutes.get("Task Information").get(SuiteUtility.accessSuiteUtility().getValue("\"Started At\"")));
		Dondate = ConvertIntoDate(Don.get("Task Information").get(SuiteUtility.accessSuiteUtility().getValue("\"Started At\"")));
		dvdate = ConvertIntoDate(dv.get("Task Information").get(SuiteUtility.accessSuiteUtility().getValue("\"Started At\"")));

		TLM.accessTLM().addReport("" + minutesdate, 1);
		TLM.accessTLM().addReport("" + Dondate, 1);
		TLM.accessTLM().addReport("" + dvdate, 1);

		/** **/
		int count1 = 0;
		if (Dondate.before(minutesdate) && Dondate.before(dvdate)) {
			count1 += 1;
		}
		if (minutesdate.after(Dondate) && minutesdate.before(dvdate)) {
			count1 += 1;
		}
		if (dvdate.after(minutesdate) && dvdate.after(Dondate)) {
			count1 += 1;
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Hiearachy comes in the right manner. (Normal-to-Immediate, Immediate and then High)",
				1, "EQ", count1, 3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Testcase execution completed. ", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J240", 1);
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

	public Date ConvertIntoDate(String time) {
		Date Datevalue = null;
		DateFormat formatter1;
		try {
			time = time.replace(" PM", "");
		} catch (Exception e) {
		}
		try {
			time = time.replace(" AM", "");
		} catch (Exception e) {
		}

		time = time.replace(", ", "*");
		time = time.replace(" ", "-");
		time = time.replace("*", " ");

		formatter1 = new SimpleDateFormat("dd-MMM-yy HH:mm:ss");
		try {
			Datevalue = (Date) formatter1.parse(time); // 13 Jan 17, 3:34:54 PM
														// "13-jan-17 3:34:54"
			return Datevalue;
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		return Datevalue;

	}
}
