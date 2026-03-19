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
public class NEG_GUI_J001 {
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
						"<Verify that Baton application does not allows to register same checker server twice.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_J001");
		attributeMap
				.put("SVN_REVISION",
						"65003");
		attributeMap.put("EDITION", "NotStandard");
	}

	public NEG_GUI_J001(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_J001 ..... ",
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
		OuterMap.put("Address", SuiteUtility.accessSuiteUtility().localChecker());
		OuterMap.put("Port", port);
		checkersMap2.put(1, OuterMap);
		this.registerCheckerServers(checkersMap2);
	  
		
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(s.equals("0 of 1 checkers registered "+SuiteUtility.accessSuiteUtility().localChecker()+"@"+port+" : This Checker is already registered.")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application does not allows to register same checker server twice................"
							 + " .. ", 1, "EQ",1, 1);
			return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application does not allows to register same checker server twice................."
						 + " .. ", 1, "EQ",0, 1);
	}
	
		
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_J001 ..... ",
						1);
		 
		
	
	}
	
	
	public void registerCheckerServers(TreeMap<Integer, HashMap<String, String>> checkersMap) {
		/********************************************************************************************
		 * <This API register a checker.> 
		 * 
		 * Parameter : 	TreeMap<Integer, HashMap<String, String>> checkersMap = new TreeMap<Integer, HashMap<String, String>>();
		 *    	        HashMap<String, String> innerMap = new HashMap<String, String>();
         *         		innerMap.put("Address", "192.168.5.112");
		 *              innerMap.put("Port", "9000");
		 *              checkersMap.put(1, innerMap);
		 *
		 * Calling : Checkers.accessCheckers().registerCheckerServers(checkersMap);		  
		 *********************************************************************************************/
		this.objBrowser.objTLM.addReport("ALB [Checker :: registerCheckerServers] : This API register a checker.", 1);
		System.out.println(checkersMap);
		int flag = 0;
		WebElement webelementpop = null;
		for (int key : checkersMap.keySet()) {
			if (Checkers.accessCheckers().isCheckersServerExists(checkersMap.get(key).get("Address"))) {
				ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
				WebElement wb = elementparser.getElementObj();
				WebUtility.accessWebUtility().selectFormButton(null, "Register");
				Browser.getBrowserInstance().delay(2);
				webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
				List<WebElement> tableElem = webelementpop.findElements(By.tagName("table"));
				Table objTable = new Table(tableElem.get(0));
				int col_Address = objTable.getColIdxOfHeader("Address *");
				int col_Port = objTable.getColIdxOfHeader("Port *");
				for (WebElement elem : objTable.getElementObjListOfCell(1, col_Address)) {
					for (WebElement inputElem : elem.findElements(By.tagName("input"))) {
						if (inputElem.isDisplayed()	&& inputElem.getAttribute("class").equals("dijitReset dijitInputInner")) {
							WebUtility.accessWebUtility().setElementText(inputElem, checkersMap.get(key).get("Address"));
							flag = 1;
							break;
						}
					}
					if (flag == 1) {
						break;
					}
				}
				for (WebElement elem : objTable.getElementObjListOfCell(1, col_Port)) {
					for (WebElement inputElem : elem.findElements(By.tagName("input"))) {
						if (inputElem.isDisplayed()	&& inputElem.getAttribute("class").equals("dijitReset dijitInputInner")) {
							WebUtility.accessWebUtility().setElementText(inputElem, checkersMap.get(key).get("Port"));
							flag = 2;
							break;
						}
					}
					if (flag == 2) {
						break;
					}
				}
				WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "register");
				// TODO Check toaster Messages. for validation.
			}
		}

	}
}
