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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_UGU3 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that a new user should not be registered if any mandatory field is left Blank");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU3");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU3(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU3.",	1);
		
		//To go to the groups page.
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		
		/* Register user with blank field */
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "");
		map.put("Login ID *", "planner");
		map.put("Password *", "");		
		map.put("Confirm Password *","");		
		Accounts.accessAccounts().registerUser(map, 1);
		
		/* Verify Toast */
		int checkTooltip=  SuiteUtility.accessSuiteUtility().verifyToolTipText("This value is required");
		TLM.accessTLM().addReport("[USERGROUP | TESTCASE - POS_GUI_UGU3] : TOOLTIP SHOWING - VALUE IS REQUIRED ", 1, "EQ", 1, checkTooltip);
		
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU3.",1);	
		
	}


}
