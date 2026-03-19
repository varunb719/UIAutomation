package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W199 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that user can select any 2 tracks using button 'Compare Selected Tracks'.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W199");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_W199(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W199", 1);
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
		/**
		 * Clicking on Master check to select two files.
		 */
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Master Checkbox on Tasks Page. ", 1, "EQ",
				WebUtility.accessWebUtility()
						.clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("File")),
				1);
		String winHandleBefore = objBrowser.getDriverInstance().getWindowHandle();
		/**
		 * Click on Compare Button.
		 */
		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Compare");
		WebUtility.accessWebUtility().selectFormButton(null, "Compare");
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
		 * Clicking on Compare selected tracks Button
		 */
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("compareSelectedBtn")) {
				TLM.accessTLM().addReport(
						" [ REPORT | TestCase ] : 'Clicked On Compare selected tracks Button." + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}
		/**
		 * Verifying the toaster message.
		 */
		String toasterMessage = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Toaster message is :" + toasterMessage, 1);
		int flag = 0;
		if (toasterMessage.contains("Tracks not selected for comparison. Please select tracks to compare.")) {
			flag++;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster message appears. ", 1, "EQ", flag, 1);
		/**
		 * Clicking on One Audio Track from Right side
		 */

		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("hierRightCol dojoxExpandoRight")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span", elm)) {
					if (elem.isDisplayed() && elem.getText().contains("AAC Audio")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase : Clicked on Audio Track on right side. ]",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Clicking on One Video Track from left side.
		 */
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("hierLeftCol dojoxExpandoLeft")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span", elm)) {
					if (elem.isDisplayed() && elem.getText().contains("MPEG4 Video")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase : Clicked on Video Track on left side. ]",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Clicking on Compare Selected Tracks Button
		 */
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("compareSelectedBtn")) {
				TLM.accessTLM().addReport(
						" [ REPORT | TestCase ] : 'Clicked On Compare selected tracks Button." + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}
		/**
		 * Verifying the toaster message.
		 */
		String toasterMessage1 = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Toaster message is :" + toasterMessage1, 1);
		flag = 0;
		if (toasterMessage1.contains("A video track cannot be compared with an audio track.")) {
			flag++;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Toaster message appears. ", 1, "EQ", flag, 1);
		/**
		 * Clicking on one Audio track from the left side as it is already
		 * selected on the right side.
		 */
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("hierLeftCol dojoxExpandoLeft")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("span", elm)) {
					if (elem.isDisplayed() && elem.getText().contains("AAC Audio")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Audio Track on left side.",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Clicking on Compare Selected Tracks Button
		 */
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("button",
//				ElementParser.accessParser().processElementAsForm("COMPARE_VR_BOTTOMBUTTON").getElementObj())) {
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elemObjbutton.getAttribute("data-dojo-attach-point") != null
					&& elemObjbutton.getAttribute("data-dojo-attach-point").equals("compareSelectedBtn")) {
				TLM.accessTLM().addReport(
						" [ REPORT | TestCase ] : 'Clicked On Compare selected tracks Button." + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elemObjbutton), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Verifying that the comparison is displayed.
		 */
		flag = 0;
		for (WebElement elemObjbutton : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			System.out.println(elemObjbutton.getText());
			if (elemObjbutton.getText().equals("Info") || elemObjbutton.getText().equals("Errors")) {
				flag++;
			}
			if (flag == 2) {
				break;
			}
		}
		System.out.println("Value of flag is : " + flag);
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Info , Errors and Summary Tab is shown for comparison. ", 1,
				"EQ", flag, 2);

		if(!winHandleBefore.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())){
			objBrowser.getDriverInstance().close();
			objBrowser.getDriverInstance().switchTo().window(winHandleBefore);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_W199", 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}