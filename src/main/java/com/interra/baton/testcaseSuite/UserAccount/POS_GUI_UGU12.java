package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU12 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that roles option is not displayed for Admin user");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU12");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU12(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU12.",	1);
		
		//Open Account Page 
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(2);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* Open admin link and check edit rights available for Roles */
		Accounts.accessAccounts().clickOnUserLoginID("admin");
		//Accounts.accessAccounts().clickOnButton("edit");

		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		
		/* Check Roles disable for BAton Viewer */ 
		String BatonViewer  = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Baton Viewer").getAttribute("aria-disabled");
		TLM.accessTLM().addReport("[UserGroup | TestCase - POS_GUI_UGU12] : Baton Viewer Exist-  Roles option should be grayed out.", BatonViewer.contains("true"));
		
		/* Check Roles disable for System Administrator */ 		
		String SA = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("System Administrator").getAttribute("aria-disabled");
		TLM.accessTLM().addReport("[UserGroup | TestCase] - POS_GUI_UGU12 : System Administrator Exist-  Roles option should be grayed out.", SA.contains("true"));
				
		/* Check Roles disable for Test Plan Manager */ 		
		String TM = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Test Plans Manager").getAttribute("aria-disabled");
		TLM.accessTLM().addReport("[UserGroup | TestCase] - POS_GUI_UGU12 : Test Plan Manager Exist -  Roles option should be grayed out.", TM.contains("true"));
		
		/* Check Roles disable for User */ 
		String User = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("User").getAttribute("aria-disabled");
		TLM.accessTLM().addReport("[UserGroup | TestCase] - POS_GUI_UGU12 : User Exist -  Roles option should be grayed out.", User.contains("true"));
		
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU12.",1);
		
		
	}

}
