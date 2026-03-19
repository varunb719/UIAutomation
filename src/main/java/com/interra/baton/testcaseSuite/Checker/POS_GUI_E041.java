package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E041 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Baton allows to change the project folder for user created account having admin rights.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E041");
		attributeMap.put("SVN_REVISION", "63741");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_E041(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E041.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Create new directory */	
		String newDir = "d:\\temp3";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/** Create user with Admin rights.*/
		TreeMap<String,String> usermap;
		usermap= new TreeMap<String, String>();
		usermap.put("Name *", "AdminUser");
		usermap.put("Login ID *", "AdminUser");
		usermap.put("Password *", "AdminUser");
		usermap.put("Confirm Password *", "AdminUser");
		Accounts.accessAccounts().registerUser(usermap, 1);
		/** Edit user property. */
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "AdminUser");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("System Administrator", "yes");
		Roles.put("Test Plans Manager", "yes");
		Roles.put("User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Roles);
		data.put("Login ID", LoginID);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		/** Logout */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("AdminUser","AdminUser",1);
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		int flag = 0;
		int result = 0;
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("TEST_FORM");
		WebElement web = elementparser2.getElementObj();
		for(WebElement elem:ElementParser.accessParser().getListOfElements("span", web)){
			if(flag == 1 && elem.getText().equals(newDir)){
				result = 1;
				break;
			}
			if(elem.getText().equals("Current Project Folder")){
				flag = 1;
			}
		}
		if(result == 1){
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",1, 1);
		}else{
			this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Current project folder reset to default project folder.", 1, "EQ",0, 1);
		}
		
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E041.", 1);
		/** Logout */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("admin","admin",1);
		String [] accountname = new String[]{"AdminUser"};
		Accounts.accessAccounts().deleteAccounts(accountname, "Users", 1);
		String newDir = "d:\\temp3";
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "Ok");
	}

}



