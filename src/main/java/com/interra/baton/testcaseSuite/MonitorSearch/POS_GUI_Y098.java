package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y098 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that user is able to search the scheduled tasks from GUI on the basis of multiple NW content location...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y098");
		attributeMap.put("SVN_REVISION", "64095");
	}

	public POS_GUI_Y098(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y098 ..... ",
						1);
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("\\\\192.168.4.85");
		list.add("\\\\192.168.4.41\\batonguiautomation_shared\\batondump");
		map1.put("Content Location", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		// TODO:to reduce Time
		Browser.getBrowserInstance().delay(120);
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(start)s", "1");	
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(end)s", "13");
		SuiteUtility.accessSuiteUtility().dyn_values.put("%(total)s", "13");
		for (WebElement element : ElementParser.accessParser()
				.getListOfElements(
						"div",
						ElementParser.accessParser()
								.processElementAsForm("SEARCHTABLE")
								.getElementObj())) {
			if (null != element.getAttribute("class")
					&& element.getAttribute("class").equals("dgrid-status")) {
						System.out.println(element.getText());
				if (element.getText().contains(SuiteUtility.accessSuiteUtility().getValue("%(start)s - %(end)s of %(total)s Tasks"))) {
					flag = 1;
					break;
				}
			}
		}
		internalList = this.conditionCheck();

		if (internalList.size() == 12
				
				&& internalList
						.contains("Short Documentary On The Niqab In France [English Subtitles] [Francais].mp4")
				&& internalList.contains("asdf.mp3")
				&& internalList.contains("exact_10_kB.mp3")
				&& internalList.contains("small.mp3")

				&& internalList.contains("file_10kB_less_1Byte.mp3")
				&& internalList.contains("abc.mp3")
				&& internalList.contains("¥«¹«§«¹«©2.mp3")
				&& internalList.contains("ABC.mxf")

				&& internalList.contains("Theme.mp3")
				&& internalList.contains("aBcSDf.ts") && flag == 1

		) {
			this.objBrowser.objTLM
					.addReport(
							" [ REPORT | Setting ] :  user is able to search the scheduled tasks from GUI on the basis of multiple NW content location........"
									+ " .. ", 1, "EQ", 1, 1);
			return;
		}
		this.objBrowser.objTLM
				.addReport(
						" [ REPORT | Setting ] :  user is able to search the scheduled tasks from GUI on the basis of multiple NW content location....."
								+ " .. ", 1, "EQ", 0, 1);
	}

	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck() {
		Browser.getBrowserInstance().delay(5);
		int fileName = -1;
		for (WebElement elem : ElementParser.accessParser().getListOfElements(
				"table",
				ElementParser.accessParser()
						.processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			fileName = objTable.getColIdxOfHeader("File");
			if (fileName > 0)
				break;
		}
		List<String> list1 = new ArrayList<String>();
		List<WebElement> l = new ArrayList<WebElement>();
		l = ElementParser.accessParser().getListOfElements(
				"table",
				ElementParser.accessParser()
						.processElementAsForm("SEARCHTABLE").getElementObj());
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
		this.objBrowser.objTLM
				.addReport(
						" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y098 ..... ",
						1);
	}
}
