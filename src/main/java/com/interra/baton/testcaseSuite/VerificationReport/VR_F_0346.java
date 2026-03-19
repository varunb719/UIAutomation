package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0346 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<VR_F_0346 : Verify 'Review Status' of task scheduled with testplan having 'Eyeball QC' checks enabled.>");
		attributeMap.put("JIRA_ID", "BTN-33958");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0346");
		attributeMap.put("SVN_REVISION", "95602");
	}

	public VR_F_0346(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0346", 1);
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
		/**Add Review Status in the current column from the configure columns.**/
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("configcomlumns") && elem.getAttribute("title").contains(SuiteUtility.accessSuiteUtility().getValue("Configure Columns"))) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Select column from available and move to current**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null) {
			outer: for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
					for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
						if (ele.getTagName().equals("p") && ele.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("\"Review Status\""))) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
									"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
							/**
							 * Click on the arrow button to move selected column to the current
							 * column list.
							 */
							popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//							for (WebElement element : ElementParser.accessParser().getListOfElements("div", popup)) {
//								if (element.isDisplayed() && null != element.getAttribute("src")
//										&& element.getAttribute("src").contains("next_orange.png")) {
//									TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
//											WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
//									break outer;
//								}
//							}
							String xp = "//div[@data-dojo-attach-point='rightClickIcon']//div";
							WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp)));
							Browser.getBrowserInstance().delay(2);
						}
					}
				}
			}
		/**Click on Apply Button**/
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Apply"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		}else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Configure Columns popup does not appear.", 1, "EQ", 1, 0);
		}
		/**
		 * Import a test plan.
		 */
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("VR_F_0346");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase]: Testcase not present initially. ", 1);
		}
		/**
		 * Schedule a File.
		 */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_F_0346");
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
		String parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		/**Validate that the flag currently is 'Pending'**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
//			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Pending.png")) {
				if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("/resource/image/base/review_Pending.svg")) {
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Pending flag is shown now. ", 1, "EQ", flag, 1);
		/**Open verification report**/
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(10);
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
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Eyeball Review Status"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Eyeball QC Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popupVR = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Start Review on Popup.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popupVR)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("startReviewBtn")
					&& elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Start Review"))) {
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
					&& elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Done"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Done. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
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
		/**Validate the Review Status Option now.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
//			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Pending.png")) {
			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("/resource/image/base/review_Pending.svg")) {
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Pending flag is shown after partial review of Eyeball QC checks. ", 1, "EQ", flag, 1);
		parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		/**Open verification report**/
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		Browser.getBrowserInstance().delay(10);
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
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Eyeball Review Status"))) {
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
					&& elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("Finish Review"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on  Finish Review. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		 /**Click on OK Button on popup.**/
		 Browser.getBrowserInstance().delay(5);
		 WebElement confirmPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		 if(confirmPopup != null) {
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirm Popup appears. ", 1);
			 /**Click on OK on popup.**/
			 for(WebElement elem : ElementParser.accessParser().getListOfElements("input", confirmPopup)) {
				 if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("value").equals(SuiteUtility.accessSuiteUtility().getValue("OK"))) {
					 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					 Browser.getBrowserInstance().delay(2);
					 break;
				 }
			 }
			 Browser.getBrowserInstance().delay(2);
		 } else {
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirm popup does not appear. ", 1);
		 }
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
		/**Validate the Review Status Option now.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("img", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
//			if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Reviewed.png")) {
				if(null != elem.getAttribute("src") && elem.getAttribute("src").contains("/resource/image/base/review_Reviewed.svg")) {
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Reviewed flag is shown after complete review of Eyeball QC checks. ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0346.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**Restore Defaults for the Configure Column.**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(3);
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
		/**Delete the imported Test plan**/
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_F_0346", null);
	}
}
