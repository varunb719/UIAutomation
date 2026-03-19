package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J131 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Ent Only: Verify that the column order is �user� specific i.e. if user changes any setting in the admin user that does not get reflected in the User user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J131");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J131(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J131.", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("File");
		ColumnsToRemove.add("Test plan");
		RemoveColumn.put("Remove", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");

		// To get the header list.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			list.add(elm.getText());
		}

		// To logout and login with user.
		Home.accessHome().batonLogout(1);

		Home.accessHome().batonLogin("user", "user", 1);

		Browser.getBrowserInstance().delay(7);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		List<String> list1 = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			list1.add(elm.getText());
		}

		System.out.println("LIST 11" + list1);
		
		int flag = 0;
		if(list1.contains("File")){
			flag++;
		}
		if(list1.contains("Test Plan")){//Test plan earlier  7.4
			flag++;
		}
		
		System.out.println("FLAG GOT IS :::: " + flag );
		
		this.objBrowser.objTLM.addReport( " [ REPORT | POS_GUI_J131 ] : Columns successfully found to be user specific ........ ",
				1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J131.", 1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		MonitorTask.accessMonitorTask().restoreDefaults();
	}
}