package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver.SystemProperty;

import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_A001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that content location page displayed correctly.Not Applicable for MediaGrid>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "POS_GUI_A001");
		attributeMap
				.put("SVN_REVISION",
						"63128");
	}

	public POS_GUI_A001(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_A001 ..... ",
						1);

		// Go to Content Location Page
		ContentLoc.accessContentLoc().gotoContentLocationPage();
		/*
		 * Validation Condition......................... 1. A Table formed by
		 * opening a content location having only heading
		 * Checkbox,#,Name,Type,Path,Enabled,connected 2.Validating
		 * Register,Enabled , Delete Button is Available
		 */
		
		Browser.getBrowserInstance().delay(10);
		int flag = 0;		
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
				
		for (WebElement tableElem : ElementParser.accessParser()
				.getListOfElements("table", wb)) {
			
			Table objTable = new Table(tableElem);
			if (objTable.getCellInstance(0, 1).getText().equals("#")) {
				flag += 1;
			}
			if (objTable.getCellInstance(0, 2).getText().equals("Name")) {
				flag += 1;
			}
			if (objTable.getCellInstance(0, 3).getText().equals("Type")) {
				flag += 1;
			}
			if (objTable.getCellInstance(0, 4).getText().equals("Path")) {
				flag += 1;
			}
			if (objTable.getCellInstance(0, 6).getText().equals("Enabled")) {
				flag += 1;
			}
			if (objTable.getCellInstance(0, 7).getText().equals("Connected")) {
				flag += 1;
			}

		}

		for (WebElement element : ElementParser.accessParser()
				.getListOfElements("span", wb)) {
			if (element.getText().equals("Enable")) {
				flag += 1;
			}
		}
			for (WebElement element1 : ElementParser.accessParser()
					.getListOfElements("button", wb)) {
				if (element1.getText().equals("Delete")
						|| element1.getText().equals("Register")) {
					flag += 1;
				}

		}
		
		if (flag == 9) {
			this.objBrowser.objTLM.addReport(
					" [ Content Location  ] :Content Location Page is loaded Successfully........ "
							+ flag, 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ Content Location  ] :Content Location Page is loaded Successfully........ "
							+ flag, 1, "EQ", 0, 1);

		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A001 ..... ",
						1);

	}

}
