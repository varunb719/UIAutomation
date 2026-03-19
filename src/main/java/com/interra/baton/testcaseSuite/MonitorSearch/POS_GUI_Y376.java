package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y376 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that able to move in upward and downward in current column.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y376");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y376(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y376. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Configure Columns Icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
					&& null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
				TLM.accessTLM().addReport(
						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**
		 * Click on Restore Defaults button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Configure Columns Icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
					&& null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
				TLM.accessTLM().addReport(
						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		outer :for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().equals("p") && ele.getText().trim().equals("Review Status")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
								"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
						/**
						 * Click on the arrow button to move selected column to the current
						 * column list.
						 */
						for (WebElement element : ElementParser.accessParser().getListOfElements("img", popup)) {
							if (element.isDisplayed() && null != element.getAttribute("src")
									&& element.getAttribute("src").contains("next_orange.png")) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
										WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
								Browser.getBrowserInstance().delay(2);
								break outer;
							}
						}
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		boolean result = false;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").equals("grtext")
					&& elem.getText().equals("Review Status")) {
				// popup.findElements(By.cssSelector("li[value='Result']")).size();
				result = true;
			}
			/****************************/
			if (result) {
				for (WebElement ele : ElementParser.accessParser().getListOfFollowingSiblingElements(elem)) {
					if (ele.getAttribute("class").equals("movementmakers")) {
						for (WebElement imgelem : ElementParser.accessParser().getListOfElements("img", ele)) {
							if (null != imgelem.getAttribute("src")
									&& imgelem.getAttribute("src").contains("move-top")) {
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on Top Arrow Against Review Status . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								// Clicking once again top arrow as More Options is introduced in the current column list in 7.6
								TLM.accessTLM().addReport(
										"[REPORT | executeTestcase] : Clicked on Top Arrow Against Review Status . ", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(imgelem), 1);
								Browser.getBrowserInstance().delay(2);
								break outer;
							}
						}
					}
				}
			}
			/****************************/
		}
		/**
		 * Click on Apply Button.
		 */
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Apply")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verify the position of Result on Tasks Page.
		 */
		int ResultFileCol = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			ResultFileCol = objTable.getColIdxOfHeader("Result");
			if (ResultFileCol > 0) {
				System.out.println("Column initially is :" + ResultFileCol);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Verify the position of Review Status on Tasks Page.
		 */
		
		int ReviewFileCol = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			ReviewFileCol = objTable.getColIdxOfHeader("Review Status");
			if (ReviewFileCol > 0) {
				System.out.println("Column initially is :" + ReviewFileCol);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		if(ReviewFileCol != -1 && ResultFileCol != -1 && ResultFileCol > ReviewFileCol) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Move in upward and downward in current column. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Move in upward and downward in current column. ", 1, "EQ", 0, 1);
		}
		/**
		 * Click on Configure Columns Icon.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("configicon")
					&& null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("configcomlumns")) {
				TLM.accessTLM().addReport(
						"[REPORT | executeTestcase] : Clicked on Configure Columns Icon on TASKS Home Page. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Task Table Settings");
		if (popup != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup Found correctly. ", 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : Popup Not Found, hence execution of testcase comes to an end.", 1);
			return;
		}
		/**
		 * Click on Restore Defaults button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Restore Defaults Button on Popup. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y376. ", 1);
	}
}
