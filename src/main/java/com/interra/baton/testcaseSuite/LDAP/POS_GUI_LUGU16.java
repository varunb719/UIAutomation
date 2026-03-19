package com.interra.baton.testcaseSuite.LDAP;

import java.util.ArrayList;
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

public class POS_GUI_LUGU16 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that TP/WF/SF/CL/Report template/E-mail template section is present in the LDAP user and group page");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU16");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU16(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU16.", 1);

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
		
		/**** Activate LDAP server ****/
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		/**** Navigate to Setup --> Accounts --> LDAP Users and select any user ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapUsers");
		
		WebElement user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(1);
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on user", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		List<WebElement> basic = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Basic Details']"));
		List<WebElement> permission = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Permissions']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Basic details tab should be displayed", 1, "EQ",
						basic.size()==1?1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Permission tab should be displayed", 1, "EQ",
				permission.size()==1?1:0, 1);
		
		int flag = 0;
		List<WebElement> details = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table[@data-dojo-attach-point='editTable']//child::td[1]"));
		for(WebElement each : details){
			if(each.getText().contains("Login ID") || each.getText().contains("Name *") || each.getText().contains("E-mail") || 
					each.getText().contains("Groups") || each.getText().contains("Roles")){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Basic details, Login ID, Name, E-mail, Groups and Roles options should be displayed", 1, "EQ",
				flag, 5);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Permissions tab.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions"), 1);
		
		flag=0;
		List<WebElement> tab = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@role='tablist']//child::span[2]"));
		for(WebElement each : tab){
			if(each.getText().contains("Test Plans") || each.getText().contains("Content Locations") || 
					each.getText().contains("Smart Folders") || each.getText().contains("Virtual Smart Folders") || each.getText().contains("Report Templates")
					|| each.getText().contains("Email Templates") || each.getText().contains("Advanced Permissions")){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Permissions, Testplan, Content location, Watch folder, Smart folder, Report template and report templates tab should be displayed.", 1, "EQ",
				flag, 7);
		
		/**** Navigate to Setup --> Accounts --> LDAP Groups and select any group ****/
		
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/LdapGroups");
		
		user = AccountsOR.getListOfElements("USERORGROUPNAMES").get(1);
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on group", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(user), 1);
		
		basic = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Basic Details']"));
		permission = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Permissions']"));
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Basic details tab should be displayed", 1, "EQ",
						basic.size()==1?1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Permission tab should be displayed", 1, "EQ",
				permission.size()==1?1:0, 1);
		
		flag = 0;
		details = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//table[@data-dojo-attach-point='editTable']//child::td[1]"));
		for(WebElement each : details){
			if(each.getText().contains("Name") || each.getText().contains("Users") || each.getText().contains("Roles")){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Basic details, Name, Users and Roles options should be displayed", 1, "EQ",
				flag, 3);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("System Administrator");
				
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Permissions tab.", 1, "EQ",
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Permissions"), 1);
		
		flag=0;
		tab = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[@role='tablist']//child::span[2]"));
		for(WebElement each : tab){
			if(each.getText().contains("Test Plans") || each.getText().contains("Content Locations")  || 
					each.getText().contains("Smart Folders") || each.getText().contains("Virtual Smart Folders") || each.getText().contains("Report Templates")
					|| each.getText().contains("Email Templates") || each.getText().contains("Advanced Permissions")){
				flag++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Permissions, Testplan, Content location, Watch folder, Smart folder, Report template and report templates tab should be displayed.", 1, "EQ",
				flag, 7);

	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU16", 1);
		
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
