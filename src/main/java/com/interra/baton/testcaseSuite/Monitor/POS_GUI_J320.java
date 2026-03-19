package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J320 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that “Completed” status will appear if Reviewed process has been completed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J320");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J320(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J320", 1);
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
		 * Open Configure Columns.
		 */
		MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (elem.getText().equals("Review Status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Review Status on left Column.", 1,
						"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on the arrow button to move selected column to the current
		 * column lust.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
//			if (elem.isDisplayed() && null != elem.getAttribute("src")
//					&& elem.getAttribute("src").contains("next_orange.png")) {
			if (elem.getAttribute("class").contains("task_right_move")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Click on Apply Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Apply")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Copy a test plan
		 */
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "Test Global Test Plan J320", "OK");
		Browser.getBrowserInstance().delay(3);
		TestplanNew.accessTestplanNew().openTestplan("Test Global Test Plan J320");
		/**
		 * Click on any of Eyeball QC check.
		 */
		Testplan.accessTestplan().selectTestplanSection("Audio");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		HashMap<String, ArrayList<String>> map2 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map1.put("AV Sync", value);
		map2.put("Audio and CC Sync", value);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().selectCheckForEyeBallQC(map2);
		/**
		 * Click on Save Changes.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser()
				.processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("saveChangesButton")
					&& elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save changes button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Navigator.navigateTo("TASKS");
		/**
		 * 
		 * Schedule a file.
		 */
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Test Global Test Plan J320");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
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
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Refresh Browser once.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Check for Review Pending.
		 */
		int labelDisplay = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Pending.svg")) {
				if (elem.isDisplayed()) {
					labelDisplay = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Review Not Required label is displayed.", 1, "EQ",
				labelDisplay, 1);
		/**
		 * Click on scheduled file to open VR.
		 */
		String parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink")
					&& elem.getText().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on File name to open VR.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Switch to Other Window handle.
		 */
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Eyeball QC icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Eyeball Review Status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Eyeball QC Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popupVR = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Start REview on Popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn")
					&& elem.getAttribute("value").equals("Start Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on First Check icon to enable.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popupVR)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("manualCheckPending")
					&& elem.getAttribute("id").contains("AVSync")) {
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on First Check Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Done Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("submitManualReviewBtn")
					&& elem.getAttribute("value").equals("Done")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Done. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Eyeball QC icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Eyeball Review Status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Eyeball QC Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popupVR1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Second check icon to enable.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popupVR1)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("manualCheckPending")
					&& elem.getAttribute("id").contains("AudioSync_markFinished")) {
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Second Check Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**
		 * Click on Finish Review Button on Popup.
		 */
		Browser.getBrowserInstance().delay(2);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn")
					&& elem.getAttribute("value").equals("Finish Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on  Finish REview. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on OK Button on another popup.
		 */
		WebElement popVR1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popVR1)) {
			if (null != elem.getAttribute("type") && elem.getAttribute("type").equals("button")
					&& elem.getAttribute("value").equals("OK")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK on  confirm Popup. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		/**
		 * Verify the report review icon to be started.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		int startedlabelDisplay = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Reviewed.svg")) {
				if (elem.isDisplayed()) {
					startedlabelDisplay = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Review Completed label is displayed.", 1, "EQ",
				startedlabelDisplay, 1);
		/**
		 * Open Configure Columns.
		 */
		MonitorTask.accessMonitorTask().restoreDefaults();
		
		Browser.getBrowserInstance().delay(2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J320", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Delete the test plan created (Test Global Test Plan J317)
		 */
		Vector testplan = new Vector();
		testplan.add("Test Global Test Plan J320");
		try {
			AdminBaton.execute("Planner.TestPlans.remove", testplan);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
