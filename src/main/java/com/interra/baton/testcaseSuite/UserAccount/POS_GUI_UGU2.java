package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU2 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that if we login in Baton with any user then star (*) is displayed with logged-in user in Accounts --> Users page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU2");
		attributeMap.put("SVN_REVISION","");
	}

	public POS_GUI_UGU2(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public void checkStarDisplayed() {		
		ArrayList<String> user  = new ArrayList<>();
		 /* 1. Login in Baton wih Admin/Planner/Users/Viewer */ 
		
		user.add("admin");
		user.add("planner");
		user.add("user");
		user.add("viewer");
		
		for (String userName : user) {
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(userName, userName, 1);
			Accounts.accessAccounts().gotoAccountsPage();
			Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
			/* 2. Navigate to Accounts --> Users and Observe */
			List<WebElement> userList = Accounts.accessAccounts().getUserList();
			int starFlg=0;
			for (WebElement usr : userList) {
				System.out.println(usr.getText());
				if(usr.getText().contains(userName+" *")) {
					starFlg++;
					break;
				}
			}
			System.out.println("Star flag" + starFlg);
			TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU2 ] : Star (*) should be displayed with Logged-in user. " + userName, 1,"EQ",1,starFlg);
			
			
		}
		
	}
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU2.",	1);
		
		checkStarDisplayed();	
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU2.",1);
		
		
	}

}
