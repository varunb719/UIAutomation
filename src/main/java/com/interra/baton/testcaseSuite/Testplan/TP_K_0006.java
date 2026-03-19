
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
import com.interra.baton.library.appSpecificLib.Accounts;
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

public class TP_K_0006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton would  register unicode eye ball QC checks at global level.+"
				+ "Verify that Baton would register special character eye ball checks at global level."
				+"");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_K_0006, TP_K_0007");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public TP_K_0006(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0006,TC_TP_1140", 1);
		/******** Go to testplan page. ***********/
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Type *", "Video");
		map.put("Name *", "がぎぐげごぐゎゅぎょ");
		map.put("Label *", "がぎぐげごぐゎゅぎょ");
		map.put("Description", "がぎぐげごぐゎゅぎょがぎぐげごぐゎゅぎょがぎぐげごぐゎゅぎょ");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
		
		
			
		/********Verify New Eye Ball QC check added ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video");
		ArrayList<String> FeatureList = new ArrayList<String>();
		FeatureList.add("がぎぐげごぐゎゅぎょ");
		HashMap<String, HashMap<String, String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data, 1);
		/********** Validate The log and checks. *************/
		if (data.get("がぎぐげごぐゎゅぎょ").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check with unicode name has been added and is visible in Test Plan ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check with unicode name has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
		}
		
		/*******************
		 *TC_TP_1140
		 * Verify that Baton would register special character eye ball checks at global level. *
		 *******************/
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/EyeballQC");
		map.clear();
		map.put("Type *", "Video");
		map.put("Name *", "@@##!!");
		map.put("Label *", "@@##!!");
		map.put("Description", "@@##!!@@##!!@@##!!");
		Testplan.accessTestplan().CreateEyeBallQCChecks(map);
		
		
			
		/********Verify New Eye Ball QC check added ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video");
		FeatureList.clear();
		FeatureList.add("@@##!!");
		HashMap<String, HashMap<String, String>> data1 = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data1);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data : . " + data1, 1);
		/********** Validate The log and checks. *************/
		if (data1.get("@@##!!").get("Check").equals("OFF")) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check with unicode name has been added and is visible in Test Plan ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : New Eye Ball Check with unicode name has been added and is visible in Test Plan ", 1, "EQ", 0, 1);
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TC_TP_1136,TC_TP_1137", 1);
		List<String> list = new ArrayList<String>();
		list.add("All");
		Testplan.accessTestplan().DeleteEyeBallQCChecks(list);
	}
}
