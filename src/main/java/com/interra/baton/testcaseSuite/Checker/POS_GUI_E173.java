package com.interra.baton.testcaseSuite.Checker;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E173 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Enterprise Edition: Verify that message will be shown in the Baton Health page if checker which is registered with Baton is in backup state.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E173,POS_GUI_E176");
		attributeMap.put("SVN_REVISION", "95984");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_E173(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E173.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		OuterMap.put("Address", Localchecker);
		OuterMap.put("Port", Port);
		checkersMap2.put(1, OuterMap);
		/** Goto Checker Server */
		if (Checkers.accessCheckers().isCheckersServerExists(Localchecker))
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Checker Server is already exist.", 1);
		else
			Checkers.accessCheckers().registerCheckerServers(checkersMap2);
		Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers()
				.makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		Browser.getBrowserInstance().delay(200);
		/*** To check in the baton health page. ***/
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		ArrayList<String> list = new ArrayList<String>();
		list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		int flag = 0;
		for (String str : list) {
			if (str.contains(
					"All (1) registered checker(s) are backup checkers. Tasks in queue won't be processed. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Baton is showing appropriate message if while making Checker secondary ", 1, "EQ",
				flag, 1);

		Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().delay(1);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		/*** POS_GUI_E176 ***/
		Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers()
				.makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		Browser.getBrowserInstance().delay(200);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);
		/*** To check in the baton health page. ***/
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		list = new ArrayList<String>();
		list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		flag = 0;
		for (String str : list) {
			if (!str.contains(
					"All (1) registered checker(s) are backup checkers. Tasks in queue won't be processed. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("POS_GUI_E173 : Alert has been removed while making Checker Primary ", 1, "EQ", flag,
				1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E173.", 1);
		String LocalChecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers()
				.makecheckerPrimary(LocalChecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
	}
}