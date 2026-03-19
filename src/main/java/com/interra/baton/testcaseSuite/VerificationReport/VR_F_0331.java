package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0331 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0331 : Verify that Baton logged the review session if report rating has been inserted at VR.>");
		attributeMap.put("JIRA_ID", "BTN-31884");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0331");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0331(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0331", 1);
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
		 * Click on Comments Section.
		 */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Add Report Comment
		 */
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("VR_BUTTON_PANEL").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().equals("Add Report Comment")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add Report Comment. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Add Report Comment");
		Browser.getBrowserInstance().delay(5);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Add Report Comment");
		/** Switch to iFrame to enter comment. */
		for (WebElement ele : ElementParser.accessParser().getListOfElements("iframe",popup)){
			try{
				if(ele.getAttribute("class").equals("dijitEditorIFrame")){
					this.objBrowser.getDriverInstance().switchTo().frame(ele);
				}
			}catch(Exception e){}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", 
				ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj())){
			if(elem.getAttribute("contenteditable").equals("true")){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Description of REport Comment. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys("Testing Report Comment for Audit Trail Review Session");
				elem.sendKeys(Keys.ENTER);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/** Switch back to Top Window. */
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew("Add Report Comment");
		/**
		 * Click on star to rate the report.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("label", popup)) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("rating_star rating_star_4")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on 4 star as a rating. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Submit Button on popup.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", popup)) {
//			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("formButton") && elem.getText().contains("Submit")) {
				if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("formTableBtnEnabled") && elem.getText().contains("Submit")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Submit Button on popup.  ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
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
		WebElement popup1 = null;
		for(WebElement el : CommonUtility.getListOfElements("BATON_POPUP"))
		{	
			if(el.isDisplayed())
			{	popup1 = el;
				break;
			}
		}
		if (popup1 != null) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0331.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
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
