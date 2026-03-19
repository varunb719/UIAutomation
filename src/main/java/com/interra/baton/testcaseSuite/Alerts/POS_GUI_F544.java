package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F544 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that  System Alert event for DB Packing Failed has Been removed in Alert Section>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F544");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_F544 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F544.", 1);
	/**  Create System Alert. **/
	String page = "System Alerts";
	Alerts.accessAlerts().selectSpecifiedAlertPage(page);
	Browser.getBrowserInstance().delay(3);
	List<WebElement> list = new ArrayList<WebElement>();
	list = ElementParser.accessParser().getListOfElements("input",ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
	for (WebElement web : list) {
		WebUtility.accessWebUtility().clickElement(web);
		}
	Browser.getBrowserInstance().delay(3);
	for (WebElement element:ElementParser.accessParser().getListOfElements(
			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
			element.click();
			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
		}
	}
	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Create");
	
	WebElement arrowBtn = this.objBrowser.getDriverInstance().findElement(
	        By.xpath("//td[contains(@class,'dijitArrowButton') and @role='button']")
	);
	
	TLM.accessTLM().addReport("[REPORT | Testcase] : Clicked on Arrow Button", 1, "EQ", WebUtility.accessWebUtility().clickElement(arrowBtn), 1);
	
	List<WebElement> options = this.objBrowser.getDriverInstance().findElements(
	        By.xpath("//tr[contains(@class,'dijitMenuItem')]//td[contains(@class,'dijitMenuItemLabel')]")
	);

	boolean found = false;

	for (WebElement option : options) {
		System.out.println(option.getText().trim());
	    if (option.getText().trim().equalsIgnoreCase("Database packing failed")) {
	        found = true;
	        break;
	    }
	}
	
	
	TLM.accessTLM().addReport("[REPORT | Testcase] : Alert 'Database Packing Failed' is removed in 9.0", 1, "EQ", found?1:0, 0);
	

	
	
	
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F544.", 1);
		/**  Delete Alerts.*/
		}

}
