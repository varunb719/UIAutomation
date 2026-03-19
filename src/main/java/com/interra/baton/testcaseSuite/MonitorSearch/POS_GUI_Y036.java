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


public class POS_GUI_Y036 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Checking validation for user input date(for Unicode,special character and alphabet characters)"
				+ "POS_GUI_Y037 : If date is not enter in defined format,but it is valid date format then what happen."
				+ "POS_GUI_Y038 : If start date is not in valid format."
				+ "POS_GUI_Y039 : If end date is not in valid format.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_Y036, POS_GUI_Y037, POS_GUI_Y038, POS_GUI_Y039");
		attributeMap.put("SVN_REVISION","91523");	
	}
	
	public POS_GUI_Y036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_Y036",1);
		/**
		 * Navigate to All Tasks Page.
		 */
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Set the start date time and end date time.
		 */
		TreeMap<String, String> map = new TreeMap<String, String>();

		map.put("Start Date and Time", "test");

		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: Toaster message for alphabetical charatcer in start date and time is : "+message , 1);
		if(message.contains(SuiteUtility.accessSuiteUtility().getValue("Please enter a valid date"))) {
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
		/**
		 * Enter the Alphabet in End Date and time.
		 */
		map = new TreeMap<String, String>();

		map.put("End Date and Time", "test");
		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase]: Toaster message for alphabetical charatcer in end date and time is : "
						+ message,
				1);
		if (message.contains(SuiteUtility.accessSuiteUtility().getValue("Please enter a valid date"))) {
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
		//Please enter a valid 4 digit year between 1900 and 2100
		/**Same process for Special and Unicode Characters**/
		/**
		 * Set the start date time and end date time.
		 */
		map = new TreeMap<String, String>();

		map.put("Start Date and Time", "#$");

		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: Toaster message for Special charatcer in start date and time is : "+message , 1);
		if(message.contains(SuiteUtility.accessSuiteUtility().getValue("Please enter a valid 4 digit year between 1900 and 2100"))) {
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
		Browser.getBrowserInstance().delay(2);
		/**
		 * Enter the Special in End Date and time.
		 */
		map = new TreeMap<String, String>();

		map.put("End Date and Time", "#$");
		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase]: Toaster message for special charatcer in end date and time is : "
						+ message,
				1);
		if (message.contains("Please enter a valid 4 digit year between 1900 and 2100")) {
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
		/**Same goes for Unicode Character**/
		/**
		 * Set the start date time and end date time.
		 */
		map = new TreeMap<String, String>();

		map.put("Start Date and Time", "€€€");

		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: Toaster message for unicode charatcer in start date and time is : "+message , 1);
		if(message.contains("Please enter a valid 4 digit year between 1900 and 2100")) {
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
		/**
		 * Enter the Unicode in End Date and time.
		 */
		map = new TreeMap<String, String>();

		map.put("End Date and Time", "€€€");
		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase]: Toaster message for unicode charatcer in end date and time is : "
						+ message,
				1);
		if (message.contains("Please enter a valid 4 digit year between 1900 and 2100")) {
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
		/**Execution for POS_GUI_Y037**/
		// First Input : Inputs as start date : 12/12/2007 and end date : 21/12/2007
		// Second Input: Inputs as start date : 12.12.2007 and end date : 21.12.2007
		/**
		 * Set the start date time and end date time.
		 */
		map = new TreeMap<String, String>();

		map.put("Start Date and Time", "12/12/2007");
		map.put("End Date and Time", "21/12/2007");

		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: POS_GUI_Y037 :Toaster message for wrong format in start date and time is : "+message , 1);
		if(message.contains("Please enter a valid 4 digit year between 1900 and 2100")) {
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
		// For Second Input.
		/**
		 * Set the start date time and end date time.
		 */
		map = new TreeMap<String, String>();

		map.put("Start Date and Time", "12.12.2007");
		map.put("End Date and Time", "21.12.2007");

		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: POS_GUI_Y037 Toaster message for seond wrong format in start date and time is : "+message , 1);
		if(message.contains("Please enter a valid 4 digit year between 1900 and 2100")) {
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
		
		/** POS_GUI_Y038 **/
		// Enter start time as 12-19-2007.
		/**
		 * Set the start date time and end date time.
		 */
		map = new TreeMap<String, String>();

		map.put("Start Date and Time", "12-19-2007");

		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: POS_GUI_Y038 Toaster message for seond wrong format in start date and time is : "+message , 1);
		if(message.contains("Please enter a valid month")) {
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
		/**POS_GUI_Y039**/
		/**
		 * Set the start date time and end date time.
		 */
		map = new TreeMap<String, String>();

		map.put("End Date and Time", "12-19-2007");

		map1 = new TreeMap<String, ArrayList<String>>();
		MonitorTask.accessMonitorTask().searchTasks(map, map1, "OFF");
		message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[REPORT | executeTestcase]: POS_GUI_Y039 Toaster message for seond wrong format in start date and time is : "+message , 1);
		if(message.contains("Please enter a valid month")) {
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_Y036",1); 
		
     }
}


