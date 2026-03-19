package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH051 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify if user change system name, correct system name is displayed on page title.");
		attributeMap.put("JIRA_ID", "BTN-32925");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH051");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH051(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH051", 1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Click on Edit Button **/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(3);
		/**Click and set the value in the textbox**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equalsIgnoreCase("systemName") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("Clear the Text if any. ", 1);
				elem.clear();
				Browser.getBrowserInstance().delay(3);
				elem.sendKeys("test");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the Text to the Textbox. ", 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Save Button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);;
		/**Check for updated title**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		String title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Updated title is visible on the Title bar of the page. ", 1, "EQ", (title.contains("test"))?1:0, 1);
		/**Again click on Edit button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(3);;
		/***Set another value as per test case, in the textbox and save**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equalsIgnoreCase("systemName") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("Clear the Text if any. ", 1);
				elem.clear();
				Browser.getBrowserInstance().delay(3);
				elem.sendKeys("xyz");
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Sent the Text to the Textbox. ", 1);
				Browser.getBrowserInstance().delay(4);
				break;
			}
		}
		/**Click on Save Button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);;
		/**Check for updated title**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Updated title is visible on the Title bar of the page. ", 1, "EQ", (title.contains("xyz"))?1:0, 1);
		
		/**Again click on Edit button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(3);;
		/***Set the blank value in the textbox and save**/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").trim().equalsIgnoreCase("systemName") && elem.isDisplayed()) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Textbox. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				TLM.accessTLM().addReport("Clear the Text if any. ", 1);
				elem.clear();
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
//		/**Click on Save Button***/
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save button.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(3);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(3);;
		/**Check for updated title**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(4);
		title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Updated title is visible on the Title bar of the page. ", 1, "EQ", (title.contains("xyz"))?0:1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH051", 1);
	}
}
