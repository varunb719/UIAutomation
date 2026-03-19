package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0073 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that 'Selective Analysis' check-box in test plan settings is shown active for Level 2 and Level 3 test plans.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0073");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_J_0073(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// open testplan
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		/*** Codition 1 ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2 (Full Parsing)");
		Browser.getBrowserInstance().delay(5);
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		TLM.accessTLM().addReport("[Report_1 ]: Selective Analysis is Disabled ",1, "EQ", ele.isDisplayed() ?0:1, 1);
		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
		Browser.getBrowserInstance().delay(5);
		ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		TLM.accessTLM().addReport("[Report_2 ]: Selective Analysis is Enabled ",1, "EQ", ele.isDisplayed() ?0:1, 1);
		
		/*** Codition 2 ***/
		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(0);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("3 (Full Decoding)");
		Browser.getBrowserInstance().delay(5);
		
		ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		TLM.accessTLM().addReport("[Report_3 ]: Selective Analysis is Enabled ",1, "EQ", ele.isDisplayed() ?0:1, 1);
		
//		Testplan.accessTestplan().openTestplan("Video Test Plan");
//		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
//			if (elem.getText().trim().equals("Test Plan Settings")) {
//				TLM.accessTLM()
//						.addReport(
//								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
//										+ " .. ",
//								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
//			/** TP_J_0073 : Check for level 2 and three**/
//		//click on the radio button for Level 2 Header
////				for (WebElement ele : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("TP_LEVELTABLE").getElementObj())) {
////					if (ele.getAttribute("value")!=null && ele.getAttribute("value").equals("2 (Full Parsing)")) {
////						TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] :Clicked on level 2 header",
////								1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
////						break;
////					}
////				}
//		
//		//updated code for test plan level selection as per 7.5
//		WebElement elem2 = TestplanOR.getElement("TESTPLAN_LEVEL_DROPDOWN");
//		WebUtilityNew.accessWebUtilityNew().clickElement(elem2);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("2 (Full Parsing)");
//				
//				outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//					if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("SelectiveAnalysis")) {
//						for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
//							if (ele.getTagName().equals("input") && ele.getTagName().equals("input")&& ele.getAttribute("type").equals("checkbox") && ele.isEnabled()) {
//								ele.click();
//								flag = 1;
//								break outer;
//								}
//							}
//						}
//				}
//			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : The selective analysis checkbox is Active after selecting level 2 header",
//					1, "EQ", flag, 1);
//			flag= 0;
//			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//				if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("SelectiveAnalysis")) {
//					for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
//						if (ele.getTagName().equals("input") && ele.getAttribute("aria-checked") != null
//								&& ele.getAttribute("aria-checked").equals("true")) {
//							ele.click();
//							flag = 1;
//							break outer;
//							}
//						}
//					}
//			}
//			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : The selective analysis checkbox has been enabled",
//					1, "EQ", flag, 1);
//			//click on the radio button for Level 3 Header
////			for (WebElement ele : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("TP_LEVELTABLE").getElementObj())) {
////				if (ele.getAttribute("value")!=null && ele.getAttribute("value").equals("3 (Full Decoding)")) {
////					TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] :Clicked on level 3 header",
////							1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
////					break;
////				}
////			}
//			
//			//updated code for test plan level selection as per 7.5
//			WebElement el1 = TestplanOR.getElement("TESTPLAN_LEVEL_DROPDOWN");
//			WebUtilityNew.accessWebUtilityNew().clickElement(el1);
//			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("3 (Full Decoding)");
//			
//			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//				if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("SelectiveAnalysis")) {
//					for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
//						if (ele.getTagName().equals("input") && ele.getTagName().equals("input")&& ele.getAttribute("type").equals("checkbox") && ele.isEnabled()) {
//							ele.click();
//							flag = 1;
//							break outer;
//							}
//						}
//					}
//			}
//		TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : The selective analysis checkbox is Active after selecting level 3 header",
//				1, "EQ", flag, 1);
//		flag= 0;
//		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("SelectiveAnalysis")) {
//				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
//					if (ele.getTagName().equals("input") && ele.getAttribute("aria-checked") != null
//							&& ele.getAttribute("aria-checked").equals("true")) {
//						flag = 1;
//						break outer;
//						}
//					}
//				}
//		}
//		TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : The selective analysis checkbox has been disabled",
//				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0073 ..... ", 1);
		
	}
}