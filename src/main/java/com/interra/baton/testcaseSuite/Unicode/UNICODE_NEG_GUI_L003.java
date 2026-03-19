package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:For Mac
public class UNICODE_NEG_GUI_L003 {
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
						"<Verify that the application does not allows the user to add same Pattern twice if pattern is named in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_L003");
		attributeMap
				.put("SVN_REVISION",
						"71529");
	}

	public UNICODE_NEG_GUI_L003(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_L003 ..... ",
						1);
       
		/**
		 * Adding the new Pattern
		 */
		Folders.accessFolders().addPatternExtension("뮻호뮻호","Pattern");
		/**
		 * Again Adding the same Pattern
		 */
		Folders.accessFolders().addPatternExtension("뮻호뮻호","Pattern");
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The Value of the Toater Message  is    "+s);
		if(s.equals("Error: Pattern already exists")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not allows the user to add same Pattern twice.........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not allows the user to add same Pattern twice.........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_L003 ..... ",
						1);
		
		 ArrayList<String> list= new ArrayList<String>();
		 list.add("뮻호뮻호");
		 Folders.accessFolders().deleteIgnoredFiles(list);
	
	}
}
