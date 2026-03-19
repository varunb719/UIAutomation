package com.interra.baton.testcaseSuite.UserAccount;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU63 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the new owner of alerts created by deleted user where send to all user option is selected");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU63");
		
	}
	
	public POS_GUI_UGU63(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}


	public final void executeTestcase() {
		// TODO Auto-generated method stub		
		/*
		 * 1.)Login to baton using admin user 2.)move to setup>accounts>users page 
		 * 3.)create 2 users with admin rights say user1 and user2
		 *  4.)login with user1 and create some alerts with "send to all" option selected 5.)now logout and login with user2 
		 *  6.)delete user1 7.)Now check the alerts created by user1
		 */
//		createUserInGroup("user1" , "admin_rights");
//		createUserInGroup("user2", "admin_rights");	
		
		Accounts.accessAccounts().createUserInGroup("user1" , "admin_rights");
		Accounts.accessAccounts().createUserInGroup("user2" , "admin_rights");
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user1", "user1",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		System.out.println("Test : " +Values.get("User") );
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","New1");
		alertInfo.put("Test Plan","AllFormatTestPlan");
		alertInfo.put("When","File is verified with Warnings,Task is Started");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Short Notification Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user2", "user2",1);
		
		String [] account = {"user1"};
		
		/* Delete New Account */
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
		Boolean AlertExist = Alerts.accessAlerts().isAlertExists("New1");
		
		TLM.accessTLM().addReport("[UserAccount | POS_GUI_UGU63] | Alerts should be deleted ",1, "EQ", 0, (AlertExist==false)?0:1 );
	}

	public static void createUserInGroup(String user, String rights) {
		/* Register user  */
		String userName = user;
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", userName);
		map.put("Login ID *", userName);
		map.put("Password *", userName);		
		map.put("Confirm Password *",userName);		
		Accounts.accessAccounts().registerUser(map, 1);
				
		/* Give Admin rights to assign all roles */
		Accounts.accessAccounts().clickOnUserLoginID(userName);
		HashMap <String, String> Name = new HashMap <String, String>();
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", userName);		
		HashMap <String, String> Email = new HashMap <String, String>();
		Email.put("E-mail", "abc@abc.com");
		Name.put("Name", userName);		
		
		HashMap <String, String> Role = new HashMap <String, String>();
		Role.put("User", "yes");
		Role.put("Baton Viewer", "yes");
		if(rights.contains("admin_rights")) {
			Role.put("Test Plans Manager", "yes");
			Role.put("System Administrator", "yes");
		}
		
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Name", Name);
		data.put("E-mail", Email);
		data.put("Login ID", LoginID);
		data.put("Roles", Role);				
		Accounts.accessAccounts().editUserAccount(data, "Save");
		
		
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU75.",	1);
		
     }
	
}
