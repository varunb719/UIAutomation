package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0323 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0323 : Verify that user can filter out the review session done by user using dropdown given at the top of the page.>"
						+ "<VR_F_0324 : Verify that Baton shows the cumulative time of a particular user if some user has been filtered out from the drop down shown at top right.>");
		attributeMap.put("JIRA_ID", "BTN-31884");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0323, VR_F_0324");
		attributeMap.put("SVN_REVISION", "73563");
		attributeMap.put("Edition", "NotStandard");
	}

	public VR_F_0323(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0323", 1);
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
		 * Select The Detailed Report Template by Clicking on the gear icon on the top right.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("reportViewSettings") && elem.getAttribute("title").equals("Configure Report Display")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Gear Icon for setting report Template.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select the Template on the popup that appears.
		 */
		WebElement reportPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", reportPopup)) {
			if(elem.getText().equals("Detailed Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Detailed Report Template. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on SAVE Button on Popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", reportPopup)) {
			if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("Save") && elem.getAttribute("data-dojo-attach-point").equals("submitBtn")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Errors.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
//				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
//			if (null != elem.getText() && elem.getText().trim().equals("Errors")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Errors Tab. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		WebElement error = VerificationReportOR.getElement("Error_Tab");
		WebUtility.accessWebUtility().clickElement(error);
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Three Dots on the list of errors.
		 */
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("synopsis")
					&& elem.getText().contains("Picture Data was found to be incomplete")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Synopsis to open popup. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				WebElement innerpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				if (innerpopup == null) {
					TLM.accessTLM().addReport(
							"[MESS | executeTestcase] : Popup could not be found. Error could not be ignored. Hence, test case execution stopped.",
							1);
					return;
				}
				for (WebElement ele : ElementParser.accessParser().getListOfElements("span", innerpopup)) {
					if (ele.getText().contains("Ignore")) {
						TLM.accessTLM().addReport(
								"[REPORT | executeTestcase] : Clicked on Ignore on Conformance Error Popup.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
						SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(3);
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
						&& elem.getAttribute("value").equals("OK")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on Popup. ", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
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
		 * Logout and Login by User.
		 */
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("user", "user", 1);
		/**
		 * Perform the ignore error operation by user.
		 */
		/**
		 * Click on File to open VR.
		 */
		parentwindow = objBrowser.getDriverInstance().getWindowHandle();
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
		 * Select The Detailed Report Template by Clicking on the gear icon on the top right.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("reportViewSettings") && elem.getAttribute("title").equals("Configure Report Display")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Gear Icon for setting report Template.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Select the Template on the popup that appears.
		 */
		reportPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", reportPopup)) {
			if(elem.getText().equals("Detailed Report")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Detailed Report Template. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on SAVE Button on Popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", reportPopup)) {
			if(null != elem.getAttribute("value") && elem.getAttribute("value").equals("Save") && elem.getAttribute("data-dojo-attach-point").equals("submitBtn")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Errors.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
//				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
//			if (null != elem.getText() && elem.getText().trim().equals("Errors")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Errors Tab. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		 error = VerificationReportOR.getElement("Error_Tab");
		WebUtility.accessWebUtility().clickElement(error);
		Browser.getBrowserInstance().delay(3);
		/**
		 * Now Ignore the error.
		 */
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("synopsis") && elem.getText()
					.contains("The chroma format of the video does not match the specified criteria")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Synopsis to open popup. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				WebElement innerpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				if (innerpopup == null) {
					TLM.accessTLM().addReport(
							"[MESS | executeTestcase] : Popup could not be found. Error could not be ignored. Hence, test case execution stopped.",
							1);
					return;
				}
				for (WebElement ele : ElementParser.accessParser().getListOfElements("span", innerpopup)) {
					if (ele.getText().contains("Ignore")) {
						TLM.accessTLM().addReport(
								"[REPORT | executeTestcase] : Clicked on Ignore on Video Description Error Popup.", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
						SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(3);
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
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Two entries are present, for Administrator and User.", 1, "EQ", validate.size(), 2);
		String Duration1 = validate.get("1").get("Duration");
		String User = validate.get("1").get("User");
		String StartTime = validate.get("1").get("Start Time");
		int flag = 0;
		if (Duration1 != null && User != null && StartTime != null) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Name of user, Start Time and Duration is getting displayed.", 1, "EQ",
				flag, 1);
		String Duration2 = validate.get("2").get("Duration");
		int total1 = totalSeconds(Duration1);
		int total2 = totalSeconds(Duration2);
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
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Total Time calculated for all users is same as the Total Reviewed time. ",
				1, "EQ", (total == total1 + total2) ? 1 : 0, 1);
		/**
		 * Get the details for Administrator.
		 */
		HashMap<String, HashMap<String, String>> validateAdmin = VerificationReport.accessVerificationReport().getReviewSessions("Administrator");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry should be present.", 1, "EQ", validateAdmin.size(), 1);
		String DurationAdmin = validateAdmin.get("1").get("Duration");
		String Admin = validateAdmin.get("1").get("User");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry is present for Administrator.", 1, "EQ", (Admin.equals("Administrator"))?1:0, 1);
		int totalAdmin = totalSeconds(DurationAdmin);
		totalreview = null;
		total =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("REVIEW_SESSION_MAIN").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("totalreviewdtime")) {
				totalreview = elem.getText();
				break;
			}
		}
		total = totalSeconds(totalreview);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Time calculated for Administrator is same as the Total Reviewed time. ",
				1, "EQ", (total == totalAdmin) ? 1 : 0, 1);
		/**
		 * Get the details for User.
		 */
		HashMap<String, HashMap<String, String>> validateUser = VerificationReport.accessVerificationReport().getReviewSessions("User");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry should be present, for User.", 1, "EQ", validateUser.size(), 1);
		String userVerify = validateUser.get("1").get("User");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry is present for Administrator.", 1, "EQ", (userVerify.equals("User"))?1:0, 1);
		String DurationUser = validateUser.get("1").get("Duration");
		int totalUser = totalSeconds(DurationUser);
		totalreview = null;
		total =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("REVIEW_SESSION_MAIN").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("totalreviewdtime")) {
				totalreview = elem.getText();
				break;
			}
		}
		total = totalSeconds(totalreview);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Time calculated for User is same as the Total Reviewed time. ",
				1, "EQ", (total == totalUser) ? 1 : 0, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0323.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		try{
			Home.accessHome().batonLogout(1);
			}catch(Exception e){
				System.out.println("Alreday baton is logout");
				}
		
		Browser.getBrowserInstance().delay(3);
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
			}catch(Exception e){
				System.out.println("Baton is login state");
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
