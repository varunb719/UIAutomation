package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J138 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that user can take all the fields from 'Available column' to 'Current Column");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J138");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J138(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J138.", 1);
		/**
		 * Delete All tasks.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Browser.getBrowserInstance().delay(10);
		/**
		 * Open Configure Columns.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
//		Browser.getBrowserInstance().delay(2);
//		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		/**
//		 * Click on Restore Defaults Button.
//		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
//			if (null != elem.getAttribute("data-dojo-attach-point")
//					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
//					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
		
		// Add existing lib - Garima (8.0)
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
		/**
		 * Check the count present initially on Recent Task Page.
		 */
		int initial =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("column")) {
				initial ++;
			}
		}
		/**
		 * Open Configure Columns and count how many columns are shifted from available to current.
		 */
		int change =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().equals("p")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from available Column to Current columns", 1,
								"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
						/**
						 * Click on the arrow button to move selected column to the current
						 * column list.
						 */
						for (WebElement element : ElementParser.accessParser().getListOfElements("div", popup)) {
//							if (element.isDisplayed() && null != element.getAttribute("src")
//									&& element.getAttribute("src").contains("next_orange.png")) {
							if (element.getAttribute("class").contains("task_right_move")) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
										WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
								change++;
								break;
							}
						}
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
		}
		/**
		 * Click on Apply Button.
		 */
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
		 * Check for number of columns in table of tasks page (Total must be initial and the shifted columns on the configure columns popup.).
		 */
		int count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("column")) {
				count ++;
			}
		}
		int total = initial + change;
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All the columns are present on the Recent Task Page. ", 1, "EQ", (total == count)?1:0, 1);
		/**
		 * Open Configure Columns.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
//			if (null != elem.getAttribute("title") && elem.getAttribute("title").equals("Configure Columns")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ",
//						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
//				break;
//			}
//		}
		
		ElementParser ConfigureColumnButton = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wbc = ConfigureColumnButton.getElementObj();
		for(WebElement e :ElementParser.accessParser().getListOfElements("span", wbc)){
			if(e.getAttribute("title").contains("Configure Columns")){
				TLM.accessTLM().addReport(" Clicked on configure button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
				
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verify that no element is present in the available columns.
		 */
		popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		int present = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsLeftUL")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().equals("p")) {
						present =1;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All the elements are shifted from the available columns to current columns. ", 1, "EQ", present, 0);
		/**
		 * Click on Restore Defaults Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J138.", 1);
		MonitorTask.accessMonitorTask().restoreDefaults();
	}
}