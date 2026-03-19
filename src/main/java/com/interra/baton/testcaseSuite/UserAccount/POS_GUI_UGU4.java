package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;
import java.util.NoSuchElementException;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU4 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that admin user can add a new user successfully.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU4");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU4(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU4.",	1);
		
		//To go to the groups page.
		Accounts.accessAccounts().gotoAccountsPage();
		//Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "testuser12");
		map.put("Login ID *", "test12");
		map.put("Password *", "testuser@123");
		map.put("Confirm Password *", "testuser@123");
		Accounts.accessAccounts().registerUser(map, 1);
		
		int userRegistered = SuiteUtility.accessSuiteUtility().verifyToastContent("User added successfully");
		TLM.accessTLM().addReport("[UserAccount | TestCase - POS_GUI_UGU4 ] : USER REGISTERED SUCCESSFULLY", 1, "EQ", 1, userRegistered);
		
		
		WebElement roles = Accounts.accessAccounts().getRoles("test12", 2);
		
		TLM.accessTLM().addReport("[UserAccount | Testcase ] : Default role of each added user should by “Baton Viewer” by-default.",roles.getText().equals("Baton Viewer"));
		
		Home.accessHome().batonLogout(1);		
		Home.accessHome().batonLogin("test12","testuser@123", 1);
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().gotoAccountsPage();
		
		WebElement UserLogin = CommonUtility.getDisplayedElement("CURRENT_USER");
		TLM.accessTLM().addReport("[UserAccount | Testcase ] : USER INFORMATION AT THE UPPER RIGHT CORNER ", UserLogin.getText().contains("testuser12"));
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU4.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin",1);
		String [] account = {"test12"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU4] : DELETE USER ACCOUNT",1);
		
	}


}
