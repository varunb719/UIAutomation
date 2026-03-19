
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

public class TP_A_0901 {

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
				"Verify GOP count accept numeric value and throws error for alphabet and special character and decimal value."
				+"Verify GOP count should not accept values less than 0."
						+"Verify GOP count accept numeric value and throws error for alphabet and special character and decimal value."
				+"Verify Max GOP length should not accept values less than 0.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0901, TP_A_0902, TP_A_0906, TP_A_0908");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public TP_A_0901(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0901, TP_A_1497, TP_A_1501, TP_A_1503 ", 1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1496");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);

		Testplan.accessTestplan().openTestplan("TestPlanFromScratch1496");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("GOP Structure", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("GOPCount")){
				elem.clear();
				elem.sendKeys("AB#$%");
				break;
			}
		}
		flag = 0;
		/** Validation point 1. **/
		ElementParser tabparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist2 = tabparser2.getElementObj();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(tablist2);
		int flag=0;
		if(s.equals("Number required")){
			flag+=1;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton throws error message if user enter special characters in GOP COUNT field ............."
						 + " .. ", 1, "EQ",flag, 1);
		
		//TP_A_1947
		// Verify GOP count should not accept values less than 0.

		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("GOPCount")){
				elem.clear();
				elem.sendKeys("-1");
				elem.click();
				break;
			}
		}
		
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
			}
		}
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		
		flag=0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)){
			if(elem.getText().contains("Invalid criteria specified for GOP Structure > GOP Count. Error: Invalid restriction v > -1. Restriction can not be negative.")){
				flag++;
				break;
			}
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | TestPlan ] : Baton throws error message if user enter value less than 0 in GOP COUNT field ............."
						 + " .. ", 1, "EQ",flag, 1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		//TP_A_1501
		 tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	 tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("GOPLength")){
				elem.clear();
				elem.sendKeys("AB#$%");
				break;
			}
		}
		flag = 0;
		/** Validation point 1. **/
		 tabparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	 tablist2 = tabparser2.getElementObj();
    	 s = null;
		 s=SuiteUtility.accessSuiteUtility().getToolTipMessage(tablist2);
		 flag=0;
		if(s.equals("Number required")){
			flag+=1;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton throws error message if user enter special characters in MAX GOP length  field ............."
						 + " .. ", 1, "EQ",flag, 1);
		
		//TP_A_1503
		//Verify Max GOP Length should not accept values less than 0.

		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("GOPLength")){
				elem.clear();
				elem.sendKeys("-1");
				elem.click();
				break;
			}
		}
		
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM
						.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);
			}
		}
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		
		flag=0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)){
			if(elem.getText().contains("Invalid criteria specified for GOP Structure > Max GOP Length. Error: Invalid restriction v > -1. Restriction can not be negative.")){
				flag++;
				break;
			}
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | TestPlan ] : Baton throws error message if user enter value less than 0 in Max GOP Length  field ............."
						 + " .. ", 1, "EQ",flag, 1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(
				" [ MESS | cleanState ] : Execution initiated for TP_A_0901, TP_A_1497, TP_A_1501, TP_A_1503 ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1496");;


	}
}