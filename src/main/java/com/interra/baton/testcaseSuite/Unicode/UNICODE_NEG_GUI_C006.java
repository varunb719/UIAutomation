package com.interra.baton.testcaseSuite.Unicode;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

//TODO:For Mac
public class UNICODE_NEG_GUI_C006 {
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
		attributeMap.put("SCENARIO",
				"<Verify that Baton application fails to register a folder when user try to register a folder with invalid path on shared driv>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "UNICODE_NEG_GUI_C006");
		attributeMap.put("SVN_REVISION", "71477");
	}

	public UNICODE_NEG_GUI_C006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for UNICODE_NEG_GUI_C006 ..... ", 1);

		/**
		 * Register a Shared Location
		 */
		map = new TreeMap<String, String>();
		map.put("Location *", SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "뮻호뮻호abcd");
		map.put("Login", "media");
		map.put("Password", "CMmzG^t6HUhw");
		ContentLoc.accessContentLoc().registerContentLoaction("UNC/CIFS/Samba", map, 1);

		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();

		// Here we are validating the toaster message for the location which is
		// registered but the folder path does not exist
		if (s.contains("Unable to register the content location. Exception: Invalid Location " + map.get("Location *")
				+ " Error : 55")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : Baton application fails to register a folder when user try to register a folder with invalid path on shared drive..............."
							+ " .. ",
					1, "EQ", 1, 1);
			return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton application fails to register a folder when user try to register a folder with invalid path on shared drive................"
						+ " .. ",
				1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_NEG_GUI_C006 ..... ", 1);

	}
}
