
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

public class TP_A_0279 {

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
				"<Verify that User is Not Allowed to Input Alphabets And Special Characters in Avg GOP Length>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0279");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_A_0279(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0279",1);

		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("GOP Structure");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("GOP Structure", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		Browser.getBrowserInstance().delay(2);
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist = tabparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)){
			if(elem.getAttribute("name")!=null && elem.getAttribute("name").equals("AvgGOPLength")){
				elem.clear();
				elem.sendKeys("AB#$%");
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Value for Average GOP Length has been updated", 1, "EQ", 1,1);
				break;
			}
		}
		/** Validation point 1. **/
		ElementParser tabparser2 = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
    	WebElement tablist2 = tabparser2.getElementObj();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(tablist2);
		int flag=0;
		if(s.equals("Number required")){
			flag+=1;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton throws error message if user enter special characters in Average GOP Length test field ............."
						 + " .. ", 1, "EQ",flag, 1);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0279", 1);
	}
}
