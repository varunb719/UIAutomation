package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class UNICODE_NEG_GUI_L002 {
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
						"<Verify that the application does not allows the user to add same  extension twice if extension is named in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_L002");
		attributeMap
				.put("SVN_REVISION",
						"71529");
	}

	public UNICODE_NEG_GUI_L002(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_L002 ..... ",
						1);
       
		/**
		 * Adding the new Extension as Interra 
		 */
		Folders.accessFolders().addPatternExtension("뮻호뮻호","Extension");
		/**
		 * Again Adding the same Extension
		 */
		Folders.accessFolders().addPatternExtension("뮻호뮻호","Extension");
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The Value of the Toater Message  is    "+s);
		if(s.equals("Error: Extension already exists")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not allows the user to add same  extension twice.........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not allows the user to add same  extension twice.........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_L002 ..... ",
						1);
		
		 ArrayList<String> list= new ArrayList<String>();
		 list.add("뮻호뮻호");
		 Folders.accessFolders().deleteIgnoredFiles(list);
	
	}
}
