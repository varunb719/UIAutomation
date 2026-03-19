package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
//TODO:For Mac
public class NEG_GUI_J003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	TreeMap<String, String> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"< Verify that Baton application does not allows to register checker server if IP address is invalid format.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_J003");
		attributeMap
				.put("SVN_REVISION",
						"65003");
	}

	public NEG_GUI_J003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_J003 ..... ",
						1);
		String port  = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			port = "9000";
		}
		else{
			port = "5050";
		}
       
		/**
		 * Register a  Checker  
		 */
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", "1921.168.5.112");
		OuterMap.put("Port", port);
		checkersMap2.put(1, OuterMap);
		Checkers.accessCheckers().registerCheckerServers(checkersMap2);
	  
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(s.equals("0 of 1 checkers registered 1921.168.5.112@"+port+" : Invalid Address")){
//		if(s.equals("Checker could not be registered.")){
		
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application does not allows to register checker server if IP address is invalid format.................."
							 + " .. ", 1, "EQ",1, 1);
			return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application does not allows to register checker server if IP address is invalid format.................."
						 + " .. ", 1, "EQ",0, 1);
	}
	
		
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_J003 ..... ",
						1);
		
		
	
	}
}
