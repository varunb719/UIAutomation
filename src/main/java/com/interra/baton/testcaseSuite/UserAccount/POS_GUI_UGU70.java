package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU70 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify user settings when a user is delted by another user"); 
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU70");
		attributeMap.put("SVN_REVISION","BTN-30234");
	}
	
	public POS_GUI_UGU70(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU70.",	1);
		
		
		
		/*  Go to User Account */		
		/* 1.)Login to baton using admin user 
		2.)move to setup>accounts>users page  */
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
	//	Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* 3.)create 2 users with admin rights say user1 and user2 */
		createUser("user1");
		createUser("user2");
		
		/* 4.)login with user1 and goto setup>baton system settings page and make some changes in settings */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		//Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		//Accounts.accessAccounts().clickOnButton("edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(5);
		
		WebElement e = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show N-path components for File Path in Task grid");
		SuiteUtility.accessSuiteUtility().setCheckBox(e, 1);
		//Accounts.accessAccounts().clickOnButton("save");
		Browser.getBrowserInstance().delay(4);
		
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		Browser.getBrowserInstance().delay(5);
		
		
		/* 5.)now logout and login with user2 */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		
		/* 6.)delete user1  */
		String [] account = {"user1"};		
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		
		/* 7.)Now check the user settings of user1 on baton systems setting spage */		
		Others.accessOthers().gotoOthers();
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		//Accounts.accessAccounts().clickOnButton("edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		Browser.getBrowserInstance().delay(4);
		WebElement e11= SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show N-path components for File Path in Task grid");
		
		TLM.accessTLM().addReport("UserAccount | POS_GUI_UGU70 ] : system settings are user specific. So settings of user2 are not retained"
					,(e11.isSelected()));
		
		
	}
	
	public void createUser(String user) {
		/* Register user  */
		String userName = user;
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", userName);
		map.put("Login ID *", userName);
		map.put("Password *", userName);		
		map.put("Confirm Password *",userName);		
		Accounts.accessAccounts().registerUser(map, 1);
				
		/* Give Admin rights to assign all roles */
		Accounts.accessAccounts().clickOnUserLoginID(userName);
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", userName);		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", userName);		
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
		// TODO  : REMOVE this below lines :-  facing issue on this build
		Accounts.accessAccounts().gotoAccountsPage();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ UserAccount | cleanState ] : Execution initiated for POS_GUI_UGU70.",	1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/BatonSystemSettings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		//Accounts.accessAccounts().clickOnButton("edit");
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement e = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show N-path components for File Path in Task grid");
		SuiteUtility.accessSuiteUtility().setCheckBox(e, 0);
		Browser.getBrowserInstance().delay(4);
		//Accounts.accessAccounts().clickOnButton("save");
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		String [] account = {"user2"};		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);

		
     }

}
