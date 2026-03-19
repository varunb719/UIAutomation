package com.interra.baton.testcaseSuite.Checker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E058 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Baton display the option 12 in core per task.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E058,POS_GUI_E060,POS_GUI_E064,POS_GUI_E091,POS_GUI_E093");
		attributeMap.put("SVN_REVISION", "63915");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E058(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E058.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		
		Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		List<String> list1 = new ArrayList<String>();
		List<String> list2 = new ArrayList<String>();
		String core;
		/** Get details of checker. */
		HashMap<String, String> data1 = null;
		data1 = Checkers.accessCheckers().getCheckerDetails(Localchecker);
		System.out.println("DATA1 is " + data1);
		core = data1.get("Total Cores");
		HashMap<String, HashMap<String, String>> checkerCoreMap = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> checkerCore1 = new HashMap<String, String>();
		checkerCore1.put("Allocated Cores", core);
		checkerCore1.put("Cores per Task", core);
		checkerCoreMap.put(Localchecker, checkerCore1);
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** refresh checker server page */
		Checkers.accessCheckers().gotoCheckerServerPage();
		/** Click on required checker */
		int CheckerCol = 0;
		
		String Xpath = "//a[contains(text(),'"+Localchecker+"')]";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Clicking on Checker server", 1);
		WebUtility.accessWebUtility().clickElement(ele);
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
//				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			try {
//				Table objTable = new Table(elem);
//				CheckerCol = objTable.getColIdxOfHeader("Checker Server Address");
//				if (CheckerCol > 0) {
//					for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
//							ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//						Table TableObj = new Table(elemObj);
//						if (TableObj.getCellInstance(0, CheckerCol).getText().contains(Localchecker + "@9000")) {
//							WebUtility.accessWebUtility().clickElement(TableObj.getCellInstance(0, CheckerCol));
//						}
//					}
//				}
//			} catch (Exception e) {
//			}
//		}
		/** Click on Edit Button */
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement web = elementparser2.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/** Get all available value from allocated cores. */
		ElementParser parser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement objForm = parser.getElementObj();
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("div", objForm)) {
			if (elemObj.getAttribute("class").contains("dijitDownArrowButton")) {
				WebUtility.accessWebUtility().clickElement(elemObj);
				break;
			}
		}

		WebElement form = ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && !(elem.getText().equals(""))) {
				list1.add(elem.getText());
			}
		}
		System.out.println("LIST GOT IS " + list1);
		System.out.println("CORE " + core);
		/** Validation */
		if (("" + list1.size()).equals(core)) {
			this.objBrowser.objTLM.addReport(
					" REPORT | TestCases ] : " + list1 + " Baton displayed equal allocated cores to total cores.", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" REPORT | TestCases ] : " + list1 + " Baton displayed equal allocated cores to total cores.", 1,
					"EQ", 0, 1);
		}

		int count = 0;
		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("tr", objForm)) {
			if (elemObj.getText().contains("Cores per Task"))
				for (WebElement elem : ElementParser.accessParser().getListOfElements("div", elemObj)) {
					if (elemObj.getAttribute("class").contains("dijitDownArrowButton")) {
						WebUtility.accessWebUtility().clickElement(elem);
						break;
					}
				}
		}

		form = ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", form)) {
			if (null != elem.getAttribute("role") && elem.getAttribute("role").equals("option") && !(elem.getText().equals(""))) {
				list2.add(elem.getText());
			}
		}
		System.out.println("LIST2 got is :::::: " + list2);
		
		/** Validation */
		if (("" + list2.size()).equals(core)) {
			this.objBrowser.objTLM.addReport(
					" REPORT | TestCases ] : " + list2 + " Baton displayed equal core per task to total cores.", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" REPORT | TestCases ] : " + list2 + " Baton displayed equal core per task to total cores.", 1,
					"EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E058.", 1);

	}
}