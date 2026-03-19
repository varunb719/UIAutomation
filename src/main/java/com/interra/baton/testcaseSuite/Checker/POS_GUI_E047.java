package com.interra.baton.testcaseSuite.Checker;

import java.util.HashMap;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E047 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user cannot select more than Allocated Cores " + "in the dropdown cores per task>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E047");
		attributeMap.put("SVN_REVISION", "64587");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E047(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E047.", 1);
		/** Setting allowed core limit = 2 and core per task = 1 */
		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(), checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Validation Toaster Message. **/
		String s = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if (s.contains("Invalid value of cores per task. It should not be greater than allocated cores.")) {
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : user cannot select more than Allocated Cores "
					+ "in the dropdown cores per task", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" [ REPORT | Testcase ] : user cannot select more than Allocated Cores "
					+ "in the dropdown cores per task", 1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E047.", 1);
	}

}
