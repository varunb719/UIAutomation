package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0462 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Text Dropout option is displayed only First criteria>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0462");
		attributeMap.put("SVN_REVISION", "74675");
	}

	public TP_A_0462 (Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0462",1);
		/******** TP_A_0553, Go to testplan page. ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		/******** Verify Combinations Field has been added ***********/
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
		WebElement tab = tabparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
		for (WebElement elem : List1) {
			try {
				if (elem.getText().trim().equals("Combinations")) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : A new section named Combinations has been added", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("td", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Common")) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicking done on " + elem.getText() + " Section.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		/******** TP_A_0554 Validate checks. ***********/
		/******** Click On Add Combination Check button ***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {

			if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Add Combination Check")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add Combination check button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dialogTableWithoutBorder")) {
				if (elem.getText() != null && elem.getText().contains("Select First Check")) {
					for (WebElement inner : ElementParser.accessParser().getListOfElements("option", elem)) {
						if (inner.getText().equals("Text Dropout")) {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Text Dropout", 1, "EQ",
									WebUtility.accessWebUtility().clickElement(inner), 1);
							break outer;

						}
					}
				}
			}
		}
		int flag = 0;
		WebElement popupafter = SuiteUtility.accessSuiteUtility().getBatonPopup();
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popupafter)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dialogTableWithoutBorder")) {
				if (elem.getText() != null && elem.getText().contains("Select Second Check")) {
					//Validate that the option list size is only one and the text is Silence
					if (ElementParser.accessParser().getListOfElements("option", elem).size() == 1) {
						for (WebElement inner : ElementParser.accessParser().getListOfElements("option", elem)) {
							if (inner.getAttribute("value") != null && inner.getAttribute("value").equals("Silence")) {
								flag = 1;
								break outer;
							}
						}
					}
				}
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :Silence is only found after slecting TextDropOut is check 1",
				1, "EQ", flag == 1 ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0462", 1);
	}
}
