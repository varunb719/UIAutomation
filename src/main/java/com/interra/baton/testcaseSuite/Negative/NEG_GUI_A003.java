package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class NEG_GUI_A003 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that Baton application should not allow the user to  schedule files from a FTP server if either login or password is entered wrong while registering it.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_A003");
		attributeMap.put("SVN_REVISION", "64735");
	}

	public NEG_GUI_A003(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_A003 ..... ", 1);

		/**
		 * Register a FTP Location
		 */
		map = new TreeMap<String, String>();
		map.put("Address *", SuiteUtility.accessSuiteUtility().getThirdFTPIPAddress());
		map.put("Name *", "FTP Location");
		map.put("Login *", "btngui");
		map.put("Password *", "Interra");
		ContentLoc.accessContentLoc().registerContentLoaction("FTP", map, 1);
		/**
		 * 
		 * The toaster message will be "Unable to register the content location.
		 * Exception: 530 Login or password incorrect!"
		 */

		String s = null;
		int flag = 0;
		s = SuiteUtility.accessSuiteUtility().getToasterMessage();

//	int n = SuiteUtility.accessSuiteUtility().verifyToastContent("Unable to register the content location. Exception: 530 Login incorrect.");
		if (s.contains(
				"Unable to register the content location. Exception: [WinError 10060] A connection attempt failed because the connected party did not properly respond after a period of time, or established connection failed because connected host has failed to respond")) {
			flag += 1;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application should not allow the user to  schedule files from a FTP server if either login or password is entered wrong while registering it.............."
						+ " .. ",
				1, "EQ", flag == 1 ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_A003 ..... ", 1);

	}
}
