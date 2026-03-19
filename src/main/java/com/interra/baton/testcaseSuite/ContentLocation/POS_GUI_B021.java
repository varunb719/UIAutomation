package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.RootUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_B021 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the functinality of 'Test Connection' for FTP content location. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B021");
		attributeMap.put("SVN_REVISION", "65484");
	}

	public POS_GUI_B021(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B021..... ",1);
		RootUtility.accessRootUtility().increaseToasterTime(null);
		String Cl_address = SuiteUtility.accessSuiteUtility().getFTPIPAddress().toString();
		//To register a content location.
		ContentLoc.accessContentLoc().gotoContentLocationPage();

		map = new TreeMap<String, String>();
		map.put("Address *", Cl_address);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");

		ContentLoc.accessContentLoc().select_Content_Location("FTP");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (String key : map.keySet()) {
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit", map.get(key), "Forward");
		}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Test Connection");
		
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("TOASTER :: " + toaster);

		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_B021 ] : The functionality of 'Test Connection' for FTP content location.. ",1,
				"EQ",toaster.contains("Connected Successfully.")? 1 :0 , 1);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B021 ..... ", 1);
	}
}