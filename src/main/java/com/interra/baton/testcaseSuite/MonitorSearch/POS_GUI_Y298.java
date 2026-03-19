package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y298 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<POS_GUI_Y298 : Verify that long testplan name is properly displayed on Search page for a default test plan>"
						+ "<POS_GUI_Y300 : Verify that long testplan name is properly displayed on Search page for an imported test plan.>"
						+ "<POS_GUI_Y301 : Verify that long testplan name is properly displayed on Search page for a created test plan.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y298, POS_GUI_Y300, POS_GUI_Y301");
		attributeMap.put("SVN_REVISION", "91523");
	}

	public POS_GUI_Y298(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("OK"));
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y298", 1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Navigate to Search Page
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(), 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (null != elem.getAttribute("name") && elem.getAttribute("name").equals("testplan")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Choose Test plan option in Search. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		/** Select the Test Plan name in the popup. **/
		WebElement testplanPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		int flag = 0;
		if (testplanPopup != null) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", testplanPopup)) {
				if (elem.getText().trim().equals("AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeeeeeekdjj")
						&& elem.isDisplayed()) {
					flag = 1;
					break;
				}
			}
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Test Plan with long name is displayed. ", 1, "EQ",
					flag, 1);
		} else {
			TLM.accessTLM().addReport(
					"[MESS | executeTestcase] : Test plan popup does not appear. Test Execution Stops.", 1, "EQ", 1, 0);
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		/** Again navigate back to Tasks Page. **/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(10);
		/** Now import the test plan. **/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew()
				.importTestplan("Imported_POS_GUI_Y300AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeee.xml");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Navigate to Search Page
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(), 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (null != elem.getAttribute("name") && elem.getAttribute("name").equals("testplan")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Choose Test plan option in Search. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		/** Select the Test Plan name in the popup. **/
		testplanPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("50rowsperpage"));
		flag = 0;
		if (testplanPopup != null) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", testplanPopup)) {
				if (elem.getText().trim()
						.equals("Imported_POS_GUI_Y300AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeee")
						&& elem.isDisplayed()) {
					flag = 1;
					break;
				}
			}
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Imported Test Plan with long name is displayed. ",
					1, "EQ", flag, 1);
		} else {
			TLM.accessTLM().addReport(
					"[MESS | executeTestcase] : Test plan popup does not appear. Test Execution Stops.", 1, "EQ", 1, 0);
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		/** Delete the imported test plan. **/
		ArrayList<String> array = new ArrayList<String>();
		array.add("Imported_POS_GUI_Y300AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeee");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/*** Navigate back to Planner **/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/** Create a new test plan from scratch. **/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:",
				"Created_POS_GUI_Y301AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeee");

		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("GXF");
		ElementeryFormats.put("Containers", Arraylist1);
		Testplan.accessTestplan().create_BuiltinTestPlan("AVC-I 100 in MOV -  1080i50", WorkflowstageAndDescription,
				ElementeryFormats, 0);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Navigate to Search Page
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(), 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (null != elem.getAttribute("name") && elem.getAttribute("name").equals("testplan")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Choose Test plan option in Search. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(5);
				break;
			}
		}
		/** Select the Test Plan name in the popup. **/
		testplanPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("50rowsperpage"));
		flag = 0;
		if (testplanPopup != null) {
			for (WebElement elem : ElementParser.accessParser().getListOfElements("div", testplanPopup)) {
				if (elem.getText().trim()
						.equals("Created_POS_GUI_Y301AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeee")
						&& elem.isDisplayed()) {
					flag = 1;
					break;
				}
			}
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Created Test Plan from scratch with long name is displayed. ", 1,
					"EQ", flag, 1);
		} else {
			TLM.accessTLM().addReport(
					"[MESS | executeTestcase] : Test plan popup does not appear. Test Execution Stops.", 1, "EQ", 1, 0);
		}
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		Browser.getBrowserInstance().delay(5);
		/** Delete the imported test plan. **/
		array.clear();
		array.add("Created_POS_GUI_Y301AAAAAAAAAAAAAAAA@#$!wwwwwwwwwwwwwweeeeeeeeeeeeweeeeeeeeeeee");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y298", 1);
	}
}