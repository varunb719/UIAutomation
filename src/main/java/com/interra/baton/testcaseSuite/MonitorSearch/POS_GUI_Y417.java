package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y417 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<POS_GUI_Y417 :Verify that Baton is able to search task based on error severity from the top strip shown at All Task page – Serious.>" +
									"<POS_GUI_Y419 :Verify that user can search tasks based on 'Error Severity' at search page. Error Severity=Serious.>" + 
									"<POS_GUI_Y423 :Verify that user can save the searched filter based on the error severity.>");
		attributeMap.put("JIRA_ID", "BTN-30637");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y417, POS_GUI_Y419, POS_GUI_Y423");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y417(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y417. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		Browser.getBrowserInstance().delay(4);
		/**Verify total number of tasks on all tasks page.**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-status") && elem.getText().trim().contains("113 Tasks")) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Total 113 tasks are shown on the all tasks page. ", 1, "EQ", flag, 1);
		/**Click on Serious Tasks number.**/
		String seriousTasks = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("Serious") && elem.getAttribute("class").contains("content link")) {
				seriousTasks = elem.getText().trim();
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Serious Tasks number hyperlink. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**Verify the number of tasks now shown.**/
		String seriousTasksResult = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("PAGINATION_TESTPLAN").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-status")) {
				seriousTasksResult = elem.getText().trim();
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton is able to search task based on error severity from the top strip shown at All Task page – Serious. ", 1, "EQ", seriousTasksResult.contains(seriousTasks)?1:0, 1);
		/**Change back the All tasks page to default Setting.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**POS_GUI_Y419 : Search selecting Serious in the result Dropdown from Search Page.**/
		TreeMap<String , String> map = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Serious");
		map1.put("Task Severity", list); 
		MonitorTask.accessMonitorTask().searchTasks(map,map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		internalList = this.conditionCheck();
		TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Obtained List Size is :  "+internalList.size(), 1);
		if(internalList.size() == 71 && internalList.contains("Err_Omkara.mp3")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks based on 'Error Severity' at search page. Error Severity=Serious", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can search tasks based on 'Error Severity' at search page. Error Severity=Serious", 1, "EQ", 0, 1);
		}
		/**POS_GUI_Y423 : Click on Save Search Button**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchsaveicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Save Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**Input Save Search Name**/
		WebElement savePopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(savePopup != null) {
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", savePopup)) {
				if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("searchname")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Input Textbox.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys("SaveSeriousSearchY417");
					Browser.getBrowserInstance().delay(3);
					elem.sendKeys(Keys.ENTER);
					Browser.getBrowserInstance().delay(3);
					break;
				}
			}
			/**Click on Save Button on Popup.**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div", savePopup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("save") && elem.getText().trim().equals("Save")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					Browser.getBrowserInstance().delay(5);
					WebElement Popup = null;
					Browser.getBrowserInstance().delay(1);
					for (WebElement el : CommonUtility.getListOfElements("BATON_POPUP")) {
						if (el.isDisplayed()) {
							Popup = el;
							break;
						}
					}
					if(Popup != null) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on Popup ONCE AGAIN. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						Browser.getBrowserInstance().delay(5);
					}
					break;
				}
			}
		} else {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Popup to Save Search does not Appear. Test Execution Stops.", 1, "EQ", 1, 0);
			return;
		}
		/**Open Saved Search**/
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("DELETESEARCHQUERY").getElementObj())){
			if(null!=elem.getAttribute("name") && elem.getAttribute("name").equals("SaveSeriousSearchY417")){
				TLM.accessTLM().addReport("[ REPORT | Testcase ] : Clicking on   "+  elem.getAttribute("name") + ".", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(15);
		List<String> internalList1 = new ArrayList<String>();
		internalList1 = this.conditionCheck();
		if(internalList1.equals(internalList)) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can save the searched filter based on the error severity. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : User can save the searched filter based on the error severity. ", 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().deleteSearchQuery("SaveSeriousSearchY417");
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
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y417. ", 1);
	}
}

