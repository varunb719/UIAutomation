package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.HashMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_Y004 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<To verify that enter key is handle or not by search button>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y004");
		attributeMap.put("SVN_REVISION","91523");	
	}
	
	public POS_GUI_Y004(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y004",1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Search Box on TASKS Page.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("searchinput") && elem.getAttribute("data-dojo-attach-point").contains("search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on search box", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Send the file name to searchbox.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("placeholder") && elem.getAttribute("placeholder").contains("search") && elem.getAttribute("data-dojo-attach-point").contains("search")) {
				elem.sendKeys("trailer.gxf");
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the file name on search box. ", 1);
				break;
			}
		}
		int count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && elem.getText().contains("trailer.gxf")) {
				count ++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct File is present after searching. ", 1, "EQ", count, 1);
		/**
		 * Click on Search Box on TASKS Page.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("searchinput") && elem.getAttribute("data-dojo-attach-point").contains("search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on search box", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Send the file name to searchbox.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj())) {
			if(null != elem.getAttribute("placeholder") && elem.getAttribute("placeholder").contains(SuiteUtility.accessSuiteUtility().getValue("search")) && elem.getAttribute("data-dojo-attach-point").contains("search")) {
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys("trailer1.gxf");
				Browser.getBrowserInstance().delay(2);
				elem.sendKeys(Keys.ENTER);
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the file name on search box. ", 1);
				break;
			}
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);
		count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("dgrid-no-data") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("There are no Tasks to display."))) {
				count ++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : There are no Tasks to display label is correctly displayed when file is not found.", 1, "EQ", count, 1);
	}

	

		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y004",1); 
		
     }
}


