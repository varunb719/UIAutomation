package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU53 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that non-admin can not set the restriction for TP/WF/SF/CL/Report template/E-mail template for LDAP user and LDAP groups");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU53");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU53(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU53.", 1);
		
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
		
		/**** Save the settings ****/
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u2");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
				
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u3", "CMmzG^t6HUhw", 1);
		
		/*** Click on user --> permission ***/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions");
		
		List<WebElement> verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Edit']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Check that no Edit buttons are displayed in the UI.n", 1, "EQ",
				verify.size()==0?1:0, 1);
		
	}
	
	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU53", 1);
		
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
		
		Accounts.accessAccounts().SetSearchBaseForLDAPUserorGroupSettings("ldapUserSettings", "", 1);
		
		/**** With this add other settings also ****/
		WebElement id = SuiteUtility.accessSuiteUtility().getInputElementAfterText("ID Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(id, "");
		
		WebElement title = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Title Attribute");
		WebUtilityNew.accessWebUtilityNew().setElementText(title, "");
			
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
