package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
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

public class POS_GUI_UGU6 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that admin user can edit and delete the newly created user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU6");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU6(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU6.",	1);
		/*  Login in with Baton through Admin user
		 2. Navigate to Baton --> Setup --> Account --> users */
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");	
		TreeMap<String,String>
		  		map = new TreeMap<String, String>(); 
		 		map.put("Name *","defaultUser");
		 		map.put("Login ID *","defaultUser");
				map.put("Password *","defaultUser");
		 		map.put("Confirm Password *","defaultUser");
		Accounts.accessAccounts().registerUser(map, 1);
		
		
		/* 3. Click on Created User
		 4. Click on 'Edit' button and Change the Name and E-mail ID
		 5. Now Update the roles of the selected user
		 6. Click on save changes button
		 */
		Accounts.accessAccounts().clickOnUserLoginID("defaultUser");
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "defaultUser");		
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
		TLM.accessTLM().addReport("[USERGROUP | TESTCASE - POS_GUI_UGU6] : USER DETAILS UPDATED", 1, "EQ", 1, toastMsgForUpdate);
	//	
		/** Password Reset **/
		
		/*
		

		
		A step10. Roles, name and emailid should be changed

		At step13. "Are you sure, you want to delete 2 User Accounts ?" should be displayed in pop up windows with 'OK and Cancel' button,  if we delete single user then 
		message should be 'Are you sure, you want to delete <Login ID> ?'

		At step14. User should be deleted with message 'User deleted'
		
		/* 7. Click on Reset password Button for the Selected user.*/
		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		//Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");		
		Accounts.accessAccounts().openAccount("defaultUser");			
		//WebElement resetPassword = CommonUtility.getDisplayedElement("RESET_PASSWORD");
		//resetPassword.click();
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Reset Password");
		WebUtility.accessWebUtility().selectFormButton(null, "Reset Password");
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		System.out.println(popup.getText());
		/* Password for User <Name> has been changed. The new password is: <new password> should be shown on pop up. */
		TLM.accessTLM().addReport("[UserAccount |  Test case ] : New PAssword showing on pop up", popup.getText().contains("Password for defaultUser has been changed. The new password is:"));
		
		String popUpData = popup.getText();
		String[] NewPasswordArray = popUpData.split(":",2);
		String actualPassword = NewPasswordArray[1].trim();
		/* 8. Login with modified user with old password */
		Home.accessHome().batonLogout(1);		
		Home.accessHome().batonLogin("defaultUser","defaultUser", 1);
		Browser.getBrowserInstance().delay(3);
		WebElement message = Home.accessHome().getSpanMessageOnLoginPage();
		/* User should not able to login with old password */
		TLM.accessTLM().addReport("[UserAccount | Testcase ]:Not able to login with old PAssword",
				(message.getText().contains("Login ID or password is incorrect. Please try again.")));
		Browser.getBrowserInstance().delay(3);
		System.out.println(actualPassword);
		
		/*  9. Login with modified user with new password*/
		/** Login with New Password **/
		Home.accessHome().batonLogin("defaultUser",actualPassword, 1);
		Browser.getBrowserInstance().delay(3);	
		/** Check user account **/
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();		
		WebElement  userEmail = CommonUtility.getElement("USER_EMAIL");
		System.out.println(userEmail.getText());		
		TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER EMAIL EXIST " , userEmail.getText().contains("abc@abc.com"));
		
		WebElement currentUser = CommonUtility.getDisplayedElement("CURRENT_USER");		
		TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER Name EXIST ", currentUser.getText().contains("defaultUser"));
		
	/** Check user account **/
	/*	10. Check for Roles, name and emailid in Baton --> Setup --> Account --> users */
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");		
		Accounts.accessAccounts().clickOnUserLoginID("defaultUser");
		WebElement userName  = Accounts.accessAccounts().checkUserDetail("Name *",2);
		System.out.println(userName.getAttribute("value").contains("defaultUser"));
		TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER NAME CORRECT ", userName.getAttribute("value").contains("defaultUser"));	
				
		WebElement NewEmail  = Accounts.accessAccounts().checkUserDetail("E-mail",2);
		System.out.println(NewEmail.getAttribute("value").contains("abc@abc.com"));
		TLM.accessTLM().addReport("[UserAccount |  Testcase ] : USER EMAIL CORRECT ", NewEmail.getAttribute("value").contains("abc@abc.com"));
		
		
		WebElement NewRoles = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Test Plans Manager");
		TLM.accessTLM().addReport("[UserAccount | TestCAse] : ROLE HAS BEEN CHANGED",  NewRoles.isSelected());
	
		/*11. Again login with Admin user */
		/* Are you sure, you want to delete 2 User Accounts ?" should be displayed in pop up windows with 'OK and Cancel' button,  if we delete single user then 
		message should be 'Are you sure, you want to delete <Login ID> ? */
		System.out.println(NewEmail.getText());
		Home.accessHome().batonLogin("admin","admin", 1);		
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("user");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("planner");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		WebElement Deletepopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		System.out.println(Deletepopup.getText());
		TLM.accessTLM().addReport("[UserAccount |  Test case ] : New PAssword showing on pop up", 
				Deletepopup.getText().contains("Are you sure, you want to delete 2 User Accounts"));
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("user");		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Delete");
		WebElement Deletepopup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		System.out.println(Deletepopup1.getText());
		TLM.accessTLM().addReport("[UserAccount |  Test case ] : New PAssword showing on pop up", Deletepopup1.getText().contains("Are you sure, you want to delete"));
		
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Cancel");
		
		
		Accounts.accessAccounts().clickOnUserLoginID("defaultUser");
		TLM.accessTLM().addReport("[USerAccount | Testcase] : User Exist ", 1);
	
		
	
		String [] account = {"defaultUser"};
		/*  User should be deleted with message 'User deleted'*/
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		SuiteUtility.accessSuiteUtility().verifyToastContent("Users deleted succesfully");
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU6] : DELETE USER ACCOUNT",1);


}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU6.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		
	}

}