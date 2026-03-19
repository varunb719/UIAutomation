package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU13 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that able to create and edit a user with uniocde name and special character");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU13");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU13(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU13.",	1);		
		checkWithUnicode("$^^!@", "$^^!@");
//		checkWithUnicode("¬£¬´√¥¬´√¥¬´¬ß¬´√¥¬´¬©¬´√¥¬´√£¬´√¥¬´","$^^!@");
		checkWithUnicode("£´Ù´Ù´ß´Ù´©´Ù´„´Ù´","$^^!@");
		
		
	}	
	
	public void checkWithUnicode(String UniCodeName, String LoginIDs) {
		//To go to the User Account
				Accounts.accessAccounts().gotoAccountsPage();
				Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");	
				
				/* Register user with unicode value */
				TreeMap<String, String> map = new TreeMap<String, String>();
				map.put("Name *", UniCodeName);
				map.put("Login ID *", LoginIDs);
				map.put("Password *", UniCodeName);		
				map.put("Confirm Password *",UniCodeName);		
				Accounts.accessAccounts().registerUser(map, 1);
				int userRegistered = SuiteUtility.accessSuiteUtility().verifyToastContent("User added successfully");
				TLM.accessTLM().addReport("[USERACCOUNT | TESTCASE - POS_GUI_UGU13 ] : USER REGISTERED ", 1, "EQ", 1, userRegistered);
				
				/* Edit unicode user : added roles */
				HashMap <String, String> Name = new HashMap <String, String>();
				HashMap <String, String> LoginID = new HashMap <String, String>();
				LoginID.put("Login ID", LoginIDs);		
				HashMap <String, String> Email = new HashMap <String, String>();
				Email.put("E-mail", "abc@abc.com");
				Name.put("Name", UniCodeName);		
				HashMap <String, String> Role = new HashMap <String, String>();
				Role.put("User", "yes");
				Role.put("Baton Viewer", "yes");
				Role.put("Test Plans Manager", "yes");		
				HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
				data.put("Name", Name);
				data.put("E-mail", Email);
				data.put("Login ID", LoginID);
				data.put("Roles", Role);				
				Accounts.accessAccounts().editUserAccount(data, "Save");		
				int updateUserDetail = SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated");
				TLM.accessTLM().addReport("[USERACCOUNT | TESTCASE - POS_GUI_UGU13 ] : USER ROLES DETAILS UPDATE- Roles should be updated properly. ", 1, "EQ", 1, updateUserDetail);
				
				/** logout the user and login with unicode user created */
				Home.accessHome().batonLogout(1);
				Home.accessHome().batonLogin(LoginIDs, UniCodeName, 1);
				Browser.getBrowserInstance().delay(3);
				
				WebElement currentUser = CommonUtility.getDisplayedElement("CURRENT_USER");	
				String userName = currentUser.getText();
				TLM.accessTLM().addReport("[USERACCOUNT | TESTCASE] : UNICODE NAME SHOWING PROPERLY -  ‚Äú<Name>‚Äù should be displayed in Top right corner showing logged in with newly added user.", currentUser.getText().contains(UniCodeName));
			
				Home.accessHome().batonLogout(1);
				Home.accessHome().batonLogin("admin","admin",1);
				Browser.getBrowserInstance().delay(20);
				String [] account = {LoginIDs};
				Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
				
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU13.",1);
		
		
		
		
	}

}
