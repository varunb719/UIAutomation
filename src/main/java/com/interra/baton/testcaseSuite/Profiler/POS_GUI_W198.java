package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W198 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that clicking on 'Switch Task' button will change the left pane and right pane files.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W198");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W198(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W198", 1);
		/**
		 * Delete All Previous profiles.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Schedule file for Profiling. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters1 = new Vector();
		parameters1.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams"
				+ File.separator + "CCD_final.mp4");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters1);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Vector parameters2 = new Vector();
		parameters2.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams"
				+ File.separator + "aceofbase.mp4");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters2);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Wait for Task to finish. **/
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Browser.getBrowserInstance().delay(5);
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Master Checkbox on Tasks Page. ", 1, "EQ",
//				WebUtility.accessWebUtility()
//						.clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),1);
		TLM.accessTLM().addReport("Select checkbox for both file", 1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("aceofbase.mp4"),1);
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("CCD_final.mp4"),1);
		
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		/**
		 * Click on Compare Button.
		 */
		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Compare");
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("a", wb)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text on Element is : " + e.getText().trim(), 1);
			if (e.getText().trim().equals("Compare Reports")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking on " + e.getText() + " button for Compare Reports Files", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verifying the Left Pane File and Right Pane File.
		 */
		int right_title_flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("hierRightCol dojoxExpandoRight")) {
				WebElement right_child = ElementParser.accessParser().getFirstChildElement(elem);
				if (right_child.getAttribute("class") != null
						&& right_child.getAttribute("class").equals("dojoxExpandoTitle")
						&& right_child.getText().equals("CCD_final.mp4")) {
					right_title_flag++;
					TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Right side pane title is showing file name which is : " + right_child.getText(),
							1, "EQ", right_title_flag, 1);
				}
			}
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Right side pane title is showing 1st file scheduled name. ",
				1, "EQ", right_title_flag, 1);

		int left_title_flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("hierLeftCol dojoxExpandoLeft")) {
				WebElement left_child = ElementParser.accessParser().getFirstChildElement(elem);
				if (left_child.getAttribute("class") != null
						&& left_child.getAttribute("class").equals("dojoxExpandoTitle")
						&& left_child.getText().equals("aceofbase.mp4")) {
					left_title_flag++;
					TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Left side pane title is showing file name which is : " + left_child.getText(),
							1, "EQ", left_title_flag, 1);
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Left side pane title is showing 2nd file scheduled name.......", 1, "EQ",
				left_title_flag, 1);
		/**
		 * Clicking on Switch Tasks Button
		 */
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("switchTasksBtn")) {
				TLM.accessTLM().addReport(" [ REPORT | TestCase ] : 'Clicked On Switch Tasks Button." + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Verifying Left and Right Pane after clicking Switch Task Button.
		 */
		right_title_flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("hierRightCol dojoxExpandoRight")) {
				WebElement right_child = ElementParser.accessParser().getFirstChildElement(elem);
				if (right_child.getAttribute("class") != null
						&& right_child.getAttribute("class").equals("dojoxExpandoTitle")
						&& right_child.getText().equals("aceofbase.mp4")) {
					right_title_flag++;
					TLM.accessTLM().addReport(" [ REPORT | TestCase ] : After switching task, Right side pane title is showing file name which is : " + right_child.getText(),
							1, "EQ", right_title_flag, 1);
				}
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] : Right side pane title is showing left pane file name.", 1, "EQ",
				right_title_flag, 1);

		left_title_flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getAttribute("class").contains("hierLeftCol dojoxExpandoLeft")) {
				WebElement left_child = ElementParser.accessParser().getFirstChildElement(elem);
				if (left_child.getAttribute("class") != null
						&& left_child.getAttribute("class").equals("dojoxExpandoTitle")
						&& left_child.getText().equals("CCD_final.mp4")) {
					left_title_flag++;
					TLM.accessTLM().addReport(" [ REPORT | TestCase ] : After switching task, Left side pane title is showing file name which is : " + left_child.getText(),
							1, "EQ", left_title_flag, 1);
				}
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Left side pane title is showing right pane file name.", 1, "EQ",
				left_title_flag, 1);
		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W198", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}