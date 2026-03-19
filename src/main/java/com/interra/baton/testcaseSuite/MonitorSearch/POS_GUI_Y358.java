package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y358 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"< POS_GUI_Y358 : Verify that user should be able to search the tasks on the basis of Start Time and End Time entered."
				+ "POS_GUI_Y360 : Verify that No Task will be displayed in Search screen when user enter the Start Date and Time AND End Date, time at or within which no Tasks has been scheduled.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y358, POS_GUI_Y360");
		attributeMap.put("SVN_REVISION", "91570");
	}

	public POS_GUI_Y358(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y358. ", 1);
		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();

		map.put("Start Date and Time", "2016-07-11");
		map.put("End Date and Time", "2016-07-11");

		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		/** Click on Modify Search. **/
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("editsearchicon")
					&& null != elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Modify"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/** Click on Start Time and End Time. **/
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("label",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Start Date and Time"))
					&& elem.getAttribute("data-dojo-attach-point").trim().contains("searchstartdatetime")) {
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(parent)) {
					if (ele.getTagName().equals("input") && ele.getAttribute("id").contains("TimeTextBox")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start time field. ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						ele.sendKeys("11:00:00");
						Browser.getBrowserInstance().delay(5);
						ele.sendKeys(Keys.ENTER);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("label",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("End Date and Time"))
					&& elem.getAttribute("data-dojo-attach-point").trim().contains("searchenddatetime")) {
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(parent)) {
					if (ele.getTagName().equals("input") && ele.getAttribute("id").contains("TimeTextBox")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start time field. ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						ele.sendKeys("12:00:00");
						Browser.getBrowserInstance().delay(5);
						ele.sendKeys(Keys.ENTER);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		/** Click on search button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("searchbutton")
					&& elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		/** Now verify the result. **/
		internalList = this.conditionCheck();
		if (internalList.size() == 2 && internalList.contains("DEAD PIXELS.mov")) {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : User is able to search the tasks on the basis of Start Time and End Time entered.",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					"[REPORT | executeTestcase] : User is able to search the tasks on the basis of Start Time and End Time entered.",
					1, "EQ", 0, 1);
		}
		/**
		* POS_GUI_Y360
		*/
		/** Click on Modify Search once again **/
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("editsearchicon")
					&& null != elem.getAttribute("title") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Modify"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Modify Search button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/** Click on Start Time and End Time. **/
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("label",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Start Date and Time"))
					&& elem.getAttribute("data-dojo-attach-point").trim().contains("searchstartdatetime")) {
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(parent)) {
					if (ele.getTagName().equals("input") && ele.getAttribute("id").contains("TimeTextBox")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start time field. ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						ele.clear();
						Browser.getBrowserInstance().delay(2);
						ele.sendKeys("12:00:00");
						Browser.getBrowserInstance().delay(5);
						ele.sendKeys(Keys.ENTER);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("label",
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("End Date and Time"))
					&& elem.getAttribute("data-dojo-attach-point").trim().contains("searchenddatetime")) {
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(parent)) {
					if (ele.getTagName().equals("input") && ele.getAttribute("id").contains("TimeTextBox")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start time field. ", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						ele.clear();
						Browser.getBrowserInstance().delay(2);
						ele.sendKeys("13:00:00");
						Browser.getBrowserInstance().delay(5);
						ele.sendKeys(Keys.ENTER);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		/** Click on search button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("searchbutton")
					&& elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**Verify the Text : There  are no tasks to display.**/
		Browser.getBrowserInstance().delay(30);
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(elem.isDisplayed() && elem.getText().trim().equalsIgnoreCase(SuiteUtility.accessSuiteUtility().getValue("There are no Tasks to display."))) {
				flag =1;
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : 'There are no Tasks to display' is displayed in the Search screen", 1, "EQ", flag, 1);
	}

	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0)
				break;
		}

		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());

		for (WebElement elem : l) {
			Table objTable = new Table(elem);

			for (WebElement ele : objTable.getElementObjListOfCell(0, fileName)) {
				list1.add(ele.getText());
			}
		}

		list1 = SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y358. ", 1);
	}
}
