package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0490 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that Now user add Public IP in E-mail templates.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0490");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0490(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0490 ] : Execution initiated for POS_GUI_S0490 . ",1);
		/**
		 * Navigate to Planner and further to email alert template.
		 */
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		/**
		 * Open Detailed Alert Email
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").contains("Detailed Alert E-mail") && elem.getText().trim().equals("Detailed Alert E-mail")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Detailed Alert Email. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Click on Edit Button.
		 */
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText() != null && elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORt | executeTestcase] : Clicked on Edit Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1,"EQ", out, 1);
		Browser.getBrowserInstance().delay(2);
		/**
		 * Send the IP address text to the input field.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equals("natMap")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on input textbox.", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(1);
				elem.sendKeys("192.168.4.156");
				elem.sendKeys(Keys.ENTER);
				
			}
		}
		/**
		 * Click on Save Button.
		 */
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText() != null && elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORt | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		int save = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Save Button.", 1,
				"EQ", save, 1);
		
		String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		System.out.println("Message is : "+ message);
		int flag =0;
		if(message.contains("updated successfully")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Changes took place successfully. ", 1, "EQ", flag, 1);
		/**
		 * Navigate to Planner and further to email alert template.
		 */
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		/**
		 * Open Detailed Alert Email
		 */
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if(elem.getText().trim().equals("Detailed Alert E-mail")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Detailed Alert E-mail. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Check the IP address text to the input field.
		 */
		flag =0 ;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equals("natMap")) {
				Browser.getBrowserInstance().delay(1);
				if(elem.getAttribute("value").trim().equals("192.168.4.156")) {
					flag =1;
				}
			}
		}
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : IP Address is still present. ", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(2);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Alert E-mail");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		Browser.getBrowserInstance().delay(4);
		Alerts.accessAlerts().restoreEmailAlertTemplates(array);
	}


	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0490 ..... ",1);
     }
}


