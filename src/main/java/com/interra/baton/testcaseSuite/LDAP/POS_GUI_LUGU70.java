package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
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
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU70 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that id and Title attribute for user and group are not mandatory Now"
				+ "Verify that activtated button should not be displayed once LDAP server has been activated");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU70, POS_GUI_LUGU71");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU70(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU70.", 1);

		/**** Go to LDAP server page ****/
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
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : LDAP server gets registered Properly.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("LDAP Server registered successfully"), 1);
		
		/**** Now go to advanced settings ****/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Settings");
		Browser.getBrowserInstance().delay(1);
		
		/**** Add user Search base ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Search Scope *", 2);
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("sub");
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
	
		/**** Now Enable group settings ****/
		Accounts.accessAccounts().EnableDisableSliderButton("Enable group setting", "Enable");
		
		/**** Add group search base as ****/
		WebElement groupaddicon = AccountsOR.getDisplayedElement("GROUPADDICON");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Add icon in group Settings", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(groupaddicon), 1);
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapGroupSettings", "OU=Automation,OU=Interra,DC=interranoida,DC=com", 1);
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		try{
			SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Error should be reported for ID or title attribute", 1, "EQ",
					1, 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Error should be reported for ID or title attribute", 1, "EQ",
					0, 1);
		}
		
		/**** Now Go to Accounts | LDAP user And LDAP groups page ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		List<WebElement> userlist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='No LDAP user registered.']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No user listed.", 1, "EQ",
					userlist.size(), 1);

		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		List<WebElement> grouplist = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='No LDAP group registered.']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No group listed.", 1, "EQ",
					grouplist.size(), 1);

		
		/**** Now again Go to Accounts | LDAP Server Page ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LDAP");
		Browser.getBrowserInstance().delay(3);
		
		/**** And Click on Activate button  ****/
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Activate");
		WebUtility.accessWebUtility().selectFormButton(null, "Activate");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Message 'LDAP server has been activated' should be displayed", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("LDAP Server activated successfully"), 1);
		
		/**** Now Go to Accounts | LDAP user And LDAP groups page again ****/
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		List<WebElement> verify = AccountsOR.getListOfElements("USERORGROUPNAMES");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : User listed properly.", 1, "EQ",
				verify.size()>0?1:0, 1);
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		verify = AccountsOR.getListOfElements("USERORGROUPNAMES");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Groups listed properly.", 1, "EQ",
				verify.size()>0?1:0, 1);
		
		Accounts.accessAccounts().gotoLDAPServerPage();
		Browser.getBrowserInstance().delay(3);
		int count = 0;
		WebElement activate = AccountsOR.getElement("ACTIVATE_BUTTON");
		if(activate.isDisplayed()) {
			count = 1;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Activate button Should not be displayed Once LAP server has been activated.", 1, "EQ",
				count, 0);

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU70", 1);
		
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
