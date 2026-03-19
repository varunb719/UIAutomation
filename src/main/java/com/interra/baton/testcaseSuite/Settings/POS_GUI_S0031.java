package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the changed “Test planner settings” get into effect.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0031");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0031(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0031. ", 1);
		/**
		 * Navigate to TASKS.
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Edit the preferences.
		 */
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Default view of Test Plan", new String[] { "Flat", "RadioButton" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		/**
		 * Refresh Browser once.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("PLANNER");
		/**
		 * Open any test plan.
		 */
		Testplan.accessTestplan().openTestplan("Audio Test Plan");
		/**
		 * Click on Flat view (only available in flat view)
		 */
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FLAT_VIEW"));
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Able to Click on Expand All. (only available in Flat view) ", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EXPAND_ALL")), 1);
		Browser.getBrowserInstance().delay(1);
		int nodes = objBrowser.getDriverInstance().findElements(By.xpath("//div[@role='button']//span[text()='+']"))
				.size();
		TLM.accessTLM().addReport("FLAT VIEW VERIFIED for Test Plan. ", 1, "EQ", nodes, 0);
		/**
		 * Revert the changes performed in preferences
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Edit the preferences.
		 */
		innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Default view of Test Plan", new String[] { "Hierarchical", "RadioButton" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0031.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}