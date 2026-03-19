package com.interra.baton.testcaseSuite.MonitorSearch;

import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONArray;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y176 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<check that if all the options present in “Available Column” are moved to “Current Column” then  in the HTML/XLS/PDF all the fields are displayed>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y176");
	}
	
	public POS_GUI_Y176(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		
		String [] Arr = new String[]{"File","Test plan","Priority","Status","Result","Actions Details","More Options","Error Summary","Checker Server",
				"File Path","Scheduled at","User","Time to complete","Review Status","Task Source","Progress","Rating","Duration","Started at","Task Id","Auto QC Result", "Severity", "Cores"};
		
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y176. ",1);
		Navigator.navigateTo("TASKS");
		/**Navigate to Search Menu**/
		Browser.getBrowserInstance().delay(10);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Click on search Button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("searchbutton") && elem.getText().trim().contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		JSONArray list1 = new JSONArray(Arr);
		RestApiCaller.accessRestApiCaller().configureCurrentCloumn(list1);
		/**Click on configure Columns**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if(elem.getAttribute("title").contains("Configure Columns")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Configure Columns. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(10);
		/**Click on Preview Button**/
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("previewTable")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Preview Table")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Preview Table Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement previwElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='preview']"));
		if(previwElem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on apply Button. ", 1, "EQ",
					WebUtilityNew.accessWebUtilityNew().clickElement(previwElem.findElement(By.xpath("//span[text()='Apply']"))), 1);
		}
		Browser.getBrowserInstance().delay(2);
		
		String downloadFolderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(downloadFolderPath);
		
		/** Click on configure Columns **/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TASK_PAGE_ACTION").getElementObj())) {
			if (null != elem.getAttribute("title") && elem.getAttribute("title").contains("Export as excel")) {
				TLM.accessTLM().addReport("[REPORT | POS_GUI_Y104] : Clicked on Export as PDF. ", 1, "EQ",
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
		int count = 0;
		for(String headerName : Arr) {
			if(data1.get("Excel Export-1").get(1).contains(headerName)) {
				count += 1;
			}
		}
		System.out.println(count);
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : After applying XLS is showing with all the headers. ",
				1, "EQ", count, 13);

	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y176. ",1);
		String[] defaultArr = new String[]{"File","Test plan","Priority","Scheduled at","Status","Result","Actions Details","More Options"};
		JSONArray list1 = new JSONArray(defaultArr);
		String msg = RestApiCaller.accessRestApiCaller().configureCurrentCloumn(list1);
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : After applying XLS is showing with all the headers. ",
				1, "EQ", msg.equals("current Columns configured successfully")? 1: 0 , 1);
     }
}


