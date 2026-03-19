package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGG25 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Now option has been added to keep the group settings disabled and specify only User Settings"
				+ "Verify that setting \"Using LDAP group mapping\" under Manage LDAP User Role setting has been changed Using Baton LDAP mapping");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGG25,POS_GUI_LUGG26");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGG25(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU31.", 1);
		
		/**** Go to LDAP Server Page and Register ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		data.put("Login Attribute", "sAMAccountName");
//		data.put("Role Attribute", "title");

		Accounts.accessAccounts().registerLDAPServer(data);
		
		/*** Check the LDAP user And LDAP group Settings on Server Settings Page  ***/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		try{
			WebElement usertable = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@data-dojo-attach-point='ldapUserSettings']"));
			WebElement grouptable = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//table[@data-dojo-attach-point='ldapGroupSettings']"));
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Now Setting should display User and Group settings in different tables", 1, "EQ",
					usertable.isDisplayed() && grouptable.isDisplayed()?1:0, 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Now Setting should display User and Group settings in different tables", 1, "EQ",
					0, 1);
		}
		
		/*** Check for Option Enable group setting  ***/
		try{
			WebElement grpsetting = AccountsOR.getElement("ENABLEGROUPSETTING");
			
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : An Option Enable group setting should be displayed which should be disabled by-default", 1, "EQ",
					grpsetting.isDisplayed()?1:0, 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : An Option Enable group setting should be displayed which should be disabled by-default", 1, "EQ",
					0, 1);
		}
		
//		/***  Go to LDAP Authorization settings  ***/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		/***  Check Values of Manage LDAP user roles  ***/
//		WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//td[text()='Manage LDAP User Roles']//following::td[1]"));
//		
//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Prior to 7.6 Release option was \"Using LDAP group mapping\" has been changed to USing Baton LDAP mapping.", 1, "EQ",
//				elm.getText().contains("Using Baton LDAP mapping")?1:0, 1);
		
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU31", 1);
		
		/** Delete LDAP server. **/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
	}
}
