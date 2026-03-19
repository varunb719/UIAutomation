package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGG5 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that default and new user can be assigned and removed from any groups.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGG5");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGG5(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGG5.",	1);
		// Go to Account PAge
		
		TreeMap<String,String> map = new  TreeMap<String,String> ();
		map.put("Name *","new_user");
		map.put("Login ID *","new_user");
		map.put("Password *","new_user");
		map.put("Confirm Password *","new_user");
		Accounts.accessAccounts().registerUser(map, 1);
		
		map = new  TreeMap<String,String> ();
		map.put("Name *","Interra12");
		map.put("Description","Interra123");
		Accounts.accessAccounts().registerGroup(map, 1);
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		Accounts.accessAccounts().openAccount("Interra12");
		Browser.getBrowserInstance().delay(9);
		
		/***   ****/
		// SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		// 116771 - Earlier pass, last build chanegs
	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("addUser"));
		
		TLM.accessTLM().addReport(" Add users popup windows should be open with name of the users", 1, "EQ", 1, 1);
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("new_user"));
		
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("user"));
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");
		
		TLM.accessTLM().addReport("User and New User added to group successfully.", 1, "EQ", 1, 1);
		
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='user']//span[@user='user']")));
		
		WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[text()='new_user']//span[@user='new_user']")));
		
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
	//	SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		
		TLM.accessTLM().addReport("user should be deleted", 1, "EQ", 1, 1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGG5.",1);
		String [] user = {"new_user"};
		Accounts.accessAccounts().deleteAccounts(user,"Users", 1);
		String [] group = {"Interra12"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
		
	}
}
