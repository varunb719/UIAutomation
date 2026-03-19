package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_B019 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton display proper error message when user tries to enter Zero in the Port field for FTP content location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_B019");
		attributeMap.put("SVN_REVISION", "65484");
	}

	public POS_GUI_B019(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_B019..... ",
				1);

		/*
		 * Now Registering a FTP Location
		 */
		String add = SuiteUtility.accessSuiteUtility().getSecondFTPIPAddress();
		map = new TreeMap<String, String>();
		map.put("Address *", add);
		map.put("Login *", "btngui");
		map.put("Password *", "btngui");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
		String location = "ftp://btngui@" + map.get("Address *");
		map.put("Address *", location);
		
		// Now Editing the Port value
		Browser.getBrowserInstance().setAPIStepMark(1);

		TreeMap<String, TreeMap<String, String>> outermap = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> innermap = new TreeMap<String, String>();
		this.objBrowser.setAPIStepMark(1);
		innermap.put("Port *", "0");
		innermap.put("Password *", "btngui");
		outermap.put(map.get("Address *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
				
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_B019 ] : Baton display proper error message when user tries to enter Zero in the Port field for FTP content location.",
				1, "EQ", toaster.contains("Unable to update the content location. Exception: InvalidPortError") ? 1 : 0, 1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_B019 ..... ", 1);
		
		ContentLoc.accessContentLoc().isContentLocationExists(map.get("Address *"), 1);
		// Now Delete a content Location
		String[] contentLoc = new String[1];
		contentLoc[0] = map.get("Address *");
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
	}
}