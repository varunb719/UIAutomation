package com.interra.baton.testcaseSuite.MonitorSearch;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONArray;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y177 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<check that if all the options present in “Current Column” are moved to “Available Column” then  in the HTML/XLS/PDF all the fields are displayed>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y177");
	}

	public POS_GUI_Y177(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		String[] Arr = new String[] {  };

		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y177. ", 1);
		Navigator.navigateTo("TASKS");
		JSONArray list1 = new JSONArray(Arr);
		RestApiCaller.accessRestApiCaller().configureCurrentCloumn(list1);
		WebUtility.accessWebUtility().refreshBrowser();
		/** Navigate to Search Menu **/
		Browser.getBrowserInstance().delay(10);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search")
					&& elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		
		/** Click on search Button **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("searchbutton")
					&& elem.getText().trim().contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		

		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y102] : Clicked on Export as PDF. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		Map<String, List<List<String>>> data = new TreeMap<String, List<List<String>>>();
		String pdfFilePath = downloadFolderPath + File.separator + "Search-Tasks-Report.pdf";
		try {
			data = SuiteUtility.accessSuiteUtility().extractTablesToJson(pdfFilePath);
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : After applying XLS is not showing [Scheduling Time].. ",
				1, "EQ", data.get("table_1").get(0).size(), 4);
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as excel")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y104] : Clicked on Export as XLS. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		Map<String, Map<Integer, List<Object>>> data1 = new TreeMap<String, Map<Integer, List<Object>>>();
		String xlsFilePath = downloadFolderPath + File.separator + "Search-Tasks-Report.xls";
		try {

			data1 = SuiteUtility.accessSuiteUtility().readExcelAsMap(xlsFilePath);
		} catch (Exception e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : XLS file is not exists... ", 1, "EQ", 0, 1);
		}
		System.out.println(data1.get("Excel Export-1").get(1).get(0));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : After applying XLS is not showing [Scheduling Time].. ",
				1, "EQ", data1.get("Excel Export-1").get(1).size(), 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y177. ", 1);
		String[] defaultArr = new String[] { "File", "Test plan", "Priority", "Scheduled at", "Status", "Result",
				"Actions Details", "More Options"};
		JSONArray list1 = new JSONArray(defaultArr);
		String msg = RestApiCaller.accessRestApiCaller().configureCurrentCloumn(list1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : After applying XLS is showing with all the headers. ",
				1, "EQ", msg.equals("current Columns configured successfully") ? 1 : 0, 1);
	}
}
