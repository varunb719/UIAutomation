package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.AccountsOR;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU11 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to add and remove the group from user tab");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU11");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU11(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU11.",	1);
				
		/*1. Login in Baton with Admin user */
		/* Register user  - PRe-requisite */
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "test");
		map.put("Login ID *", "test");
		map.put("Password *", "test");		
		map.put("Confirm Password *","test");		
		Accounts.accessAccounts().registerUser(map, 1);
		int userRegistered = SuiteUtility.accessSuiteUtility().verifyToastContent("User added successfully");
		TLM.accessTLM().addReport("[USERACCOUNT | TESTCASE - POS_GUI_UGU11 ] : USER REGISTERED ", 1, "EQ", 1, userRegistered);
//		
		/* Click on default and newly created user one by one */
		addRemoveGroup("planner");
		addRemoveGroup("test");		
	}
	


	
	public void addRemoveGroup(String user) {
		
		TreeMap<String, String> map1= new TreeMap<String, String>();
		map1.put("Name *", "Group_UGU11");
		Accounts.accessAccounts().registerGroup(map1, 1);
		
		/* Navigate to Setup --> Accounts --> users */
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		//Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* Click on 'Edit' button */
		Accounts.accessAccounts().clickOnUserLoginID(user);
		//Accounts.accessAccounts().clickOnButton("edit");
		Browser.getBrowserInstance().delay(3);
	
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		
		/* Clikc on Add group (+ icon) option */
		Accounts.accessAccounts().clickOnButton("addGroup");
		Browser.getBrowserInstance().delay(5);
	
		/* Select the groups */
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("Group_UGU11");
		TLM.accessTLM().addReport("[UserAccount |  Testcase - POS_GUI_UGU11] : dd group popup windows should be open with name of the groups", 1);
		Browser.getBrowserInstance().delay(5);
		AccountsOR.getDisplayedElement("ADD_GROUP").click();
		Browser.getBrowserInstance().delay(5);
		/* Click on 'Save' button */
	//	Accounts.accessAccounts().clickOnButton("save");

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		int groupAdded = SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU11] : GROUP ADDED SUCESSFULLY",1, "EQ", 1, groupAdded);
		/*  Again click on Edit button */
		

//		Accounts.accessAccounts().clickOnUserLoginID(user);
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		Browser.getBrowserInstance().delay(15);
		//Accounts.accessAccounts().clickOnButton("edit");
		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		/*  Click on cross (x) button form group column and Click on save changes */
		Accounts.accessAccounts().removeGroupFromUser("Group_UGU11");
		Browser.getBrowserInstance().delay(5);
		//Accounts.accessAccounts().clickOnButton("save");

		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		int groupUpdated = SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU11] : USER DETAIL UPDATED SUCESSFULLY",1, "EQ", 1, groupUpdated);
		Browser.getBrowserInstance().delay(10);
		
		String [] account = {"Group_UGU11"};
		Accounts.accessAccounts().deleteAccounts(account,"Groups", 1);
		int groupRemoved = SuiteUtility.accessSuiteUtility().verifyToastContent("Group(s) Deleted Successfully");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU11] : GROUP DELETED SUCESSFULLY",1, "EQ", 1, groupRemoved);
		

		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU11.",1);
		String [] account = {"test"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
		
		String [] group  = {"Group_UGU11"};
		Accounts.accessAccounts().deleteAccounts(group,"Groups", 1);
	}

}
