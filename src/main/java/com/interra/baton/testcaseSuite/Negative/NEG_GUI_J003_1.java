package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_J003_1 {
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
		attributeMap.put("TESTCASE_ID", "NEG_GUI_J003_1");
		attributeMap
				.put("SVN_REVISION",
						"65003");
	}

	public NEG_GUI_J003_1(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_J003_1 ..... ",
						1);
       
		/**
		 * Register a  Checker  
		 */
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", "/jack");
		OuterMap.put("Port", "9000");
		checkersMap2.put(1, OuterMap);
		Checkers.accessCheckers().registerCheckerServers(checkersMap2);
	  
		
		String s= SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
		System.out.println(s);
		if(s.contains("Not a valid address")){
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
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_J003_1 ..... ",
						1);
		
		
	
	}
}
