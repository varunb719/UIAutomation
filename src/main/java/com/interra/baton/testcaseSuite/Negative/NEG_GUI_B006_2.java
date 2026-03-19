package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_B006_2 {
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
						"<Verify that Baton shows error message  user enter special character for the task limit >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_B006_2");
		attributeMap
				.put("SVN_REVISION",
						"64784");
	}

	public NEG_GUI_B006_2(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_B006_2 ..... ",
						1);
       
		
		
		
		/**
		 * Register a  Shared Location 
		 */
		map = new TreeMap<String, String>();
		map.put("Location *","\\\\192.168.4.41");
		map.put("Login","nasrd");
	    map.put("Password","CMmzG^t6HUhw");
	    map.put("Task Limit", "@#$%");
	    ContentLoc.accessContentLoc().registerContentLoaction(
				"UNC/CIFS/Samba", map, 1);
		
		/**
		 * 
		 * The toaster message will be "Unable to register the content location. Exception:"
		 */
		WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
		int flag=0;
		if(s.equals("Invalid field value")){
			flag+=1;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton shows error message  user enter special character for the task limit.............."
						 + " .. ", 1, "EQ",flag, 1);
				
		
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_B006_2 ..... ",
						1);

		
	
	}
}
