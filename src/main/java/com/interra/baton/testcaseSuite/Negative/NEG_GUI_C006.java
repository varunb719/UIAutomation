package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
//TODO:For Mac
public class NEG_GUI_C006 {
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
						"<Verify that Baton application fails to register a folder when user try to register a folder with invalid path on shared drive>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_C006");
		attributeMap.put("SVN_REVISION",
						"64784");
	}

	public NEG_GUI_C006(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_C006 ..... ",
						1);
       
		/**
		 * Register a  Shared Location 
		 */
		
		String path = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			path = "\\\\192.168.4.66\\Interra";
		}
		else{
			path = "/Volumes/Interra";
		}
		map = new TreeMap<String, String>();
		map.put("Location *",path);
//		map.put("Login","media");
//	    map.put("Password","CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"UNC/CIFS/Samba", map, 1);
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println(s);
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location. Exception: The network path was not found.");
//		int flag = 0;
//		if(s.contains("Unable to register the content location. Exception: Location is not acceptable to any network resource provider, either because the location is invalid, or because the named location cannot be located.")) {
//			flag = 1;
//		}		
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to register a folder when user try to register a folder with invalid path on shared drive................"
						 + " .. ", 1, "EQ",flag, 1);
	}
	
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_C006 ..... ",
						1);
	
	}
}
