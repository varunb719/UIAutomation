package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_NEG_GUI_B002 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that same location can not be added twice if location is in unicode chars.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_B002");
		attributeMap.put("SVN_REVISION", "71477");
	}

	public UNICODE_NEG_GUI_B002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_B002 ..... ", 1);
		String path = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		File folder = new File(path + "/��ƫ�ƫ��");
		if (folder.isDirectory()) {

		} else {
			folder.mkdir();
		}

		/**
		 * Register a Local location,
		 */
//		//String path = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		map = new TreeMap<String, String>();
		map.put("Location *", path + "/��ƫ�ƫ��");
		// ContentLoc.accessContentLoc().registerContentLoaction(
		// "SAN", map, 1);

		/**
		 * Again register a content Location with same parameter The toaster message
		 * will be "Unable to register the content location. Exception: This content
		 * location is already registered."
		 */

		// ContentLoc.accessContentLoc().gotoContentLocationPage();
//		ContentLoc.accessContentLoc().registerContentLoaction(
//				"Local", map, 1);
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		ContentLoc.accessContentLoc().select_Content_Location("SAN");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Location *", "Edit", path + "/��ƫ�ƫ��",
				"Forward");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Register");
		String s = null;
		s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The toaster messgaeee   " + s);
		if (s.contains("Success")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | CONTENTLOC ] : Baton application should not allow the user to register two Local Content Location............."
							+ " .. ",
					1, "EQ", 1, 1);
		}
		
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);

		ContentLoc.accessContentLoc().gotoContentLocationPage();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		ContentLoc.accessContentLoc().select_Content_Location("SAN");
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Location *", "Edit", path + "/��ƫ�ƫ��",
				"Forward");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Register");
		s = null;
		s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The toaster messgaeee   " + s);
		if (s.contains(
				"Unable to register the content location. Exception: Content Location with same path already exists")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | CONTENTLOC ] : Baton application should not allow the user to register two Local Content Location............."
							+ " .. ",
					1, "EQ", 1, 1);
			return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | CONTENTLOC ] : Baton application should not allow the user to register two Local Content Location............."
						+ " .. ",
				1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_B002 ..... ", 1);

		String s = map.get("Location *") + " on " + SuiteUtility.accessSuiteUtility().getSystemName();
		String[] contentLoc = { s };
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);

	}
}
