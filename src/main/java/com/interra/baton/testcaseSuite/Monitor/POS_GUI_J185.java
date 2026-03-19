package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J185 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that for Fatal error  new indicator is displayed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J185");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J185(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J185.", 1);
		/**
		 * Delete all tasks.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		Testplan.accessTestplan().openTestplan("Audio Test Plan");

		/** Navigate to Audio Quality */
		Testplan.accessTestplan().selectTestplanSection("Audio Description");

		/** Change Required checks */
		HashMap<String, HashMap<String, HashMap<String, String>>> data4 = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		HashMap<String, HashMap<String, String>> bit = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> Option2 = new HashMap<String, String>();

		/** To Check Silence in lead-in */
		Option2.put("Report as", "Fatal");
		Option2.put("more than", "256");
		bit.put("Severity", Option2);
		data4.put("Check", bit);
		Testplan.accessTestplan().editRestrictionPane("Bit Rate", data4);
		/**
		 * Click on Save Changes.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("saveChangesButton") && elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save changes button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3", "Audio Test Plan",
				"none");
		/**
		 * Wait for the task to get finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// To get the list of the task and user
		Navigator.navigateTo("TASKS");
		/**
		 * Refresh browser.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("src")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : element source is : "+ elem.getAttribute("src").trim(), 1);
			}
//			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("result_fatal.png")) {
			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("result_fatal.svg")) {
				flag=1;
				break;
			}
		}

		System.out.println("VALUE OF FLAG IS : " + flag);

		TLM.accessTLM().addReport(
				" [ REPORT | POS_GUI_J185 ] :  For Fatal error  new indicator is displayed.... � ..........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J185.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}