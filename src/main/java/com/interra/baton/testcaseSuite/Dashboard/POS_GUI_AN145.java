package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_AN145 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the name of the checker machine is displayed in the Baton Health page."
						+ "Verify that the name of all the checker machines are displayed correctly if there are multiple checkers registered.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN145");
		attributeMap.put("Edition", "NotStandard");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_AN145(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN145", 1);

		String IP3 = SuiteUtility.accessSuiteUtility().localChecker();
		String machinename = SuiteUtility.accessSuiteUtility().getMachineNameFromIP(IP3);
		ArrayList<String> data = new ArrayList<String>();

		ArrayList<String> checkerIP = new ArrayList<>();
		checkerIP.add(IP3);

		Checkers.accessCheckers().registerChecker_UsingAPI(IP3, "9000");
		Browser.getBrowserInstance().delay(20);

		String previous = objBrowser.getDriverInstance().getWindowHandle();
		// To go to the Baton Health page.
		Dashboard.accessDashBoards().goToBatonHealthPage("Checker Server");
		data = Dashboard.accessDashBoards().gettextfromBatonHealth();
		int flag = 0;
		for (String str : data) {
			System.out.println(str.contains(IP3));
			System.out.println(str.contains(machinename));
			if (str.contains(IP3) && str.contains(machinename)) {
				flag = 1;
			}
		}
		if (!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}

		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AN145 ] : All the checkers are reflected in Baton Health Page",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_AN145", 1);

	}

}
