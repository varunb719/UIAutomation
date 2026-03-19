package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y125 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can delete a saved filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y125");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y125(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y125. ",1);
		/**Check for Average Level check in Audio**/
		List<String> internalList = new ArrayList<String>();
		TreeMap<String , String> map= new TreeMap<String, String>();
		String s="10 minutes.mxf";
		map.put("File Name", s);
		TreeMap<String, ArrayList<String>> map1=new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		internalList = this.conditionCheck();
		if(internalList.size() ==2 && internalList.contains("10 minutes.mxf")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct result are found for the search.  ", 1 ,"EQ" , 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct result are found for the search.  ", 1 ,"EQ" , 0, 1);
		}
		/**
		 * Now save the search.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").equals("savesearchicon") && elem.getAttribute("title").equals(SuiteUtility.accessSuiteUtility().getValue("Save Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Search icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup == null ){
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup is not found after clicking on search icon. ", 1);
			return;
		} else {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("searchname")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on text box on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(2);
					elem.sendKeys("abcd");
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			/***Click on Save Button on popup**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("save") && elem.getText().trim().contains(SuiteUtility.accessSuiteUtility().getValue("Save"))) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
					break;
				}
			}
			popup=SuiteUtility.accessSuiteUtility().getBatonPopup();
			if(popup != null) {
				WebUtility.accessWebUtility().selectPopupFormButton(popup, "save");
				Browser.getBrowserInstance().delay(4);
			}
		}
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Look for the saved search
		 */
		String savedSearch = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("savedSearchTable")) {
				savedSearch = elem.getText().trim();
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Search saved earlier is present in the table before deletion. ", 1, "EQ", savedSearch.contains("abcd")?1:0, 1);
		/**
		 * Now Delete the saved search
		 */
		MonitorTask.accessMonitorTask().deleteSearchQuery("abcd");
		/**
		 * Now again verify if the saved search query is deleted.
		 */
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Look for the saved search
		 */
		savedSearch = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("savedSearchTable")) {
				savedSearch = elem.getText().trim();
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Search saved earlier is deleted successfully. ", 1, "EQ", savedSearch.contains("abcd")?0:1, 1);
	}
		
	/**
	 * This method is used to verify the result
	 */
	private List<String> conditionCheck(){
		Browser.getBrowserInstance().delay(5);
		  int fileName = -1;
		  for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())){
			  Table objTable = new Table(elem);
				fileName = objTable.getColIdxOfHeader("File");
				if (fileName > 0 )
					break;
		  }
		  List<String> list1= new ArrayList<String>();
	      	  List<WebElement> l= new ArrayList<WebElement>();
	      	  l=ElementParser.accessParser().getListOfElements("table",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj());
		  for (WebElement elem : l){
        Table objTable = new Table(elem);  
	        	for(WebElement ele : objTable.getElementObjListOfCell(0, fileName) ){
                  list1.add(ele.getText());
		  }
		  }
		list1=SuiteUtility.accessSuiteUtility().removeDuplicates(list1);
		return list1;
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y125. ",1);
		
     }
}


