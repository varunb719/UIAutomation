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

public class POS_GUI_LUGU48 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if user is logged-in in Baton with different rights than Baton health page and Help is displayed Properly"
				+ "Note: Check with LDAP users (which has all roles, check one by one role)");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU48");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU48(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU48.",	1);
		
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
		List<WebElement> elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u1");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u2");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
				
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Test Plans Manager");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u3");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("User");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		/**** Navigate to Baton --> Setup --> Account --> LDAP users ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		/*** Click any user ***/
		elem = SuiteUtility.accessSuiteUtility().getlinkText("auto.u4");
		
		for (WebElement user : elem){
			if(user.isDisplayed())
				WebUtility.accessWebUtility().clickElement(user);
		}
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Baton Viewer");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		
		/*** Login Baton ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u1", "xp2#$kal1", 1);
		
		/*** Click on Health Page ***/
		String previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Open Baton Diagnostics"));
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		List<WebElement> verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='Baton Health']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton health page showing the current Information and Status and Alerts should be displayed.", 1, "EQ",
				verify!=null?1:0, 1);
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Now Click on Baton Help ***/
		Browser.getBrowserInstance().delay(3);
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("help"));
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Web Help");
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='What Is New']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton Web help should be open", 1, "EQ",
				verify!=null?1:0, 1);
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Login Baton ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u2", "xp2#$kal1", 1);
		
		/*** Click on Health Page ***/
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Open Baton Diagnostics"));
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='Baton Health']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton health page showing the current Information and Status and Alerts should be displayed.", 1, "EQ",
				verify!=null?1:0, 1);
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Now Click on Baton Help ***/
		Browser.getBrowserInstance().delay(3);
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("help"));
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Web Help");
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='What Is New']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton Web help should be open", 1, "EQ",
				verify!=null?1:0, 1);
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Login Baton ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u3", "xp2#$kal1", 1);
		
		/*** Click on Health Page ***/
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Open Baton Diagnostics"));
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='Baton Health']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton health page showing the current Information and Status and Alerts should be displayed.", 1, "EQ",
				verify!=null?1:0, 1);
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Now Click on Baton Help ***/
		Browser.getBrowserInstance().delay(3);
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("help"));
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Web Help");
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='What Is New']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton Web help should be open", 1, "EQ",
				verify!=null?1:0, 1);
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Login Baton ***/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("auto.u4", "xp2#$kal1", 1);
		
		/*** Click on Health Page ***/
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Open Baton Diagnostics"));
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
//		Browser.getBrowserInstance().getDriverInstance().switchTo().frame("bWatch");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='Baton Health']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton health page showing the current Information and Status and Alerts should be displayed.", 1, "EQ",
				verify!=null?1:0, 1);
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		/*** Now Click on Baton Help ***/
		Browser.getBrowserInstance().delay(3);
		previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("help"));
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Web Help");
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='What Is New']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton Web help should be open", 1, "EQ",
				verify!=null?1:0, 1);
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
	}
	
	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU48", 1);
		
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
