package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F277 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Now from 6.4 Option to add Email Id has been added while Registering new user.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F277, POS_GUI_F279, POS_GUI_F280");
		attributeMap.put("SVN_REVISION", "65010");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F277 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F277.", 1);
		/** Add new user without email ID.  */
		TreeMap<String,String> User1 = new TreeMap<String, String>();
		User1.put("Name *", "testuser1");
		User1.put("Login ID *", "testuser1");
		User1.put("Password *", "testuser1");
		User1.put("Confirm Password *", "testuser1");
		Accounts.accessAccounts().registerUser(User1, 1);
		/** Validate new user is created.*/
		Home.accessHome().batonLogout(1);
		/** Again login Baton with new created user */
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("testuser1","testuser1", 1);
		Browser.getBrowserInstance().delay(3);
		Accounts.accessAccounts().gotoAccountsPage();
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogout(1);
		/** Again login Baton with new created user */
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("admin","admin", 1);
		Browser.getBrowserInstance().delay(5);
		/** Add new user with email ID. */
		TreeMap<String,String> User2 = new TreeMap<String, String>();
		User2.put("Name *", "testuser");
		User2.put("Login ID *", "testuser");
		User2.put("Password *", "testuser");
		User2.put("Confirm Password *", "testuser");
		Accounts.accessAccounts().registerUser(User2, 1);
		/** Change email ID.  */
		HashMap <String, String> LoginID = new HashMap <String, String>();
		HashMap <String, String> Email = new HashMap <String, String>();
		LoginID.put("Login ID", "planner");
		Email.put("E-mail", "abc@gmail.com");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Login ID", LoginID);
		data.put("E-mail", Email);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		/** Validate it with toaster message.*/
		String msg = null;
		msg = SuiteUtility.accessSuiteUtility().getToasterMessage();
		
		System.out.println(msg);
	    if(msg.equals("User details updated successfully"))  //     E-mail template added successfully.    && User details have been saved successfully.
	    	TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) : ",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] :  (Toaster) : " + msg,1,"EQ",0, 1);
		
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F277.", 1);
		String [] account={"testuser1","testuser"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
	}

}
