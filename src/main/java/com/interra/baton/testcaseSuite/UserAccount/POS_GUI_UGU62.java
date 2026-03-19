package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU62 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify deletion of alerts created by deleted user.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU62");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_UGU62(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU62.", 1);
		
		TreeMap<String,String>
  		firstuser = new TreeMap<String, String>(); 
		firstuser.put("Name *","user1");
		firstuser.put("Login ID *","user1");
		firstuser.put("Password *","user1");
		firstuser.put("Confirm Password *","user1");
		Accounts.accessAccounts().registerUser(firstuser, 1);
		
		Accounts.accessAccounts().clickOnUserLoginID("user1");
		HashMap <String, String> firstUserName = new HashMap <String, String>();
		HashMap <String, String> firstUserLoginID = new HashMap <String, String>();
		firstUserLoginID.put("Login ID", "user1");		
		firstUserName.put("Name", "user1");
		HashMap <String, String> firstUserEmail = new HashMap <String, String>();
		firstUserEmail.put("E-mail", "admin_rights2@abc.com");				
		HashMap <String, String> FirstUserRole = new HashMap <String, String>();
		FirstUserRole.put("User", "yes");
		FirstUserRole.put("Baton Viewer", "yes");
		FirstUserRole.put("Test Plans Manager", "yes");
		FirstUserRole.put("System Administrator", "yes");
		
		HashMap <String, HashMap <String, String>> FirstUserdata = new HashMap <String, HashMap <String, String>>();
		FirstUserdata.put("Name", firstUserName);
		FirstUserdata.put("E-mail", firstUserEmail);
		FirstUserdata.put("Login ID", firstUserLoginID);
		FirstUserdata.put("Roles", FirstUserRole);				
		Accounts.accessAccounts().editUserAccount(FirstUserdata, "Save");
		
		/* Register User2 */
		TreeMap<String,String>
  		seconduser = new TreeMap<String, String>(); 
		seconduser.put("Name *","user2");
		seconduser.put("Login ID *","user2");
		seconduser.put("Password *","user2");
		seconduser.put("Confirm Password *","user2");
		Accounts.accessAccounts().registerUser(seconduser, 1);
		
		Accounts.accessAccounts().clickOnUserLoginID("user2");
		HashMap <String, String> secondUserName = new HashMap <String, String>();
		HashMap <String, String> secondUserLoginID = new HashMap <String, String>();
		secondUserLoginID.put("Login ID", "user2");		
		secondUserName.put("Name", "user2");
		HashMap <String, String> secondUserEmail = new HashMap <String, String>();
		secondUserEmail.put("E-mail", "admin_rights1@abc.com");				
		HashMap <String, String> secondUserRole = new HashMap <String, String>();
		secondUserRole.put("User", "yes");
		secondUserRole.put("Baton Viewer", "yes");
		secondUserRole.put("Test Plans Manager", "yes");
		secondUserRole.put("System Administrator", "yes");
		
		HashMap <String, HashMap <String, String>> secondUserdata = new HashMap <String, HashMap <String, String>>();
		secondUserdata.put("Name", secondUserName);
		secondUserdata.put("E-mail", secondUserEmail);
		secondUserdata.put("Login ID", secondUserLoginID);
		secondUserdata.put("Roles", secondUserRole);				
		Accounts.accessAccounts().editUserAccount(secondUserdata, "Save");
		System.out.println("Registered both user");		
		
		
		/* 5.Now Logout and Login Using New User */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1", 1);
		
		/* Create  Task Alert */
		HashMap<String,String> taskalert = SuiteUtility.accessSuiteUtility().getMailDetails();
		System.out.println("Test : " +taskalert.get("User") );
		String page = "Task Alerts";
		HashMap<String,String> taskalertInfo = new HashMap<String,String>();
		taskalertInfo.put("Name","New1");
		taskalertInfo.put("When","Task is Completed");
		taskalertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + taskalert.get("User"));
	
		
		Alerts.accessAlerts().addAlerts(page, taskalertInfo);
		Browser.getBrowserInstance().delay(5);
		
		/* Create System alert */
		HashMap<String,String> systemalertmail = SuiteUtility.accessSuiteUtility().getMailDetails();
		System.out.println("Test : " +systemalertmail.get("User") );
		String systemAlert = "System Alerts";
		HashMap<String,String> systemalertInfo = new HashMap<String,String>();
		systemalertInfo.put("Name","New2");
		systemalertInfo.put("When","License issue is detected");
		systemalertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + systemalertmail.get("User"));
		
		Alerts.accessAlerts().addAlerts(systemAlert, systemalertInfo);
		Browser.getBrowserInstance().delay(5);
		
		/* 5.Now Logout and Login using user2 */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2", 1);
		
		/* Delete user1 account */
        String [] account = {"user1"};
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU62] : DELETE USER ACCOUNT",1);
		
		/* Validate task Alert is exist */
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Task Alert is deleted .. ",1,"EQ",
				Alerts.accessAlerts().isAlertExists("New1") ? 0 : 1, 1);
		/* Validate System Alert is exist */
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : System Alert is not deleted  .. ",1,"EQ",
				Alerts.accessAlerts().isAlertExists("New2") ? 1 : 0, 1);
		
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_UGU62.", 1);
		/* Logout from user2 and login using Admin */
		Home.accessHome().batonLogout(1);
		Browser.getBrowserInstance().delay(3);
		Home.accessHome().batonLogin("admin","admin", 1);
		/**  Delete Alerts.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
			}
		 String [] account = {"user2"};
			Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
			TLM.accessTLM().addReport("[UserAccount | Testcase - POS_GUI_UGU62] : DELETE USER ACCOUNT",1);
}
}
