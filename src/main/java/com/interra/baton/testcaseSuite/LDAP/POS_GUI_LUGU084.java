package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU084 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that on the LDAP user page, the sync is not taking much time"
				+ "Check that on the LDAP Group page, the sync is not taking much time");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU084,POS_GUI_LUGU085");
		attributeMap.put("SVN_REVISION", "");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_LUGU084(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU084.",
				1);

		/**** Go to LDAP Server Page and Register ****/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
		data.put("Login Attribute", "sAMAccountName");

		Accounts.accessAccounts().registerLDAPServer(data);

		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(3);

		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(2);

		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");

		Browser.getBrowserInstance().delay(2);

		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "DC=interranoida,DC=com",
				1);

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
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com",
				1);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("sub");

		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");

		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");

		/**** Now go to LDAP User Page ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");

		Browser.getBrowserInstance().delay(2);
		WebElement SyncWithLDAPServer = CommonUtility.getElement("SyncWithLDAP_Server");
		WebUtility.accessWebUtility().clickElement(SyncWithLDAPServer);

		int flag = 0;
		int count = 0;
		while (count != 30) {
			SuiteUtility.accessSuiteUtility().waitForPageLoading();

			WebElement elm = SuiteUtility.accessSuiteUtility()
					.getDivElementText("LDAP groups and users are getting synced");
			if (elm == null) {
				flag = 1;
				break;
			}

			count++;
			Browser.getBrowserInstance().delay(1);
		}

		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Sync should be completed within 30 seconds and all users should be listed there",
				1, "EQ", flag, 1);

		/**** Go to group page and Add roles to Some Groups ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		Browser.getBrowserInstance().delay(2);
		SyncWithLDAPServer = CommonUtility.getElement("SyncWithLDAP_Server");
		WebUtility.accessWebUtility().clickElement(SyncWithLDAPServer);

		flag = 0;
		count = 0;
		while (count != 30) {
			SuiteUtility.accessSuiteUtility().waitForPageLoading();

			WebElement elm = SuiteUtility.accessSuiteUtility()
					.getDivElementText("LDAP groups and users are getting synced");
			if (elm == null) {
				flag = 1;
				break;
			}

			count++;
			Browser.getBrowserInstance().delay(1);
		}

		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Sync should be completed within 30 seconds and all users should be listed there",
				1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU084", 1);

		/** Delete LDAP server. **/
		Accounts.accessAccounts().gotoLDAPServerPage();

		Browser.getBrowserInstance().delay(1);

//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");

		/**** Go to LDAP Server Page and Register ****/
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "X5b4-NoFriPH");
		data.put("Login Attribute", "sAMAccountName");

		Accounts.accessAccounts().registerLDAPServer(data);

		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);

		/**** Add user Search base ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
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

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("(no value)");

		/**** Save the settings ****/
//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");

		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");

		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");

		Browser.getBrowserInstance().delay(1);

//		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");

		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}
}
