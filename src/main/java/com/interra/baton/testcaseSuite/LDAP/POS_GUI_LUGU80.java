package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU80 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that group roles will get assigned in case User roles are not defined");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU80");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU80(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU80.", 1);
		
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
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "cn");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "cn");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("sub");
		
		/**** Now Enable group settings ****/
		Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting", "Enable");
		
		/**** Add group search base ****/
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
//		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
//		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
//		
//		/*** Go to LDAP Authorization settings ***/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		
//		/*** Change the Settings "Manage LDAP User Roles" to Baton LDAP Mapping ***/
//		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Using Baton LDAP mapping"));
//		
		/***  Disable the settng "Assign Viewer role as default role" and Save the Settings ***/
		WebElement element =  SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Assign Viewer role as default role");
		WebUtilityNew.accessWebUtilityNew().clickElement(element);
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Navigate to Setup --> Accounts --> LDAP Users and select any user ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Now Logout and Try to Login ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto .u10", "xp2#$kal1", 1);
		
		WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//form[@name=\"loginForm\"]//span"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User should not able to Login and Unauthorised error should be reported", 1, "EQ",
				(elm.getText().contains("Please contact administrator") && elm.getText().contains("You are not authorized to login"))?1:0, 1);
		
		Browser.getBrowserInstance().getDriverInstance().navigate().back();
		
		WebUtility.accessWebUtility().refreshBrowser();
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("Autog10");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto .u10", "xp2#$kal1", 1);
		
		WebElement verify = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@title='auto .u10']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : As Now user is associated with Group having Admin rights So on Logging BTNTEST should be logged in as Admin User.", 1, "EQ",
				(verify.getText().equals("auto .u10"))?1:0, 1);
		
	}
	
	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU80", 1);
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		/** Delete LDAP server. **/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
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
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("(no value)");
		
		/**** Add group search base ****/
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "", 1);
		
		/**** Now Disable group settings ****/
		Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting", "Disable");
		
//		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
//		
//		/**** Activate LDAP server ****/
//		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
//		
//		/*** Go to LDAP Authorization settings ***/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		
//		/***  Enable the settng "Assign Viewer role as default role" and Save the Settings ***/
//		WebElement element =  SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Assign Viewer role as default role");
//		WebUtilityNew.accessWebUtilityNew().clickElement(element);		
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}
}
