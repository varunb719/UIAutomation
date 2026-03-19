package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0759 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that long named testplan can be searched on the Test Plan page, and search text box appears properly for this case>"
						+ "Verify that testplan can be searched based on numerics on the Test Plan page"
						+ "Verify that Search is applicable to only the test plan name, and no other fields get searched on the Test Plan page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0759, TP_A_0760, TP_A_0761");
		attributeMap.put("SVN_REVISION", "<77807>");
	}

	public TP_A_0759(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "RenameTestplan");
		Testplan.accessTestplan().renamingTestplan("RenameTestplan", "RenamingTestPlanWithLongNameTCTP1253");
		/*******************
		 * TP_A_0759 Verify that long named testplan can be searched on the
		 * Test Plan page, and search text box appears properly for this case *
		 *******************/

		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("RenamingTestPlanWithLongName");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		List<String> testPlanName = new ArrayList<String>();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan found is " + testPlanName);
		if (testPlanName.contains("RenamingTestPlanWithLongNameTCTP1253")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}

		/*******************
		 * TP_A_1254 Verify that testplan can be searched based on numerics on
		 * the Test Plan page*
		 *******************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().renamingTestplan("RenamingTestPlanWithLongNameTCTP1253", "AS-11 Test Plan");
		list.clear();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("11");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		testPlanName.clear();
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan found is " + testPlanName);
		if (testPlanName.contains("AS-11 Test Plan")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}
		/*******************
		 * TP_A_1255 Verify that Search is applicable to only the test plan name, and no other fields get searched on the Test Plan page*
		 *******************/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		list.clear();
		list = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("Test Plan for Elementary Data Files");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		testPlanName.clear();
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser.getElementObj();
		int flag=0;
			for (WebElement tab : ElementParser.accessParser().getListOfElements("div", wb)) {
						if(tab.getText().equals("Test Plan(s) not found")){
							flag++;
							break;
			}
		} 
		
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : Search is applicable to only the test plan name, and no other fields get searched on the Test Plan page",
					1, "EQ", flag, 1);
			
			
	}
	
	

	/*******************
	 * Clean the State
	 * 
	 * @throws XmlRpcException
	 * *
	 *******************/

	public final void cleanState() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0759, TP_A_1254, TP_A_1255 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AS-11 Test Plan");
	}

	
}