package com.interra.baton.testcaseSuite.MonitorSearch;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.json.JSONArray;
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

public class POS_GUI_Y034 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<To verify search result on the basis of “file extension”.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y034");
	}

	public POS_GUI_Y034(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y034 ..... ",
				1);

		TreeMap<String, String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		String s = "mxf";
		map.put("File Name", s);

		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");

		internalList = this.conditionCheck();
		if (internalList.size() == 8 && internalList.contains("10 minutes.mxf")
				&& internalList.contains("NGIS_TEST1_mpeg_AC3_5.mxf") && internalList.contains("Disney.mxf")
				&& internalList.contains("ABC.mxf") && internalList.contains("kla-02-250-a12v_MXF.mxf")
				&& internalList.contains("2232.mxf") && internalList.contains("example.mxf")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Setting ] :  Application Search on the basis of file ext" + " .. ", 1, "EQ", 1, 1);
			return;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] :  Application Search on the basis of file ext" + " .. ", 1, "EQ", 0, 1);
		
		JSONObject searchCrietarea = new JSONObject(map);
		RestApiCaller.accessRestApiCaller().saveSearchTasks("ABC", searchCrietarea);
		
		Object data = RestApiCaller.accessRestApiCaller().getSavedSearchList();
		JSONArray array = new JSONArray((List<?>) data);
		JSONObject first = array.getJSONObject(0);
		String name = first.getString("name");
		
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] :  Search 'Save Filter as', give name “abc ” & click on save button." + " .. ", 1, "EQ", name.equals("ABC")? 1: 0, 1);
		
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as PDF")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Export as PDF. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(20);
		String pdfFilePath = downloadFolderPath + File.separator + "Search-Tasks-Report.pdf";
		File f = new File(pdfFilePath);
		if(f.exists()) {
			HashMap<String, String> pdfData = SuiteUtility.accessSuiteUtility().readPdfToMap(pdfFilePath);
			System.out.println(pdfData);
			int flag = 0;
			if(pdfData.get("text").contains("File Name") && pdfData.get("text").contains("Test Plan") && pdfData.get("text").contains("Task Results")){
				flag = 1;
			}
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF contains [# File Name Test Plan Task Results]. ", 1, "EQ", flag, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : PDF file is not exists... ", 1, "EQ", 0, 1);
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
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y034 ..... ", 1);
		RestApiCaller.accessRestApiCaller().deleteSavedSearch("ABC");
	}
}
