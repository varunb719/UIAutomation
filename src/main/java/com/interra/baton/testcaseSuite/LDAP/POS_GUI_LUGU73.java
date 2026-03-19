package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU73 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that In case Multiple Search base for group has been specified then group should be displayed from all search bases.");
		attributeMap.put("JIRA_ID", "BTN-37009");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU73");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU73(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU73.", 1);

		/**** Go to LDAP Server Page ****/
		Accounts.accessAccounts().gotoLDAPServerPage();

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
		
		/**** Add Multiple group search base as ****/
		WebElement groupaddicon = AccountsOR.getDisplayedElement("GROUPADDICON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add icon in group Settings", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(groupaddicon), 1);
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=baton,OU=Interra,DC=interranoida,DC=com", 1);
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 2);
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Now go to LDAP user Page ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/**** Check users listing Once LDAP server is synced ****/
//		 while loop is added because it takes time for users and groups list to appear.
//		 Once this issue is fixed while loop has to be removed 
//		int count = AccountsOR.getListOfElements("USERORGROUPNAMES").size();
//		int timer = 0;
//		while(count==0){
//			Browser.getBrowserInstance().delay(1);
//			timer++;
//			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Wait for list to appear. Timer:"+Integer.toString(timer), 1);
//			count = AccountsOR.getListOfElements("USERORGROUPNAMES").size();
//			if(timer==900)
//				break;
//		}

		List<WebElement> verify = AccountsOR.getListOfElements("USERORGROUPNAMES");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All users from search bases should be displayed properly in LDAP user Page ", 1, "EQ",
				verify.size()>0?1:0, 1);
		
		/**** Now go to LDAP Group Page ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		/**** Check Group listing Once LDAP server is synced ****/
		verify = AccountsOR.getListOfElements("USERORGROUPNAMES");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : All users from Both the search bases should be displayed properly in LDAP user Page and in LDAP group page "
				+ "All the groups present in both search bases should be displayed. "
				+ "and specific group setting page should not get crashed.", 1, "EQ",
				verify.size()>0?1:0, 1);
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP");
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU73", 1);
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
		
		WebElement minus_icon = AccountsOR.getDisplayedElement("GROUPMINUSICON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Minus icon in group Settings", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(minus_icon), 1);
		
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
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Server Settings");
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
	}
}
