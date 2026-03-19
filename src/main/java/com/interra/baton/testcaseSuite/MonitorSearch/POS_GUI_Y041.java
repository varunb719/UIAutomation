package com.interra.baton.testcaseSuite.MonitorSearch;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_Y041 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<If  start date is greater than end date.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y041");
		attributeMap.put("SVN_REVISION","91523");	
	}
	
	public POS_GUI_Y041(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y041",1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Set the start date time and end date time.
		 */
		TreeMap<String, String> map = new TreeMap<String, String>();

		map.put("Start Date and Time", "2007-12-22");
		map.put("End Date and Time", "2007-12-18");

		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("mesage " +message);
		System.out.println("Language change " +SuiteUtility.accessSuiteUtility().getValue("End Date must be greater than start Date"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: Toaster message if start time is greater than end time. : "+message , 1);
		if(message.contains(SuiteUtility.accessSuiteUtility().getValue("End Date must be greater than start Date"))) {
			TLM.accessTLM().addReport("[REPORT | executeTEstcase] : Correct Toaster Message received. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTEstcase] : Correct Toaster Message received. ", 1, "EQ", 0, 1);
		}
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(2);
		/**
		 * Click on Reset Button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getAttribute("data-dojo-attach-point") != null && elem.getAttribute("data-dojo-attach-point").equals("resetbutton")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reset Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
	}

	

		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y041",1); 
		
     }
}


