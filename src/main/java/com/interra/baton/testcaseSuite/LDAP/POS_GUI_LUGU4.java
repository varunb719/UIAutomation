package com.interra.baton.testcaseSuite.LDAP;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_LUGU4 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> usermap;

	/***********************
	  Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if Any  wrong Credentials are Specified while Modifying the Existing credentials then Error Message should be reported"
				+ "Check that if LDAP is registered in Baton then the tab of  LDAP Users and  LDAP Groups is displayed but the Groups and Roles tab are displayed.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_LUGU4, POS_GUI_LUGU5");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_LUGU4(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	  Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_LUGU4.", 1);

		/**** Go to Setup-> Account--> LDAP server page ****/
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		/**** Register LDAP server ****/
		HashMap<String,String> data = new  HashMap<String,String> ();
		data.put("Host", "192.168.4.19");
		data.put("Port", "389");
		data.put("Use SSL", "OFF");
		data.put("Bind DN", "CN=media,CN=Users,DC=interranoida,DC=com");
		data.put("Bind password", "CMmzG^t6HUhw");
		
		Accounts.accessAccounts().registerLDAPServer(data);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Bind Distinguish Name *", "user");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Bind password", "CMmzG^t6HUhw");
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("save");
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error message 'LDAP credentails provided are invalid'. is shown", 1, "EQ",
				SuiteUtility.accessSuiteUtility().verifyToastContent("LDAP credentials provided are invalid"), 1);
		
		/*************************************/
		
		Browser.getBrowserInstance().delay(1);
		List<WebElement> hover = SuiteUtility.accessSuiteUtility().getlinkText("Accounts");
		Actions action  = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.moveToElement(hover.get(1)).perform();
		
		int flag = 0;
		for(WebElement elm : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//a[@parent='Setup/Accounts']"))){
			if(elm.isDisplayed() && (elm.getText().contains("Users") || elm.getText().contains("Groups") || elm.getText().contains("Roles") || 
					elm.getText().contains("Account Policy") || elm.getText().contains("LDAP Server") || elm.getText().contains("LDAP Users") || 
					elm.getText().contains("LDAP Groups") || elm.getText().contains("Resource Ownership"))){
				flag++;
			}
		}
		
		System.out.println(flag);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] :  buttons displayed on page are: a. User, b. Groups, c. Roles, d. Account Policy,"
				+ " e. LDAP server, f. LDAP user, g. LDAP groups", 1, "EQ",flag, 8);
	}

	/*******************
	  Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_LUGU4", 1);
		
		Accounts.accessAccounts().gotoLDAPServerPage();
		
		Browser.getBrowserInstance().delay(1);
		
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("deleteButton");
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("OK");
		
		
	}
}
