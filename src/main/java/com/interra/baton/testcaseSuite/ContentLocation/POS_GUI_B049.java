package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_B049 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that �Task Limit� takes valid  values for 'Standard FTP Server'.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B049");
		attributeMap.put("SVN_REVISION", "65484");
	}

	public POS_GUI_B049(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B049..... ",1);
		// To register a content location.
        String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		ContentLoc.accessContentLoc().gotoContentLocationPage();

		String str[] = new String[] { "", "4", "10", "15", "100" };
		for (String st : str) {
			map = new TreeMap<String, String>();
			map.put("Address *", Cl_address);
			map.put("Login *", "btngui");
			map.put("Password *", "btngui");
			map.put("Task Limit", st);

			ContentLoc.accessContentLoc().select_Content_Location("FTP");
			WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

			for (String key : map.keySet()) {
				WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, key, "Edit", map.get(key),"Forward");
			}

			WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "Register");

			
//			String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
			int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Success");
//			System.out.println("TOASTER :: " + toaster);

			ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1);
			// Now Delete a content Location
			String location = "ftp://btngui@" + map.get("Address *");
			map.put("Address *", location);
			String[] contentLoc = new String[1];
			contentLoc[0] = map.get("Address *");
			ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_B049 ] :  �Task Limit� takes valid  values for 'Standard FTP Server' for ."+st+ "...", 1,"EQ", flag, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B049 ..... ", 1);

	}
}