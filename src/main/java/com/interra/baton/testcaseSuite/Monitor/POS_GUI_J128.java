package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J128 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that user is able to restore the column order by using 'restore defaults' button.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J128, POS_GUI_J129");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J128(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J128.", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Checker Server");
		ColumnsToRemove.add("Cores");
		ColumnsToRemove.add("Started at");
		ColumnsToRemove.add("Progress");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");

		// To get the header list.
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			list.add(elm.getText());
		}

		MonitorTask.accessMonitorTask().restoreDefaults();

		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		List<String> list1 = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			list1.add(elm.getText());
		}

		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_J128  ] : All the columns added to the current column on restoring defaults ........ ",
				1, "EQ", (list != list1) ? 1 : 0, 1);

		//To remove the columns
		RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Test plan");
		RemoveColumn.put("Remove", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		List<String> list2 = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			list2.add(elm.getText().trim());
		}
		
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_J129  ] : Test plan column successfully moved to the available column........ ",
				1, "EQ", list2.contains("Test Plan") ? 1 : 0, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J128.", 1);
		MonitorTask.accessMonitorTask().restoreDefaults();
	}
}