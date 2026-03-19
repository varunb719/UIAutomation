package com.interra.baton.testcaseSuite.DRM;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.NoSuchElementException;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.DRM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG046_1 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that user is not able to register 'PlayReady'server under DRM server if uploaded licence does not have 'BatonPlayReady' feature");
		attributeMap.put("JIRA_ID", "BTN-34730");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG046_1");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG046_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG046_1", 1);
		Navigator.navigateTo("SETUP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("License")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		int flag = 0;
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();

		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		System.out.println("MAP2 ::::: " + map2);
		for (String str : map2.keySet()) {
			if (str.contains("BatonPlayReady")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("License Feature BatonPlayReady is Enabled ", 1, "EQ", (flag == 1) ? 1 : 0, 1);
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Navigate to Playready **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("PlayReady")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PlayReady icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}

		/** Click on Edit Button **/
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Edit");
		Browser.getBrowserInstance().delay(5);

		String xp = "//*[text()=\"Key Seed *\"]//following::input[@aria-disabled='true']";
		boolean present;
		try {
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xp));
			present = true;
		} catch (Exception e) {
			present = false;
		}
		if (present) {
			DRM.accessDRM().EnableDisableDRMSlidder();
		}

		Browser.getBrowserInstance().delay(2);

		/**
		 * Enter the value
		 * 'f5ebad0ccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df' in the 'Key
		 * seed' textbox.
		 **/
		int setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Key Seed *",
				"f5ebad0ccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}

		/** Click on Save Button. **/
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BatonPlayReady");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("License");
		// To check if the license is uploaded successfully.
		map2.clear();
		flag = 0;
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		System.out.println("MAP2 ::::: " + map2);
		if (map2.get("BatonPlayReady").contains("icon false")) {
			flag++;
		}
		TLM.accessTLM().addReport("License Feature BatonPlayReady is Disable ", 1, "EQ", (flag > 0) ? 1 : 0, 1);
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Navigate to Playready **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("PlayReady")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PlayReady icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/** Click on Edit Button **/

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		/**
		 * Enter the incorrect value
		 * 'f5abcdcccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df' in the 'Key
		 * seed' textbox inorder to verify the toaster message when clicked on 'Save'
		 * Button.
		 **/
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Key Seed *",
				"f5abcdcccc6e661fa950e171ad7757f8dd2ef89ea723e5de6c4ace0064df");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/** Click on Save Button. **/
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		int verified = 0;
		verified = SuiteUtility.accessSuiteUtility().verifyToastContent("BatonPlayReady feature is not present");
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : User is not able to register 'Playready server' if license does not have BatonPlayReady  Feature. ",
				1, "EQ", verified, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG046_1", 1);
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}