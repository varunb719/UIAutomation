package com.interra.baton.testcaseSuite.Settings;


import java.util.HashMap;
import java.util.TreeMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0009 {	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user is allowed to change password....>");
		attributeMap.put("JIRA_ID", "BTN-22090");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0009,POS_GUI_S0010");
		attributeMap.put("SVN_REVISION","63157");
		attributeMap.put("Edition", "NotStandard");
	}
	
	public POS_GUI_S0009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for POS_GUI_S0009.",1);	
		/** Create new User. **/
		System.out.println("BatonToken  == "  + TRM.BatonToken);
		TreeMap<String,String> usermap = new TreeMap<String,String>();
		usermap.put("Name *", "user0009");
		usermap.put("Login ID *", "user0009");
		usermap.put("Password *", "password");
		usermap.put("Confirm Password *", "password");
		Accounts.accessAccounts().registerUser(usermap, 1);
		
		/** Log out and log in with new user. **/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin(usermap.get("Login ID *"),usermap.get("Password *") , 1);
		/** Change password. **/
		
		String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("user0009", "password");
		TRM.BatonToken = tokenID;
		Home.accessHome().changePassword("password","newpassword");
		/** Log in with new user with new password. **/
		
		
		Home.accessHome().batonLogin("user0009","newpassword", 1);
		/** Log out from new user. **/
		Home.accessHome().batonLogout(1);
		/** Log in with admin. **/
		Home.accessHome().batonLogin("admin","admin", 1);
		/** Delete new user. **/
		String [] account = {"user0009"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_S0009.",1); 	
		String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		TRM.BatonToken = tokenID;
     }
}


