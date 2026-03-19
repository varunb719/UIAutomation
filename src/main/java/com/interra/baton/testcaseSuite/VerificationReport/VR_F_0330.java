package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0330 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0330 : Verify that Baton logged the review session if eye ball QC error has been inserted.>");
		attributeMap.put("JIRA_ID", "BTN-31884");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0330");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0330(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0330", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		/**
		 * Copy a test plan
		 */
		Navigator.navigateTo("PLANNER");
		Testplan.accessTestplan().copyTestplan("Global Test Plan", "Test Global Test Plan VR_F_0330", "OK");
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("Test Global Test Plan VR_F_0330");
		/**
		 * Click on any of Eyeball QC check.
		 */
		Testplan.accessTestplan().selectTestplanSection("Audio");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
			value.add("Check");
			map1.put("AV Sync", value);
			Testplan.accessTestplan().selectCheckForEyeBallQC(map1);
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
		 * Schedule a File.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Test Global Test Plan VR_F_0330");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to get completed.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Click on File to open VR.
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
		 * Click on Start Review.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getText() && elem.getText().trim().equals("Start Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start Review. ", 1, "EQ",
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
		 * Click on Icon to add into errors.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popupVR)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("addManualErrorIcon")
					&& elem.getAttribute("id").contains("AVSync_addError")) {
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add Error Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebUtility.accessWebUtility().delayForPageLoad();
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Add New Error");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("inputBox") && elem.getAttribute("placeholder").contains("Synopsis")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Synopsis input box. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup1)) {
			if(elem.getText().trim().equals("The check specified on the TNS Data for AAC audio failed.")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Option for Synopsis. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("textarea", popup1)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("errDescription") && elem.getAttribute("name").equals("errDescription")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Description textarea. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				elem.sendKeys("Testing Description to add Error for eyeball.");
				elem.sendKeys(Keys.ENTER);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("Add Error") && elem.getAttribute("data-dojo-attach-point").contains("submitErrorBtn")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add Error Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("Close") && elem.getAttribute("data-dojo-attach-point").contains("okBtn")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Close Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		popupVR = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Eyeball QC Review Status");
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
		 * Click on Finish Review.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if (null != elem.getText() && elem.getText().trim().equals("Finish Review")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Finish Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Get the details from tabular format.
		 */
		HashMap<String, HashMap<String, String>> validate = VerificationReport.accessVerificationReport().getReviewSessions("All");
		System.out.println(validate);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry is present for new user.", 1, "EQ", validate.size(), 1);
		String Duration1 = validate.get("1").get("Duration");
		int total1 = totalSeconds(Duration1);
		String User = validate.get("1").get("User");
		String StartTime = validate.get("1").get("Start Time");
		int flag = 0;
		String BatonEdition = SuiteUtility.accessSuiteUtility().batonEdition();
		if(BatonEdition.equals("Enterprise Edition")) {
			
			if (Duration1 != null && User != null && StartTime != null) {
				flag = 1;
			}
		}
		else if(BatonEdition.equals("Standard Edition")) {
			if (Duration1 != null  && StartTime != null) {
				flag = 1;
			}
		}
			
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Name of user, Start Time and Duration is getting displayed.", 1, "EQ",
				flag, 1);
		String totalreview = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("REVIEW_SESSION_MAIN").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("totalreviewdtime")) {
				totalreview = elem.getText();
				break;
			}
		}
		int total = totalSeconds(totalreview);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Time calculated is same as the Total Reviewed time. ",
				1, "EQ", (total == total1) ? 1 : 0, 1);
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0330.", 1);
		/** Delete Task. */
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
		testplan.add("Test Global Test Plan VR_F_0330");
		try {
			AdminBaton.execute("Planner.TestPlans.remove", testplan);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Return substring containing all characters before a string.
	 * 
	 * @param value : complete value of String that needs to be broken.
	 * @return
	 */
	public static int totalSeconds(String value) {
		int minstosec = 0;
		int seconds = 0;
		if (value.contains("min")) {
			int posA = value.indexOf("min");
			if (posA == -1) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Mins are not Present", 1);
			}
			minstosec = Integer.parseInt((value.substring(0, posA)).trim());
			seconds = Integer
					.parseInt((value.substring(value.lastIndexOf("min") + 3, value.indexOf("seconds"))).trim());
			return (minstosec * 60) + seconds;
		}
		seconds = Integer.parseInt((value.substring(0, value.indexOf("seconds"))).trim());
		return seconds;
	}
}
