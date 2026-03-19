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

public class POS_GUI_F167 {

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
		attributeMap.put("SCENARIO", "<check that all the alert are working for a custom created user if admin selects All users.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F167, POS_GUI_F164");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F167 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F167.", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Create first user. */
		TreeMap<String,String> User1 = new TreeMap<String, String>();
		User1.put("Name *", "newuser167");
		User1.put("Login ID *", "newuser167");
		User1.put("Password *", "newuser167");
		User1.put("Confirm Password *", "newuser167");
		Accounts.accessAccounts().registerUser(User1, 1);
		HashMap <String, String> LoginID = new HashMap <String, String>();
		LoginID.put("Login ID", "newuser167");
		HashMap <String, String> Roles = new HashMap <String, String>();
		Roles.put("Baton Viewer", "yes");
		Roles.put("Test Plans Manager", "yes");
		Roles.put("User", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Roles", Roles);
		data.put("Login ID", LoginID);
		Accounts.accessAccounts().editUserAccount(data, "Save");
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","EnableAlert");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		/** Create new alert. */
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get mail count*/
		HashMap<String, String> data1 = new HashMap<String, String>();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Err_Omkara.mp3","LXF Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data1 = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
		if(data1.get("Subject").trim().equals("Task is Completed"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){
			
		}
		/** Login with new user. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("newuser167","newuser167",1);
		/** Get mail count*/
		Count = 0;
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Err_Omkara.mp3","LXF Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data1 = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
		if(data1.get("Subject").trim().equals("Task is Completed"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){}
		/** Login with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		/** Get mail count*/
		Count = 0;
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Err_Omkara.mp3","LXF Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data1 = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
		if(data1.get("Subject").trim().equals("Task is Completed"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){}
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F167.", 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		String [] account={"newuser167"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
	}

}
