package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU18 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that non admin user does not has the right to deny permissions for TP/WF/SF/CL/Report template/E-mail template");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU18");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU18(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU18.",	1);
		
		/* Logout admin and login with planner */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		
		/*1. Navigate to "Baton --> Setup --> Accounts--> Users"
		2. Click on any users say planner*/
		/* Go to user and click on planner */
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().clickOnUserLoginID("planner");
		
		try{
			//int EditRights= SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");

			int EditRights = SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Edit");
			TLM.accessTLM().addReport("[USerAccount | POS_GUI_UGU18] :  Edit button is not present ", 1, "EQ", 1, EditRights);
		}catch(Exception e) {
			TLM.accessTLM().addReport("[USerAccount | POS_GUI_UGU18] :  Edit button is not present ", 1, "EQ", 0, 0);
		}
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU18.",	1);
		
     }
}
