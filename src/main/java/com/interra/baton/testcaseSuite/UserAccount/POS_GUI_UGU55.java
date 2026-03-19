package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU55 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that non admin user is not able to change the setting of permissions.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU55");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU55(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU55.",	1);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		/*  Go to User Account */
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		Accounts.accessAccounts().clickOnUserLoginID("user");
		/** Navigate to permission page **/
		Accounts.accessAccounts().NavigateToPermissionsinAccountSection();
		
		/** Click on Advanced Permission tab **/
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Advanced Permissions");

		/** Check Change Rights to planner **/	
		int buttonExist = SuiteUtility.accessSuiteUtility().checkButtonExist("edit");
		TLM.accessTLM().addReport("[UserGroup | Testcase  - POS_GUI_UGU55] : planner is not able to make changes in the advanced permissions page.", 1,"EQ",0,buttonExist);			
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU55.",	1);
		
     }

}
