package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_A005 {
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
						"<Verify that Baton application should not allow the user to  add FTP server if IP address is invalid format.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_A005");
		attributeMap
				.put("SVN_REVISION",
						"64784");
	}

	public NEG_GUI_A005(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_A005 ..... ",
						1);
       
		/**
		 * Register a  FTP Location 
		 */
		map = new TreeMap<String, String>();
		map.put("Address *", "1911111112.168.4.41");
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction(
				"FTP", map, 1);
	

//	String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
//	System.out.println("The Value under the all the Attribute  "+s);
//	int n=0;
//	if(s.equals("Unable to register the content location. Exception: InvalidAddressError")){
//		n+=1;
//	}
//	System.out.println("The Flag value is under the  "+n);
	int n = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location. Exception: InvalidIPAddressError");
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Negative ] : Baton application should not allow the user to  add FTP server if IP address is invalid format..............."
					 + " .. ", 1, "EQ",n, 1);
	}
	
	
	
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_A005 ..... ",
						1);

		

	
	}
}
