package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0334 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0334 : Verify that Baton logs the review session time even if the user does not do any review.>");
		attributeMap.put("JIRA_ID", "BTN-31884");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0334");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0334(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0334", 1);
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
		 * Schedule a File.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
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
		 * If popup exists, then click OK.
		 */
		WebElement popup = null;
		for(WebElement el : CommonUtility.getListOfElements("BATON_POPUP"))
		{	
			if(el.isDisplayed())
			{	popup = el;
				break;
			}
		}
		if (popup != null) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if (null != elem.getAttribute("type") && elem.getAttribute("type").equals("button")
						&& elem.getAttribute("value").equals("Yes")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Yes Button on Popup. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Get the details from tabular format.
		 */
		HashMap<String, HashMap<String, String>> validate = VerificationReport.accessVerificationReport()
				.getReviewSessions("All");
		System.out.println(validate);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry is present even if user doen not perform any review.", 1, "EQ", validate.size(), 1);
		String Duration1 = validate.get("1").get("Duration");
		String User = validate.get("1").get("User");
		String StartTime = validate.get("1").get("Start Time");
		int flag = 0;
		if (Duration1 != null && User != null && StartTime != null) {
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Name of user, Start Time and Duration is getting displayed.", 1, "EQ",flag, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0334.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
