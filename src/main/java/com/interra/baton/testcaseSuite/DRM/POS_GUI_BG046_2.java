package com.interra.baton.testcaseSuite.DRM;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;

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

public class POS_GUI_BG046_2 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that user is not able to register 'Widevine'server under DRM server if uploaded licence does not have 'BatonWidevine' feature");
		attributeMap.put("JIRA_ID", "BTN-34730");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG046_2");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG046_2(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG046_2", 1);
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
		Browser.getBrowserInstance().delay(5);
		int flag = 0;
		LinkedHashMap<String, String> map2 = new LinkedHashMap<String, String>();

		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		System.out.println("MAP2 ::::: " + map2);
		for (String str : map2.keySet()) {
			if (str.contains("BatonWidevine")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("License Feature BatonWidevine is Enabled ", 1, "EQ", (flag == 1) ? 1 : 0, 1);
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Navigate to Widevine **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("Widevine")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Widevine icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);

		String xp = "//*[text()=\"License Server URL *\"]//following::input[@aria-disabled='true']";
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
		 * Enter the value 'https://license.uat.widevine.com' in the 'License Server
		 * URL' textbox.
		 **/
		int setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("License Server URL *",
				"https://license.uat.widevine.com");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/** Enter the value 'widevine_test' in the 'Provider Name' textbox. **/
		Browser.getBrowserInstance().delay(2);
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Provider Name *", "widevine_test");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**
		 * Enter the value
		 * '1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9' in the
		 * 'Signing Key' textbox.
		 **/
		Browser.getBrowserInstance().delay(2);
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Signing Key *",
				"1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**
		 * Enter the value 'd58ce954203b7c9a9a9d467f59839249' in the 'Signing IV'
		 * textbox.
		 **/
		Browser.getBrowserInstance().delay(2);
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Signing IV *",
				"d58ce954203b7c9a9a9d467f59839249");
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
		lic_comment.add("BatonWidevine");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		try {
			SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		try {
			SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("License");
		map2.clear();
		map2 = SuiteUtility.accessSuiteUtility().getLicenseInfo("checker", map2);
		// To check if the license is uploaded successfully.

		flag = 0;
		for (String str : map2.keySet()) {
			if (str.contains("BatonWidevine")) {
				if (map2.get(str).contains("icon false")) {
					flag++;
				}
			}
		}

		TLM.accessTLM().addReport("License Feature BatonWidevine is Disable ", 1, "EQ", (flag > 0) ? 1 : 0, 1);
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Navigate to Widevine **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("Widevine")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Widevine icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/** Click on Edit Button **/

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);

		xp = "//*[text()=\"License Server URL *\"]//following::input[@aria-disabled='true']";
		present = false;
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
		 * Enter the incorrect value 'https://license.u.widevine.com' in the 'License
		 * Server URL' textbox so that toaster message appears on the save.
		 **/
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("License Server URL *",
				"https://license.u.widevine.com");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/** Enter the value 'widevine_test' in the 'Provider Name' textbox. **/
		Browser.getBrowserInstance().delay(2);
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Provider Name *", "widevine_test");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**
		 * Enter the value
		 * '1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9' in the
		 * 'Signing Key' textbox.
		 **/
		Browser.getBrowserInstance().delay(2);
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Signing Key *",
				"1ae8ccd0e7985cc0b6203a55855a1034afc252980e970ca90e5202689f947ab9");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/**
		 * Enter the value 'd58ce954203b7c9a9a9d467f59839249' in the 'Signing IV'
		 * textbox.
		 **/
		Browser.getBrowserInstance().delay(2);
		setText = 0;
		setText = SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Signing IV *",
				"d58ce954203b7c9a9a9d467f59839249");
		if (setText == 1) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is set in the textbox. ", 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value is not set in the textbox. ", 1);
		}
		/** Click on Save Button. **/
		Browser.getBrowserInstance().delay(2);

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		int verified = 0;
		String msgDeleteALLTemplate = null;
		msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		verified = SuiteUtility.accessSuiteUtility().verifyToastContent("BatonWidevine feature is not present");
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : User is not able to register 'Widevine server' if license does not have BatonWidevine  Feature. ",
				1, "EQ", verified, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG046_2", 1);
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc//interrad_lic_testing_new.lic";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(new_license);
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}