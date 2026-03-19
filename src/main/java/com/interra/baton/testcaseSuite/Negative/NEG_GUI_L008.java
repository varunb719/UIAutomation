package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_L008 {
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
						"<Verify that pattern/expression edit field can not be Blank.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_L008");
		attributeMap
				.put("SVN_REVISION",
						"65010");
	}

	public NEG_GUI_L008(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_L008 ..... ",
						1);
       
		/**
		 * Adding the new Pattern as IndianVillage 
		 */
		Folders.accessFolders().addPatternExtension("","Pattern");
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		 
		 System.out.println("The Value of the Toaster Message is   "+s);
		 
		 if(s.equals("Pattern field can not be blank.")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not allow to pattern/expression edit field can  be Blank..........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not allow to pattern/expression edit field can  be Blank........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_L008 ..... ",
						1);
		
		 
	
	}
	
	
}
