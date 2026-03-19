package com.interra.baton.testcaseSuite.Checker;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import javax.annotation.MatchesPattern.Checker;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E175 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Enterprise Edition: Verify that message will be shown in the Baton Health page if checker which is registered with Baton is in backup state.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E175");
		attributeMap.put("SVN_REVISION", "95984");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_E175(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws IOException{
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E175.", 1);
		Checkers.accessCheckers().deleteAllCheckers();
		Browser.getBrowserInstance().delay(10);
		/***  To check alert in the baton health page.  ***/
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
//		WebElement form = ElementParser.accessParser().processElementAsForm("SUMMARY_TAB").getElementObj();
		ArrayList<String> list = new ArrayList<String>();
		list =Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Checker Server");
//		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
//			list.add(elm.getText());
//		}
		int flag = 0;
		for (String str : list) {
			if (str.contains("No Checker Servers are registered. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Baton Health Dashboard is showing appropriate message if while Deleting all registerd Checkers ", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(10);
		
		Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().delay(1);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
		Checkers.accessCheckers().registerChecker_UsingAPI(SuiteUtility.accessSuiteUtility().localChecker(), "9000");
		/***  To check alert in the baton health page.  ***/
		Navigator.navigateTo("TASKS");
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
//		ElementParser.accessParser().processElementAsForm("SUMMARY_TAB").getElementObj();
//		WebElement form1 = ElementParser.accessParser().processElementAsForm("SUMMARY_TAB").getElementObj();
		list = new ArrayList<String>();
		list =Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Checker Server");
//		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form1)) {
//			list1.add(elm.getText());
//		}
		flag = 0;
		for (String str : list) {
			if (str.contains("Checker Server(s) are up and running")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Baton Health Dashboard is showing appropriate message after registering at least 1 Checker Server ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E175.", 1);
	}
}