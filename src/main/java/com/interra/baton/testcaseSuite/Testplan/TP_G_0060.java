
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

public class TP_G_0060 {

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
				"Verify that  the Severity of  the Check “Word Matcher” has a new Option “Info” in  Subtitle ."+
		"Verify that  the Severity of  the Check “Word Matcher” has a new Option “Info” in  Closed Caption ."
						+"Verify that frame rate check under subtitle is visible if user create a new test plan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_G_0060,TP_G_0061");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_G_0060(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0060, TP_G_0061",1);
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1410");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Text Formats");
		ElementeryFormats.put("Elementary Text Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch( WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(3);
		
		Testplan.accessTestplan().selectTestplanSection("Subtitle");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("Word Matcher");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("Word Matcher").get("Log").equals("---")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Word Matcher check is not loggable", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Word Matcher check is not loggable", 1, "EQ", 0, 1);
		}
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Word Matcher", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);
		
		
    	 ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	 WebElement wb = tabparser.getElementObj();

			List<WebElement> list_2 = new ArrayList<WebElement>();
			list_2 = ElementParser.accessParser().getListOfElements("table", wb);
			for (WebElement e : list_2) {
				if (e.getAttribute("role") != null && e.getAttribute("role").equals(
						"listbox")) {
					e.click();
					break;
				}
			}
			list_2.clear();
			flag=0;
			elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
			wb = elementparser1.getElementObj();
			list_2 = ElementParser.accessParser().getListOfElements("tr", wb);
			for (WebElement elem : list_2) {
				System.out.println(elem.getAttribute("aria-label"));
				if(elem.getAttribute("aria-label")!=null && elem.getAttribute("aria-label").trim().equals("Info")){
					flag++;
					break;
				}
			}
    	 
    	 TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Info field is added in the dropdown option of Word Matcher>>Subtitle ",1,"EQ",flag, 1);
    	 
    					
    	 /************************
 		 TP_G_0061
 		 ************************/
    	 Testplan.accessTestplan().selectTestplanSection("Closed Caption");
 		 FeatureList.clear();
 		 FeatureList.add("Word Matcher");
 		 data.clear();
 		
 		 data =  Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
 		 System.out.println(data);
 		 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
 		/********** Validate The log and checks. *************/
 		if (data.get("Word Matcher").get("Log").equals("---")) {
 			TLM.accessTLM().addReport(
 					" [ REPORT | Testcase ] : Word Matcher check for section Closed Caption is not loggable", 1, "EQ", 1, 1);
 		} else {
 			TLM.accessTLM().addReport(
 					" [ REPORT | Testcase ] : Word Matcher check for section Closed Caption is not loggable", 1, "EQ", 0, 1);
 		}
    	
//    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0060,TP_G_0061", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		Object object = null ;
		Vector para = new Vector();
		para.addElement("TestPlanFromScratch1410");
		try{
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if(object.toString().equals("true")){
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......",1,"EQ", 1, 1);
			}else{ 
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......",1,"EQ", 0, 1);
				}
			}catch(Exception e){
				e.printStackTrace();
				}	
	
		
	}
}