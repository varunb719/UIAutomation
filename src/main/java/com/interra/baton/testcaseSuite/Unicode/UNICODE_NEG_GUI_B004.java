package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.junit.runners.Suite;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class UNICODE_NEG_GUI_B004 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that Baton application fails to register a folder when user try to register a folder with invalid path on local  drive   >");
		attributeMap.put("JIRA_ID", "BTN-27585");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_B004");
		attributeMap.put("SVN_REVISION","71477");
	}

	public UNICODE_NEG_GUI_B004(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_B004 ..... ",
						1);
       
		
		
		/**
		 * Register a  Wrong Local  location, 
		 */
		map = new TreeMap<String, String>();
		map.put("Location *","C://뮻호뮻호");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"SAN", map, 1);
		/**
		 * 
		 * The toaster message will be "Unable to register the content location. Exception:"
		 */
		
		
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location");
//		 TODO : Issue 	BTN-27585
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to register a folder when user try to register a folder with invalid path on local  drive............."
						 + " .. ", 1, "EQ",flag, 1);
		
	}
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_B004 ..... ",
						1);

		
	
	}
}
