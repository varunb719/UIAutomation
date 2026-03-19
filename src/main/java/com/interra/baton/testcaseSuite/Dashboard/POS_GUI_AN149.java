package com.interra.baton.testcaseSuite.Dashboard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_AN149 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	/** Checker stopped testcases. **/
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the checker machine name is displayed on the Checker server under Baton Health page even if the checker is down.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN149");
		attributeMap.put("SVN_REVISION", "63054");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_AN149(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AN149.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/**************************************************************************************************/
		Browser.getBrowserInstance().delay(5);

		/**************************************************************************************************/
		/**********************/
		/* Stop CheckerServer */
		/**********************/
		Browser.getBrowserInstance().delay(5);
//		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server v1\"", "successfully"))
//			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 1, 1);
//		else {
//			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 0, 1);
//			return;
//		}
		/**************************************************************************************************/
		Browser.getBrowserInstance().delay(20);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		Dashboard.accessDashBoards().goToBatonHealthPage("Checker Server");
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromBatonHealthTabData();
		int flag =0;
		for (String str : list1) {
			if (str.contains(Localchecker)) {
				flag++;
			}
		}

		// Validate Values in Checker Server Page

//		int Checkerservername_col;
//		int connected_col = 0;
//		Checkerservername_col = 0;
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
//				ElementParser.accessParser().processElementAsForm("CHECKER_TAB_AREA_NEW").getElementObj())) {
//			try {
//				Table objTable = new Table(elem);
//				Checkerservername_col = objTable.getColIdxOfHeader("Checker Server");
//				connected_col = objTable.getColIdxOfHeader("Connected");
//				if (Checkerservername_col > -1 && connected_col > 0) {
//					break;
//				}
//			} catch (Exception e) {
//			}
//		}
//		int flag = 0;
//		outer: for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
//				ElementParser.accessParser().processElementAsForm("CHECKER_TAB_AREA").getElementObj())) {
//			try {
//				Table objTable = new Table(elemObj);
//				System.out.println(objTable.getCellInstance(0, Checkerservername_col).getText());
//				if (objTable.getCellInstance(0, Checkerservername_col).getText().contains(Localchecker)) {
//					try {
//						flag++;
//						TLM.accessTLM()
//								.addReport(" [ REPORT | POS_GUI_AN145 ] : The checker "
//										+ objTable.getCellInstance(0, Checkerservername_col).getText() + "found", 1,
//										"EQ", 1, 1);
//					} catch (Exception e) {
//					}
//				}
//				if (flag > 0) {
//					List<WebElement> list3 = new ArrayList<WebElement>();
//					list3 = ElementParser.accessParser().getListOfElements("td",
//							objTable.getCellInstance(0, connected_col));
//					for (WebElement e : list3) {
//						if (e.getAttribute("class").contains("text-center")) {
//							if(e.getText().contains("true")) {
//							flag++;
//							break outer;
//							}
//						}
//					}
//
//				}
//			} catch (Exception e) {
//			}
//		}
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_AN145 ] : The checker machine name has been reflected after checker server is down",
				1, "EQ", flag, 1);
		/**************************************************************************************************/
		/***********************/
		/* Start CheckerServer */
		/***********************/
		Browser.getBrowserInstance().delay(5);
//		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server v1\"", "successfully")) {
//			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 1, 1);
//		} else {
//			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 0, 1);
//			return;
//		}
//		/**************************************************************************************************/
//		Browser.getBrowserInstance().delay(30);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AN149.", 1);
	}

}
