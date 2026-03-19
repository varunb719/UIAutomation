package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

//TODO: for Mac 
public class NEG_GUI_H001 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Login name and password field can not be blank.>");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_H001, NEG_GUI_H002");
		attributeMap.put("SVN_REVISION", "71690");
		attributeMap.put("EDITION", "NotStandard");
	}

	public NEG_GUI_H001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_H001,NEG_GUI_H002 ..... ", 1);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}

		/**
		 * Different Login Scenarios
		 */

		// 1. login name: admin, password: BLANK
		Home.accessHome().batonLogin("admin", " ", 1);

		// Verify Message
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("LOGIN_FORM");
		WebElement elem = elementparser.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (e.getText().equals("Login ID or password is incorrect. Please try again.")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Negative ] : Baton application should not allow the user to Login If password field is left empty"
								+ " .. ",
						1, "EQ", 1, 1);
				break;
			}
		}
		// 2. login name: BLANK, password: admin
		Home.accessHome().batonLogin(" ", "admin", 1);

		// Verify Message
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("LOGIN_FORM");
		WebElement elem1 = elementparser1.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("span", elem1)) {
			if (e.getText().equals("Login ID or password is incorrect. Please try again.")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Negative ] : Baton application should not allow the user to Login If username field is left empty"
								+ " .. ",
						1, "EQ", 1, 1);
			}
		}

		// 3. login name: BLANK, password: BLANK
		Home.accessHome().batonLogin(" ", " ", 1);

		// Verify Message
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("LOGIN_FORM");
		WebElement elem2 = elementparser2.getElementObj();
		for (WebElement e : ElementParser.accessParser().getListOfElements("span", elem2)) {
			if (e.getText().equals("Login ID or password is incorrect. Please try again.")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Negative ] : Baton application should not allow the user to Login If username and password  field is left empty"
								+ " .. ",
						1, "EQ", 1, 1);
			}
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_H001 ..... ", 1);
		Home.accessHome().batonLogin("admin", "admin", 1);

	}
}
