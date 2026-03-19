package com.interra.baton.testcaseSuite.MonitorSearch;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y102 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user is able to search the scheduled tasks, When it is scheduled with multiple test plan from GUI over multiple FTP location and searching on the basis of multiple FTP content location>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y102");
	}

	public POS_GUI_Y102(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y102 ..... ",
				1);

		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("ftp://btngui@192.168.4.41");
		list.add("ftp://btngui@192.168.5.112");
		map1.put("Content Location", list);
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);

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
		int count = 0;
		for (String tablename : data.keySet()) {
			count += data.get(tablename).size() - 1;
		}
		System.out.println(count);

		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : PDF Select Number of Tasks to be dumped in PDF=25 in the PDF report.. ",
				1, "EQ", count, 8);
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as excel")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y102] : Clicked on Export as PDF. ", 1, "EQ",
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
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
		}
		System.out.println(data1);
		int count1 = 0;
		for (String tablename : data1.keySet()) {
			count1 += data1.get(tablename).size() - 1;
		}
		System.out.println(count1);
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : PDF Select Number of Tasks to be dumped in PDF=25 in the PDF report.. ",
				1, "EQ", count1, 8);
		
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y102 ..... ", 1);
	}
}
