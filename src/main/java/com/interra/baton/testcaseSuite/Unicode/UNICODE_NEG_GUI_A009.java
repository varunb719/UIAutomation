package com.interra.baton.testcaseSuite.Unicode;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_NEG_GUI_A009 {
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
						"<Verify that â€œTask Limitâ€� does not takes invalid values for 'Standard FTP Server' if values are given in Unicode chars.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_A009");
		attributeMap
				.put("SVN_REVISION",
						"71477");
	}

	public UNICODE_NEG_GUI_A009(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_A009 ..... ",
						1);
       
		/**
		 * Register a  FTP Location 
		 */
		map = new TreeMap<String, String>();
		map.put("Address *", "192.168.4.91");
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		map.put("Task Limit", "ë®»í˜¸ë®»í˜¸");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"FTP", map, 1);
	
	WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
	String s=SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
	int flag=0;
	if(s.equals("Invalid field value")){
		flag+=1;
	}
	
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Negative ] : Baton application should not accept UNICODE char in TAKLIMIT.............."
					 + " .. ", 1, "EQ",flag, 1);
	}
	
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_A009 ..... ",
						1);

		

	
	}
}
