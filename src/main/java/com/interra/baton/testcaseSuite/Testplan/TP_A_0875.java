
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

public class TP_A_0875 {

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
				"Verify that in Search page, a Search Test Plan text box is there in the test plan selector dialog to search the test plans."+
		"Verify that whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0875, TP_A_0876");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_A_0875(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0875, TP_A_1420",
				1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals("Search")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);

		// //To hide the Search Page left side
		// ElementParser elementparser4 = ElementParser.accessParser()
		// .processElementAsForm("CENTER_FORM");
		// WebElement wb4 = elementparser4.getElementObj();
		// List<WebElement> l= new ArrayList<WebElement>();
		// l=ElementParser.accessParser().getListOfElements("ALL", wb4);
		// for(WebElement e:l){
		//
		// if(null!=e.getAttribute("title") &&
		// e.getAttribute("title").equals("Hide Saved Searches")){
		// e.click();
		// break;
		// }
		// }
		//
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();

		for (WebElement e : ElementParser.accessParser().getListOfElements("img", wb)) {
			if (null != e.getAttribute("src") 
					// && e.getAttribute("src").contains("/resource/image/new_image/planner/testplan_generic_normal.svg")) {
					&& e.getAttribute("src").contains("/resource/image/base/planner/testplan_generic_normal.svg")) {
					
				WebUtility.accessWebUtility().clickElement(e);
				break;
			}
		}

		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("input", webelementpop)) {
			if (null != e.getAttribute("data-dojo-attach-point")
					&& e.getAttribute("data-dojo-attach-point").contains("searchTP")) {

				e.clear();
				e.click();
				e.sendKeys("Advanced");
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement element : ElementParser.accessParser().getListOfElements("option", webelementpop)) {
			if (element.getText().equals("50")) {
				TLM.accessTLM().addReport(" [ Folders | Click on Row Page ] : " + "Row per page 50 selected " + " .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		List<String> testPlanName = new ArrayList<String>();
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", webelementpop)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
					// System.out.println("Inner Row error");
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan for the testplan is  " + testPlanName);
		if (testPlanName.contains("Advanced Systems Format (ASF) Test Plan")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0875, TP_A_1420", 1);

	}
}