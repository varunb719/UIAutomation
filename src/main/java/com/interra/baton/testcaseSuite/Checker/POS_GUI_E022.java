package com.interra.baton.testcaseSuite.Checker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E022 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Baton application allows to delete added checker server.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E022");
		attributeMap.put("SVN_REVISION", "63054");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_E022(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E022.", 1);
		String RemoteChecker = SuiteUtility.accessSuiteUtility().RemoteCheckerAddress();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		
		/* Register a remote Checker. */
		HashMap<String, String> innerMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap = new TreeMap<Integer, HashMap<String, String>>();
		innerMap.put("Address", RemoteChecker);
		innerMap.put("Port", Port);
		checkersMap.put(1, innerMap);
		
		Checkers.accessCheckers().registerCheckerServers(checkersMap);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/* Delete a checker. */
		List <String> checkerList = new ArrayList<String>();
		checkerList.add(RemoteChecker);
		Checkers.accessCheckers().deleteChecker(checkerList,"Ok");
		/* Validation */
		if(Checkers.accessCheckers().isCheckersServerExists(RemoteChecker)){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Remote checker get deleted successfully.", 1, "EQ",0, 1);
		} else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Remote checker get deleted successfully.", 1, "EQ",1, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E022 ..... ", 1);
		
	}

}

