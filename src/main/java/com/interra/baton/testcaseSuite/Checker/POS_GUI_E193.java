package com.interra.baton.testcaseSuite.Checker;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E193 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Test case Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify  URL added to Baton health page alerts:\r\n"
				+ "\"A Checker Server is not responding\": Checker Servers tab URL");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E193");
		attributeMap.put("SVN_REVISION", "96056");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_E193(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Test case *
	 ************************/
	public final void executeTestcase() throws IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E193", 1);

		/*** Down the checker server service ***/

		if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {

			if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server v1\"",
					"successfully"))
				objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 1, 1);
			else {
				objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 0, 1);
				return;
			}
		}
		Browser.getBrowserInstance().delay(240);

		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");

		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		int flag = 0;
		for (String str : list) {
			System.out.println(str);
			if (str.contains(
					"None of (1) active checker(s) is connected. Tasks in queue won't be processed. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		}

		TLM.accessTLM().addReport(
				"Baton Health Dashboard is showing appropriate message after stopping checker services", 1, "EQ", flag,
				1);
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
			if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server v1\"",
					"successfully")) {
				objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 1, 1);
			} else {
				objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 0, 1);
				return;
			}
			// For UP services
			Browser.getBrowserInstance().delay(300);
			Browser.getBrowserInstance().getDriverInstance().navigate().refresh();
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E193.", 1);
	}
}