package com.interra.baton.testcaseSuite.DRM;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that all the buttons are not displayed in SetUP --> DRM → DRM Servers when we login in Baton except Admin rights");
		attributeMap.put("JIRA_ID", "BTN-28904 & BTN-30063 & BTN-30847");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG025");
		attributeMap.put("SVN_REVISION", "92826");
	}

	public POS_GUI_BG025(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG025", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/***Logout and login as 'user'**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Already baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("user", "user", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to PlayReady**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("PlayReady")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PlayReady icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Check if Edit Button is visible.**/
		Browser.getBrowserInstance().delay(5);
		int visible =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Edit") && elem.isDisplayed()) {
				visible =1;
				break;
			}
		} 
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Buttons are displayed. ", 1, "EQ", visible, 0);
		Browser.getBrowserInstance().delay(5);
		/**Refresh and navigate back to Widevine.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Widevine**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("Widevine")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Widevine icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Edit Button**/
		Browser.getBrowserInstance().delay(5);
		visible =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Edit") && elem.isDisplayed()) {
				visible =1;
				break;
			}
		} 
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Buttons are displayed. ", 1, "EQ", visible, 0);
		/**Now validate the same with the credentials of 'Planner'**/
		/***Logout and login as 'user'**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Already baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("planner", "planner", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
		Navigator.navigateTo("DRM");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to PlayReady**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("PlayReady")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PlayReady icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Check if Edit Button is visible.**/
		Browser.getBrowserInstance().delay(5);
		visible =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Edit") && elem.isDisplayed()) {
				visible =1;
				break;
			}
		} 
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Buttons are displayed. ", 1, "EQ", visible, 0);
		Browser.getBrowserInstance().delay(5);
		/**Refresh and navigate back to Widevine.**/
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/**Navigate to Widevine**/
		Browser.getBrowserInstance().delay(3);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("CONF_LEFTBAR").getElementObj())) {
			if(null != elem.getAttribute("title") && elem.getAttribute("title").trim().equals("Widevine")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Widevine icon. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			}
		}
		/**Click on Edit Button**/
		Browser.getBrowserInstance().delay(5);
		visible =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").trim().contains("containerNode") && elem.getText().trim().equals("Edit") && elem.isDisplayed()) {
				visible =1;
				break;
			}
		} 
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Buttons are displayed. ", 1, "EQ", visible, 0);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG025", 1);
		/***Logout and login as 'admin'**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Already baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
	}
}

