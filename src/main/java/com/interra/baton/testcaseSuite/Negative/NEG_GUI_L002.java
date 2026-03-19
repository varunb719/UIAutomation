package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_L002 {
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
						"<Verify that the application does not allows the user to add same  extension twice>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_L002");
		attributeMap
				.put("SVN_REVISION",
						"65010");
	}

	public NEG_GUI_L002(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_L002 ..... ",
						1);
       
		/**
		 * Adding the new Extension as Interra 
		 */
		Folders.accessFolders().addPatternExtension("Interra","Extension");
		/**
		 * Again Adding the same Extension
		 */
		Folders.accessFolders().addPatternExtension("Interra","Extension");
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
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_L002 ..... ",
						1);
		
		 ArrayList<String> list= new ArrayList<String>();
		 list.add("Interra");
		 Folders.accessFolders().deleteIgnoredFiles(list);
	
	}
}
