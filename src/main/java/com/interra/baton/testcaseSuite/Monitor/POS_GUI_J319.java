package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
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

public class POS_GUI_J319 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that “Started” status will appear if User has has reviewed some of the items.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J319");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J319(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J319", 1);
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
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Review Status", 1);
		/**
		 * Copy a test plan
		 */
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "Test Global Test Plan J319", "OK");
		Browser.getBrowserInstance().delay(3);
		TestplanNew.accessTestplanNew().openTestplan("Test Global Test Plan J319");
		/**
		 * Click on any of Eyeball QC check.
		 */
		Testplan.accessTestplan().selectTestplanSection("Audio");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
			value.add("Check");
			map1.put("AV Sync", value);
			map1.put("Audio and CC Sync", value);
			Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
//			
//			TreeMap<String, String> map1 = new TreeMap<String, String>();
//			map1.put("Type *", "Audio");
//			map1.put("Name *", "QCCheck");
//			map1.put("Label *", "EyeBallQC_K05");
//			map1.put("Description", "It is EyeBall Qc");
//			Testplan.accessTestplan().CreateEyeBallQCChecks(map1);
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
		Navigator.navigateTo("TASKS");
		/**
		 * 
		 * Schedule a file.
		 */
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Test Global Test Plan J319");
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
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && elem.getText().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on File name to open VR.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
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
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				 ElementParser.accessParser().processElementAsForm("VR_ACTION_TAB").getElementObj())) {
			 if(null != elem.getAttribute("title") && elem.getAttribute("title").equals("Eyeball Review Status")) {
				 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Eyeball QC Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				 break;
			 }
		 }
		 Browser.getBrowserInstance().delay(2);
		 WebElement popupVR = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		 /**
		  * Click on Start REview on Popup.
		  */
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			 if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn") && elem.getAttribute("value").equals("Start Review")) {
				 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start Review. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				 break; 
			 }
		 }
		 Browser.getBrowserInstance().delay(2);
		 /**
		  * Click on First Check icon to enable.
		  */
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popupVR)) {
			 if(null != elem.getAttribute("class") && elem.getAttribute("class").equals("manualCheckPending") && elem.getAttribute("id").contains("AVSync")) {
				 Browser.getBrowserInstance().delay(2);
				 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on First Check Icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				 break; 
			 }
		 }
		 /**
		  * Click on Finish Review Button on Popup.
		  */
		 Browser.getBrowserInstance().delay(2);
		 for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			 if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn") && elem.getAttribute("value").equals("Finish Review")) {
				 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on  Finish REview. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				 break; 
			 }
		 }
		 Browser.getBrowserInstance().delay(5);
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
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Pending.svg")) {
				if (elem.isDisplayed()) {
					startedlabelDisplay = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Review Not Required label is displayed.", 1, "EQ",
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J319", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Review Status", 0);

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Delete the test plan created (Test Global Test Plan J317)
		 */
		Vector testplan = new Vector();
		testplan.add("Test Global Test Plan J319");
		try {
			AdminBaton.execute("Planner.TestPlans.remove", testplan);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
