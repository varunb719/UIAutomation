package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_Y359 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Error will be thrown when user tries to search the Tasks on the basis of Start and End Time only without entering the Start and End Date.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y359");
		attributeMap.put("SVN_REVISION","91570");	
	}
	
	public POS_GUI_Y359(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for POS_GUI_Y359. ",1);
		/**Navigate to Tasks and Further to Search Menu.**/
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(5);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("MENU_FORM").getElementObj())) {
			if(null != elem.getAttribute("href") && elem.getAttribute("href").contains("#Tasks/Search") && elem.getAttribute("name").contains("Search")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Tab on Menu. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(30);
		/**Click on Start Time and End Time.**/
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("label", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(elem.getText().trim().equals("Start Date and Time") && elem.getAttribute("data-dojo-attach-point").trim().contains("searchstartdatetime")) {
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(parent)) {
					if(ele.getTagName().equals("input") && ele.getAttribute("id").contains("TimeTextBox")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start time field. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						ele.sendKeys("11:00:00");
						Browser.getBrowserInstance().delay(5);
						ele.sendKeys(Keys.ENTER);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("label", 
				ElementParser.accessParser().processElementAsForm("SEARCHFORM").getElementObj())) {
			if(elem.getText().trim().equals("End Date and Time") && elem.getAttribute("data-dojo-attach-point").trim().contains("searchenddatetime")) {
				WebElement parent = ElementParser.accessParser().getParentElement(elem);
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(parent)) {
					if(ele.getTagName().equals("input") && ele.getAttribute("id").contains("TimeTextBox")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Start time field. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						ele.sendKeys("12:00:00");
						Browser.getBrowserInstance().delay(5);
						ele.sendKeys(Keys.ENTER);
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**Click on search button**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("searchbutton") && elem.getText().trim().equals(SuiteUtility.accessSuiteUtility().getValue("Search"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Search Button.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		String msg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(msg.trim().equalsIgnoreCase("Please provide Start Date.")) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error message is shown when user tries to enter Start time and end time without entering start date and end date.", 1, "EQ", 1, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Toaster Message received is : "+msg, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error message is shown when user tries to enter Start time and end time without entering start date and end date.", 1, "EQ", 0, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y359. ", 1);
	}
}
