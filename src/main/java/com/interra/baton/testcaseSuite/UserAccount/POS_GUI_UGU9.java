package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU9 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that option to reset password should not be displayed for Logged in Admin User");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU9");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU9(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU9.",	1);
		
		/** Gor to user account **/
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
	//	Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/** Open admin link **/
	    Accounts.accessAccounts().clickOnUserLoginID("admin");
	    Browser.getBrowserInstance().delay(3);
	    /** Check Reset Button available : Should not available in admin link**/

		//Reset Password
		
	    int resetButton = SuiteUtility.accessSuiteUtility().checkButtonText("Reset Password");
	    TLM.accessTLM().addReport("[UserAccount | Test case - POS_GUI_UGU9] : RESET PASSWORD BUTTON NOT EXIST", 1, "EQ", 0,resetButton );
	
	    
	    int changePassword  = SuiteUtility.accessSuiteUtility().checkAnchorTagExist("changePassword");
	    TLM.accessTLM().addReport("[UserAccount | Test case - POS_GUI_UGU9] : CHANGE PASSWORD BUTTON EXIST", 1, "EQ", 1, changePassword);
	   	
	    Accounts.accessAccounts().gotoAccountsPage();
		//Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
	    Accounts.accessAccounts().clickOnUserLoginID("planner");
	    int chkReset = SuiteUtility.accessSuiteUtility().checkButtonText("Reset Password");
	    TLM.accessTLM().addReport("[USERACCOUNT | Testcase - POS_GUI_UGU9] : RESET PASSWORD BUTTON EXIST ", 1, "EQ", 1,chkReset);
	    
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU9.",1);
		
		
	}

}
