package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_60 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new tab with name Virtual Smart Folders has been added in the permission section of all the Users (Admin, PlannerViewer or any newly created user) to which user can Allow or Deny permissions.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_F_60");
		attributeMap.put("SVN_REVISION","72734");
		attributeMap.put("Edition", "NotStandard");
	}

	public SF_F_60(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_60 ..... ",
		
						1);
		
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().openAccount("admin");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		String xpath = "//span[text()='Virtual Smart Folders']";
		WebElement VSFElement = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Virtual Smart Folders tab has been added in Accounts>Users>Permissions for User - Admin"
	  						 + " .. ", 1, "EQ", VSFElement.isDisplayed()?1:0, 1);
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("planner","planner", 1);
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().openAccount("planner");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		VSFElement = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Virtual Smart Folders tab has been added in Accounts>Users>Permissions for User - Planner"
	  						 + " .. ", 1, "EQ", VSFElement.isDisplayed()?1:0, 1);
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("user","user", 1);
		
		Navigator.navigateTo("Users");
		Accounts.accessAccounts().openAccount("user");
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		VSFElement = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		
		this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Virtual Smart Folders tab has been added in Accounts>Users>Permissions for User - User"
	  						 + " .. ", 1, "EQ", VSFElement.isDisplayed()?1:0, 1);
		
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_60..... ",
						1);
		
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("admin","admin", 1);
		
	}
}
