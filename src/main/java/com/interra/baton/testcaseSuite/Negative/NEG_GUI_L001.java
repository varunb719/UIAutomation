package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
//TODO:For Mac
public class NEG_GUI_L001 {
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
						"<Verify that the application does not allows the user to add new extension containing white spaces or special character.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_L001");
		attributeMap
				.put("SVN_REVISION",
						"65010");
	}

	public NEG_GUI_L001(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_L001 ..... ",
						1);
       
		/**
		 * Adding the new Extension as Special Charcters
		 */
		Folders.accessFolders().addPatternExtension("@  #$%","Extension");
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("The Value of the Toater Message  is    "+s);
		if(s.trim().equals("Invalid extension: @ #$%")){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] : 'Application does not allows the user to add new extension containing white spaces or special character.........."
							 + " .. ", 1, "EQ", 1, 1);
		 return;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : 'Application does not allows the user to add new extension containing white spaces or special character.........."
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_L001 ..... ",
						1);
		
		 
		
	
	}
}
