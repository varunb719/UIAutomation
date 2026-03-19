package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_Y053 {
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that  if we save a particular search then Baton display confirmatory message>");
		attributeMap.put("JIRA_ID", "BTN-1421");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y053");
		attributeMap.put("SVN_REVISION","91523");	
	}
	
	public POS_GUI_Y053(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y044",1);
		/**
		 * Navigate to All Tasks Page.
		 */
		String message = null;
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Set the start date time and end date time.
		 */
		TreeMap<String, String> map = new TreeMap<String, String>();

		map.put("Content Location", "ftp://btngui@192.168.4.41");

		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		Browser.getBrowserInstance().delay(10);
		/**
		 * Click on Save Search Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("SEARCH_PREVIEW").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchsaveicon") && null != elem.getAttribute("title") && elem.getAttribute("title").equals("Save Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Search button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup found Correctly. ", 1);
			for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
				if(elem.getAttribute("name")!= null && elem.getAttribute("name").equals("searchname")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Input Element on popup", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					elem.sendKeys("SearchName");
					Browser.getBrowserInstance().delay(3);
				}
			}
			/**Now clicking on save button**/
			for(WebElement elem : ElementParser.accessParser().getListOfElements("div",popup)) {
				if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("save") && elem.getText().trim().equals("Save")) {
					TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button on popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					message = SuiteUtility.accessSuiteUtility().getToasterMessage();
					TLM.accessTLM().addReport("[REPORT | executeTestcase]  : Toaster message received is : "+message, 1);
					popup= null;
					for (WebElement el : CommonUtility.getListOfElements("BATON_POPUP")) {
						if (el.isDisplayed()) {
							popup = el;
							break;
						}
					}
					if(popup != null) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button once again on popup.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
						message = SuiteUtility.accessSuiteUtility().getToasterMessage();
						TLM.accessTLM().addReport("[REPORT | executeTestcase]  : Toaster message received is : "+message, 1);
					}
					break;
				}
			}
		} else { 
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Save Search Popup could not be found. [FATAL ERROR] . STOP Test case execution.", 1, "EQ", 0, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Toaster Message is : "+message, 1);
		if(message.contains("filter saved successfully")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : If we save a particular search then Baton display confirmatory message", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : If we save a particular search then Baton display confirmatory message", 1, "EQ", 0, 1);
		}
		/**
		 * Delete saved search.
		 */
		MonitorTask.accessMonitorTask().deleteSearchQuery("SearchName");
	}

	

		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y044",1); 
		
     }
}


