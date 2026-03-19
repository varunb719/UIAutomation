package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import javax.security.auth.login.AccountNotFoundException;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NEG_GUI_M005 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String,String> usermap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that Baton application allows to register a user having more than 100 char long login id, title, password and confirmed password.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_M005");
		attributeMap
				.put("SVN_REVISION",
						"72222");
	}

	public NEG_GUI_M005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_M005 ..... ",
						1);
        //Add a new user
		usermap= new TreeMap<String, String>();
		usermap.put("Name *", "abcdeabcdeabcdeabcdeabcde");
		usermap.put("Login ID *", "abcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdea");
		usermap.put("Password *", "abcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdea");
		usermap.put("Confirm Password *", "abcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdeabcdea");
		Accounts.accessAccounts().registerUser(usermap, 1);
	
		Home.accessHome().batonLogout(1);
		
		Browser.getBrowserInstance().delay(5);
		
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		Accounts.accessAccounts().gotoAccountsPage();
		Accounts.accessAccounts().selectoptionfromAccountsDropDown("Setup/Accounts/Users");
		Browser.getBrowserInstance().delay(5);
		if (!Accounts.accessAccounts().isAccountsExists(usermap.get("Name *"), 1)){
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : User is able to register user with characters limit greater than 100 "
							 + " .. ", 1, "EQ",1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Negative ] : User is able to register user with characters limit greater than 100 "
							 + " .. ", 1, "EQ",0, 1);
			
		}
		}
		
		

		

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_M005 ..... ",
						1);
		String [] account2={usermap.get("Name *")};
		Accounts.accessAccounts().deleteAccounts(account2,"Users", 1);

	}

}
