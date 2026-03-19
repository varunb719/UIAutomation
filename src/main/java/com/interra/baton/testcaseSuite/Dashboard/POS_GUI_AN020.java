package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN020 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that message will be shown in the Baton Health page if no checker is registered with Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN020");
		attributeMap.put("Edition", "Enterprise");
		attributeMap.put("SVN_REVISION", "74176");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN020(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN020", 1);

		// To get the health summary.
		Checkers.accessCheckers().deleteAllCheckers();
		Browser.getBrowserInstance().delay(120);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		// To go to the Baton Health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int flag = 0;
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		for (String str : list) {
			if (str.contains(
					"There are no checkers registered with Baton. Files won't be processed. Click here to rectify the problem.")) {
				flag = 1;
				break;
			}
		}

		if (!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		} else {
			System.out.println("Else");
		}

		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : System alerts found in the baton health page when no checkers is registered  ... ",
				1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AN020", 1);
		String localChecker = SuiteUtility.accessSuiteUtility().localChecker();
		try {
			Checkers.accessCheckers().registerChecker_UsingAPI(localChecker, "9000");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}