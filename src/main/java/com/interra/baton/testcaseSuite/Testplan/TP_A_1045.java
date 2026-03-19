package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1045 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton gives warning message when user enable 'Use Accelerated Mode Decoder' at test plan setting if compression mode is enabled.");
		attributeMap.put("JIRA_ID", "BTN-33088");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_1045");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_1045(Browser browser) {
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
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for TP_A_1045", 1);
		/**
		 * Reimport Global Test Plan for its default state
		 */
		//Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Browser.getBrowserInstance().delay(5);
		/**
		 * Copied Global Test plan to a new test plan.
		 */
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_1045");
		Testplan.accessTestplan().openTestplan("TP_A_1045");
		/**
		 * Open Settings of test plan and checked the checkbox after the label
		 * H.264 Video Settings
		 */
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("H.264 Video settings");
		WebElement element = SuiteUtility.accessSuiteUtility()
				.getDisabledInputElementAfterText("Use Accelerated Mode Decoder");
		/**
		 * If the checkbox is already true then leave else click the dropdown
		 * and update the checkbox.
		 */
		boolean checked = false;
		if (element.getAttribute("type") != null && element.getAttribute("type").equals("checkbox")
				&& element.getAttribute("aria-checked").equals("true")) {
			checked = true;
		}
		if (checked) {
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Use Accelerated Mode Decoder");
				SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
			
			TLM.accessTLM().addReport("[REPORT | Testcase ]: Clicked on Checkbox inorder to select.", 1, "EQ",
					WebUtility.accessWebUtility().clickElement(
							SuiteUtility.accessSuiteUtility().getInputElementAfterText("Use Accelerated Mode Decoder")),
					1);
		}
		/** Clicked to save the changes in Settings. **/
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Testplan.accessTestplan().openTestplan("TP_A_1045");
		/**
		 * Navigated to section and feature in Test plan and select the checkbox
		 * for check and log.
		 **/
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TLM.accessTLM().addReport("[REPORT | Testcase] : Set Checkbox for Compression Score in Video Quality", 1, "EQ",
				TestplanNew.accessTestplanNew().setCheckForFeature("CompressionScore"), 1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : Set Checkbox for Compression Score in Video Quality", 1, "EQ",
				TestplanNew.accessTestplanNew().setLogForFeature("CompressionScore"), 1);
		/** Clicked on the Save changes button. **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON").getElementObj())) {
			if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Clicked on saved changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}

		/** Navigate Back to Test Plan Settings **/
		Testplan.accessTestplan().openTestplan("TP_A_1045");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("H.264 Video settings");

		TLM.accessTLM().addReport("[REPORT | Testcase ]: Clicked on Checkbox inorder to select.", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(
						SuiteUtility.accessSuiteUtility().getInputElementAfterText("Use Accelerated Mode Decoder")),
				1);

		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON").getElementObj())) {
			if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
				TLM.accessTLM().addReport(" [ Report | Testcases ] : Clicked on saved changes button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}

		/** Look for the Popup that appears. **/
		WebElement savePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		int flag = 0;
		if (savePopup != null) {
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Popup has appeared successfully!!.", 1, "EQ", flag, 1);
		/** Verify the Label that appears that in the checkbox. **/
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", savePopup)) {
			if (ele.isDisplayed() && ele.getText().contains(
					"Compression Score Check will not be performed as accelerated mode of H264 video is enabled in the testplan settings.")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Verified the message appears on the Popup. ", 1, "EQ",
						1, 1);
				return;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Verified the message appears on the Popup. ", 1, "EQ",
				0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1045..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1045");
	}
}
