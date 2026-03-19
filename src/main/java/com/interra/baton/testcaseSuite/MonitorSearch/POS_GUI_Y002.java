package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_Y002 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Search without giving any criteria>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y002");
		attributeMap.put("SVN_REVISION","91523");	
	}
	
	public POS_GUI_Y002(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y002",1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Save the Text below which shows number of tasks.
		 */
		String taskPageCount = null;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("dgrid-status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text of count of tasks is :"+elem.getText().trim(), 1);
				taskPageCount = elem.getText().trim();
				break;
			}
		}
		/**
		 * Navigate to Search Page
		 */
		String searchPageCount = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if (elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim(), 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Search Button.
		 */
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked Search Button on Bottom panel.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Save the Text below which shows number of tasks on search Page.
		 */
		Browser.getBrowserInstance().delay(4);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(elem.getAttribute("class") != null && elem.getAttribute("class").contains("dgrid-status")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Text of count of tasks on search Page is :"+elem.getText().trim(), 1);
				searchPageCount = elem.getText().trim();
				break;
			}
		}
		int flag =0;
		if(taskPageCount.equals(searchPageCount)) { 
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Application should show all the tasks available in recent tasks page.", 1, "EQ", flag, 1);
	}

	

		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y002",1); 
		
     }
}


