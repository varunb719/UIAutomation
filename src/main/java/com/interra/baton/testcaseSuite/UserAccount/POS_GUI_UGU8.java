package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU8 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that check box for logged in user should be displayed grayed out And logged in user should not be removed");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU8");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU8(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU8.",	1);
		/* 1. Launch the application and log in as a admin user.
		2. Go to Setup-> Accounts -> User accounts */
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		/* 3) Check for Check box in front of Logged in User */
		
		WebElement e = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("admin *");
		TLM.accessTLM().addReport("[ UserAccount | report - POS_GUI_UGU8] : Check box in front of Logged in user displayed Disabled.", !(e.isEnabled()));
		
		/* 4) Now Register a new user With Admin Rights */
		
		TreeMap<String,String>
  		map = new TreeMap<String, String>(); 
 		map.put("Name *","admin_rights");
 		map.put("Login ID *","admin_rights");
		map.put("Password *","admin_rights");
 		map.put("Confirm Password *","admin_rights");
		Accounts.accessAccounts().registerUser(map, 1);
		
		Accounts.accessAccounts().clickOnUserLoginID("admin_rights");
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "admin_rights");		
		Name.put("Name", "admin_rights");
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "admin_rights@abc.com");				
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		Role.put("Test Plans Manager", "yes");
		Role.put("System Administrator", "yes");
		
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");
		/* 5) Log in With new user and Check for Checkbox in front of Logged in new user.*/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin_rights", "admin_rights", 1);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		
		WebElement admin_rights = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("admin_rights *");
		TLM.accessTLM().addReport("[ UserAccount | report - POS_GUI_UGU8] : Check box in front of Logged in user displayed Disabled.", !(admin_rights.isEnabled()));
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU8.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		String [] account = {"admin_rights"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU8] : DELETE USER ACCOUNT",1);
		
	}

}
