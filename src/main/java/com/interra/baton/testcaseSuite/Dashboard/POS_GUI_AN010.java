package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN010 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that message will be shown in the Baton Health page if no checker is registered with Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN010");
		attributeMap.put("Edition", "Enterprise");
		attributeMap.put("SVN_REVISION", "74176");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN010(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN010", 1);

		// To delete the checkers.
		List<String> list = new ArrayList<String>();
		list.add(SuiteUtility.accessSuiteUtility().localChecker());

		Checkers.accessCheckers().deleteChecker(list, "OK");

		Browser.getBrowserInstance().delay(60);
		String previous = objBrowser.getDriverInstance().getWindowHandle();

		// To get the health summary.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		int flag = 0;
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
		for (String str : list1) {
			if (str.contains("There are no checkers registered with Baton")) {
				flag = 1;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : System alerts found in the baton health page when no checkers is registered  ... ",
				1, "EQ", flag, 1);
		if (!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		String previous1 = objBrowser.getDriverInstance().getWindowHandle();

		Browser.getBrowserInstance().delay(8);
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		flag = 0;
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> listofChecker = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Checker Server");
		for (String checkerdata : listofChecker) {
			if (checkerdata.contains("No Checker Servers are registered. Click here to rectify the problem.")) {
				flag = 1;
				break;
			}
		}

		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : checker server alerts found in the baton health page when no checkers is registered  ... ",
				1, "EQ", flag, 1);

		if (!previous1.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous1);
		}
		ArrayList<String> data = new ArrayList<String>();
		flag = 0;
		Dashboard.accessDashBoards().goToBatonHealthPage("Checker Server");
		data = Dashboard.accessDashBoards().gettextfromBatonHealth();
		if (data.size() == 0) {
			flag = 1;
		}
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Blank page is displayed in Baton Helat page as no Checker Server is registered  ... ",
				1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AN010", 1);
		TreeMap<Integer, HashMap<String, String>> checkersMap2 = new TreeMap<Integer, HashMap<String, String>>();
		HashMap<String, String> OuterMap = new HashMap<String, String>();
		OuterMap.put("Address", SuiteUtility.accessSuiteUtility().localChecker());
		OuterMap.put("Port", SuiteUtility.accessSuiteUtility().getCheckerport());
		checkersMap2.put(1, OuterMap);
		Checkers.accessCheckers().registerCheckerServers(checkersMap2);

	}
}