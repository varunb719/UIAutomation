package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_D002 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify Baton message for shared content location when user tries to save credential with no change.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_D002");
		attributeMap.put("SVN_REVISION", "65484");
	}

	public POS_GUI_D002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_D002..... ",1);
		/*
		 * Now Registering a FTP Location
		 */
		String Cl_address = SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", Cl_address);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
		String location = "ftp://btngui@" + map.get("Address *");
		map.put("Address *", location);

		TreeMap<String, TreeMap<String, String>> outermap = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap = new TreeMap<String, String>();
		this.objBrowser.setAPIStepMark(1);
		outermap.put(map.get("Address *"), innermap);
		innermap.put("Password *", "btngui");
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("No changes.");
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_D002 ] : Baton message for shared content location when user tries to save credential with no change.",1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_D002 ..... ", 1);
		ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1);
		// Now Delete a content Location
		String[] contentLoc = new String[1];
		contentLoc[0] = map.get("Address *");
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	}
}