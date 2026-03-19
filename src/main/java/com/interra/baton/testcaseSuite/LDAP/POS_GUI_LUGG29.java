package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGG29 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Roles column in LDAP Group page will be displayed blank in case Group is not assigned with any roles");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGG29");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGG29(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGG29.", 1);
		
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
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
//		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
//		/*** Go to LDAP Authorization settings ***/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		
//		/*** Select Setting "Using LDAP server attribute " ***/
//		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Using LDAP server attribute"));
//		
//		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
//		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Now go to groups page ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		/***  Check User listing once it is synced with LDAP server ***/
		ArrayList<WebElement> user = AccountsOR.getListOfElements("USERORGROUPNAMES");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All group Added in LDAP server should be displayed", 1, "EQ",
				user.size()==11?1:0, 1);
		
		/*** Now Check for roles assigned to individual Users ***/
		WebElement user1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog1')]//following::div[1]"));
		WebElement user2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog2')]//following::div[1]"));
		WebElement user3 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog3')]//following::div[1]"));
		WebElement user4 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog4')]//following::div[1]"));

//		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Roles should be displayed as per roles specified for group in LDAP server", 1, "EQ",
//				(user1.getText().contains("System Administrator") && user1.getText().contains("Test Plans Manager") && user1.getText().contains("User") && user1.getText().contains("Baton Viewer")
//				 && user2.getText().contains("Test Plans Manager") && user2.getText().contains("User") && user2.getText().contains("Baton Viewer") && user3.getText().contains("User")
//				 && user3.getText().contains("Baton Viewer") && user4.getText().contains("Baton Viewer"))?1:0, 1);

		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Roles should be displayed as per roles specified for group in LDAP server", 1, "EQ",
				(user1.getText().isEmpty() && user1.getText().isEmpty() && user3.getText().isEmpty() && user4.getText().isEmpty())?1:0, 1);
		
//		/*** Now again go to LDAP server |Authorization settings ***/
//		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP");
//		
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		
//		/*** Change the Settings to Baton LDAP Mapping ***/
//		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Using Baton LDAP mapping"));
//		
//		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/*** Now go to groups page ***/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		/***  Check roles of all group ***/
		user1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog1')]//following::div[1]"));
		user2 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog2')]//following::div[1]"));
		user3 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog3')]//following::div[1]"));
		user4 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog4')]//following::div[1]"));
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Now Roles column should be displayed Blank", 1, "EQ",
				(user1.getText().isEmpty() && user1.getText().isEmpty() && user3.getText().isEmpty() && user4.getText().isEmpty())?1:0, 1);
		
		/*** Add the role to that Group ***/
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("Autog1");
		
		for (WebElement ldapuser : elem){
			if(ldapuser.isDisplayed())
				WebUtility.accessWebUtility().clickElement(ldapuser);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("User");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/*** Save and Check the updated Listing ***/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		user1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//a[contains(text(),'Autog1')]//following::div[1]"));
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Role added for specific Group should be displayed in Role Column", 1, "EQ",
				(user1.getText().contains("User") && user1.getText().contains("Baton Viewer"))?1:0, 1);
	}
	
	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGG29", 1);
		
		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			System.out.println("Baton is login state");
		}
		
		/** Delete LDAP server. **/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Delete");
		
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
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "", 1);
		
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
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
//		/*** Go to LDAP Authorization settings ***/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Authorization Settings");
//		Browser.getBrowserInstance().delay(1);
//		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
//		
//		/***  Disable the settng "Assign Viewer role as default role" and Save the Settings ***/
//		Accounts.accessAccounts().EnableDisableSliderButton("Assign Viewer role as default role", "Enable");
//		
//		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Using Baton LDAP mapping"));
//		
//		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
//		
//		/**** Activate LDAP server ****/
//		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
		
		Browser.getBrowserInstance().delay(1);
		
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		WebUtility.accessWebUtility().selectFormButton_Without_GetValue(null, "Delete");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}
}
