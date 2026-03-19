package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NEG_GUI_B005 {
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
						"<Verify that Baton shows error message if user enter 0 for the task limit.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_B005");
		attributeMap
				.put("SVN_REVISION",
						"71529");
	}

	public NEG_GUI_B005(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_B005 ..... ",1);
       
		
		
		/**
		 * Register a  Local  location, 
		 */
		map = new TreeMap<String, String>();
		map.put("Location *","C:/ABC");
		map.put("Name *", "Local Location");
		map.put("Task Limit", "0");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"SAN", map, 1);
		/**
		 * 
		 * The Tool Tip Comes UP"
		 */
		
		
		
		WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
		int flag=0;
		if(s.equals("Invalid field value")){
			flag+=1;
		}
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application should not accept 0 in Task Limit field.............."
						 + " .. ", 1, "EQ",flag, 1);
		}
		
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_B005 ..... ",
						1);

		
	
	}
}
