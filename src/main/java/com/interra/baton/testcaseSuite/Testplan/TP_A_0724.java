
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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0724 {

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
				"<Verify that a new setting 'Detect licensed languages only' should be present in related settings of Language check.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0724");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_A_0724(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0724", 1);
		Testplan.accessTestplan().openTestplan("Audio Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");

		// Click on the feature
		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("table", fe)) {
			Table objTable = new Table(tab1);
			int Row = objTable.getRowCount();
			for (int i = 0; i < Row; i++) {
				for (WebElement elem : objTable.getElementObjListOfCell(i, 0)) {
					try {
						if (elem.getText().trim().equals("Language")) {
							TLM.accessTLM().addReport(
									" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim()
											+ " Feature ",
									1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
							break;
						}
					} catch (Exception e) {
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
			try {
				if (elem.getText() != null && elem.getText().equals("Related Settings")) {
					elem.click();
					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the " + elem.getText() + " tab", 1,
							"EQ", 1, 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();
		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("td", elem)) {
			if (ele.getAttribute("componentname") != null
					&& ele.getAttribute("componentname").equals("DetectLicenseLanguagesOnly")) {
				for (WebElement wb : ElementParser.accessParser().getListOfDescendantElements(ele)) {
					if (wb.getTagName().equals("input") && wb.getAttribute("role") != null
							&& wb.getAttribute("role").equals("checkbox")
							&& wb.getAttribute("aria-checked").equals("false")) {
						flag++;
						break outer;
					}
				}
			}

		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :A new setting 'Detect licensed languages only' ise present in related settings of Language check and is disabled ", 1,
				"EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0724 ..... ", 1);
	}
}