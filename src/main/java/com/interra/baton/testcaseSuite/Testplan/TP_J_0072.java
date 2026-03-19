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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0072 {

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
				"<Verify that 'Selective Analysis' check-box in test plan settings is shown inactive for Level 1 test plans.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0072");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_J_0072(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : Execution initiated for TP_J_0072 ..... ", 1);
		// open testplan
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				TLM.accessTLM()
						.addReport(
								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
										+ " .. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();

		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("SelectiveAnalysis")) {
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
					if (ele.getTagName().equals("input")&& ele.getAttribute("type").equals("checkbox") && ele.isEnabled()) {
						flag = 1;
						break outer;
						}
					}
				}
		}
		TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : The selective analysis checkbox is active",
				1, "EQ", flag , 1);
		flag=0;
		
		//updated code for test plan level selection as per 7.5
		WebElement elem2 = TestplanOR.getElement("TESTPLAN_LEVEL_DROPDOWN");
		WebUtilityNew.accessWebUtilityNew().clickElement(elem2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("1 (Only Headers)");
		
		
		//click on the radio button for Level 1 Header
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("TP_LEVELTABLE").getElementObj())) {
//			if (ele.getAttribute("value")!=null && ele.getAttribute("value").equals("1 (Only Headers)")) {
//				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] :Clicked on level 1 header",
//						1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
//				break;
//			}
//		}
			outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
				if (elem.getAttribute("id") != null && elem.getAttribute("id").equals("SelectiveAnalysis")) {
					for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem) ) {
						if (ele.getTagName().equals("input") && ele.getTagName().equals("input")&& ele.getAttribute("type").equals("checkbox") && !ele.isEnabled()) {
							flag = 1;
							break outer;
							}
						}
					}
			}
		TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : The selective analysis checkbox is inactive after selecting level 1 header",
				1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0072 ..... ", 1);
		
	}
}