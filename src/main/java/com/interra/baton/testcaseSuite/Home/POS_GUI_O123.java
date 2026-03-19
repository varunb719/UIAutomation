package com.interra.baton.testcaseSuite.Home;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_O123 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public WebDriver driver;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to select “Dark” GUI mode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O123");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O123(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O123", 1);

		TreeMap<String, String[]> innerMap = new TreeMap<String, String[]>();
		innerMap.put("Select GUI mode", new String[] { "Dark", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap);

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);

		Navigator.navigateTo("TASKS");

		this.driver = Browser.getBrowserInstance().getDriverInstance();
		String backgroundColor = driver.findElement(By.tagName("body")).getCssValue("background-color");

		TLM.accessTLM().addReport("[ EXPECTED RESULT | POS_GUI_O123 ] : Tasks page is in Dark theme.", 1, "EQ",
				backgroundColor.equals("rgba(3, 1, 13, 1)") ? 1 : 0, 1);

		backgroundColor = null;
		this.driver = null;
		Navigator.navigateTo("PLANNER");

		this.driver = Browser.getBrowserInstance().getDriverInstance();
		backgroundColor = driver.findElement(By.tagName("body")).getCssValue("background-color");
		TLM.accessTLM().addReport("[ EXPECTED RESULT | POS_GUI_O123 ] : Planner page is in Dark theme.", 1, "EQ",
				backgroundColor.equals("rgba(3, 1, 13, 1)") ? 1 : 0, 1);

		backgroundColor = null;
		this.driver = null;
		Navigator.navigateTo("FOLDERS");
		this.driver = Browser.getBrowserInstance().getDriverInstance();
		backgroundColor = driver.findElement(By.tagName("body")).getCssValue("background-color");
		TLM.accessTLM().addReport("[ EXPECTED RESULT | POS_GUI_O123 ] : Folders page is in Dark theme.", 1, "EQ",
				backgroundColor.equals("rgba(3, 1, 13, 1)") ? 1 : 0, 1);

		backgroundColor = null;
		this.driver = null;
		Navigator.navigateTo("SETUP");
		this.driver = Browser.getBrowserInstance().getDriverInstance();
		backgroundColor = driver.findElement(By.tagName("body")).getCssValue("background-color");
		TLM.accessTLM().addReport("[ EXPECTED RESULT | POS_GUI_O123 ] : Setup page is in Dark theme.", 1, "EQ",
				backgroundColor.equals("rgba(3, 1, 13, 1)") ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_O123", 1);

		TreeMap<String, String[]> innerMap = new TreeMap<String, String[]>();
		innerMap.put("Select GUI mode", new String[] { "Light", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap);

	}
}
