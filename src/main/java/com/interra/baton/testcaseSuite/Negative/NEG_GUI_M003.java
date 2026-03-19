package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class NEG_GUI_M003 {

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
						"<Verify that same login id can not be added twice.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_M003");
		attributeMap
				.put("SVN_REVISION",
						"72222");
	}

	public NEG_GUI_M003(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for NEG_GUI_M003 ..... ",
						1);
        //Add a new user
		usermap= new TreeMap<String, String>();
		usermap.put("Name *", "NEWUSER");
		usermap.put("Login ID *", "newuser");
		usermap.put("Password *", "newuser@123");
		usermap.put("Confirm Password *", "newuser@123");
		Accounts.accessAccounts().registerUser(usermap, 1);
		Browser.getBrowserInstance().delay(10);
		//Validating the input blank fields.
		
		//Again Registering the user with same name.
		//
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Add User");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if(usermap.keySet().contains("Name *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Name *", "Edit", usermap.get("Name *"),"Forward");
		}
		if(usermap.keySet().contains("Login ID *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Login ID *", "Edit", usermap.get("Login ID *"),"Forward");
		}
		if(usermap.keySet().contains("Password *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Password *", "Edit", usermap.get("Password *"),"Forward");
		}
		if(usermap.keySet().contains("Confirm Password *")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Confirm Password *", "Edit", usermap.get("Confirm Password *"),"Forward");
		}
		if(usermap.keySet().contains("Email")){
			WebUtility.accessWebUtility().editFormElementForLabel(webelementpop, "Email", "Edit", usermap.get("Email"),"Forward");
		}
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop, "registerUser");
		//
		String s=SuiteUtility.accessSuiteUtility().getToasterMessage();
		int flag=0;
		if(s.contains("username:A user with that username already exists")){
			flag+=1;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Negative ] : Baton shows error message if user try to register the user with same name"
						 + " .. ", 1, "EQ",flag, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for NEG_GUI_M003 ..... ",
						1);
		String [] account2={usermap.get("Name *")};
		Accounts.accessAccounts().deleteAccounts(account2,"Users", 1);

	}

}
