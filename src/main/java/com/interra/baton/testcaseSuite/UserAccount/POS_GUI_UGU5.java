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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU5 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that admin user can edit and delete the user");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU5");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU5(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU5.",	1);
		
		//To go to the groups page.
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");			
		/** open user link **/
		Accounts.accessAccounts().clickOnUserLoginID("user");		
		/** Edit User account **/
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "user");		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", "defaultUser");		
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
		/** Verify Toast after user edit **/
		int toastMsgForUpdate  = SuiteUtility.accessSuiteUtility().verifyToastContent("User details updated");
		TLM.accessTLM().addReport("[USERGROUP | TESTCASE - POS_GUI_UGU5] : USER DETAILS UPDATED", 1, "EQ", 1, toastMsgForUpdate);
//		
		/** Password Reset **/
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		//Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");		
		Accounts.accessAccounts().openAccount("user");			
		//WebElement resetPassword = CommonUtility.getDisplayedElement("RESET_PASSWORD");
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Reset Password");
		WebUtility.accessWebUtility().selectFormButton(null,"Reset Password");
		//resetPassword.click();
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		System.out.println(popup.getText());
		String popUpData = popup.getText();
		String[] NewPasswordArray = popUpData.split(":",2);
		String actualPassword = NewPasswordArray[1].trim();
		Home.accessHome().batonLogout(1);		
		Home.accessHome().batonLogin("user","user", 1);
		Browser.getBrowserInstance().delay(3);
		System.out.println(actualPassword);
		
		/** Login with New Password **/
		Home.accessHome().batonLogin("user",actualPassword, 1);
		Browser.getBrowserInstance().delay(3);		
		
		/** Check user account **/
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();		
		WebElement  userEmail = CommonUtility.getElement("USER_EMAIL");
		System.out.println(userEmail.getText());		
		
		if(userEmail.getText().contains("abc@abc.com")) {
			TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER EMAIL EXIST ", 1,"EQ", 1, 1);
		}
		else {

			TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER EMAIL EXIST ", 1,"EQ", 1, 0);
		}
		WebElement currentUser = CommonUtility.getDisplayedElement("CURRENT_USER");
		if(currentUser.getText().contains("defaultUser")) {
			TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER Name EXIST ", 1,"EQ", 1, 1);
		}
		else {
			TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER NAME EXIST ", 1,"EQ", 1, 0);
		}
		
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");		
		Accounts.accessAccounts().clickOnUserLoginID("user");
		WebElement userName  = Accounts.accessAccounts().checkUserDetail("Name *",2);
		System.out.println(userName.getAttribute("value").contains("defaultUser"));
		TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER NAME CORRECT ", userName.getAttribute("value").contains("defaultUser"));	
				
		WebElement NewEmail  = Accounts.accessAccounts().checkUserDetail("E-mail",2);
		System.out.println(NewEmail.getAttribute("value").contains("abc@abc.com"));
		TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER EMAIL CORRECT ", NewEmail.getAttribute("value").contains("abc@abc.com"));
		
		System.out.println(NewEmail.getText());
		Home.accessHome().batonLogin("admin","admin", 1);		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		String [] account = {"user"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU5] : DELETE USER ACCOUNT",1);
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU5.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");	
		TreeMap<String,String>
		  		map = new TreeMap<String, String>(); 
		 		map.put("Name *","user");
		 		map.put("Login ID *","user");
				map.put("Password *","user");
		 		map.put("Confirm Password *","user");
		Accounts.accessAccounts().registerUser(map, 1);
		
		/** Edit User account **/
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "user");		
		HashMap <String, String> Email = new HashMap <String, String>();
		Name.put("Name", "user");		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");		
		
		
	}


}
