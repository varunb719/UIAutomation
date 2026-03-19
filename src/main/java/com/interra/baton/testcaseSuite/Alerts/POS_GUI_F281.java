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

public class POS_GUI_F281 {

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
		attributeMap.put("SCENARIO", "<verify that Now Option to Send Email alert to Baton group has been added.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F281 , POS_GUI_F282");
		attributeMap.put("SVN_REVISION", "65230");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F281 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F281.", 1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Create first user. */
		TreeMap<String,String> User1 = new TreeMap<String, String>();
		User1.put("Name *", "testuser1");
		User1.put("Login ID *", "testuser1");
		User1.put("Password *", "testuser1");
		User1.put("Confirm Password *", "testuser1");
		Accounts.accessAccounts().registerUser(User1, 1);
		/** Create second user. */
		TreeMap<String,String> User2 = new TreeMap<String, String>();
		User2.put("Name *", "testuser");
		User2.put("Login ID *", "testuser");
		User2.put("Password *", "testuser");
		User2.put("Confirm Password *", "testuser");
		User2.put("Email", Values.get("User"));
		Accounts.accessAccounts().registerUser(User2, 1);
		/** Create a group. */
		TreeMap<String, String> map= new TreeMap<String, String>();
		map.put("Name *", "FirstGroup");
		Accounts.accessAccounts().registerGroup(map, 1);
		/** Edit Group. */
		HashMap <String, String> Group = new HashMap <String, String>();
		HashMap <String, String> AddUsers = new HashMap <String, String>();
		Group.put("Group", "FirstGroup");
		AddUsers.put("testuser", "yes");
		AddUsers.put("testuser1", "yes");
		HashMap <String, HashMap <String, String>> data = new HashMap <String, HashMap <String, String>>();
		data.put("Group", Group);
		data.put("AddUsers", AddUsers);
		Accounts.accessAccounts().editGroup(data, "Save");
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert281");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Select a group,FirstGroup");
		alertInfo.put("Using Template","New Template");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get mail count*/
		HashMap<String, String> data1 = new HashMap<String, String>();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("LXF Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Err_Omkara.mp3");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(10);
		/**  Get data from Mail.  */
		data1 = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		System.out.println(data1.get("Subject"));
		if(data1.get("Subject").trim().equals("Task is Completed"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F281.", 1);
		/**  Delete Alerts.*/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String [] account={"testuser1","testuser"};
		Accounts.accessAccounts().deleteAccounts(account,"Users", 1);
		String [] accountgroup ={"FirstGroup"};
		Accounts.accessAccounts().deleteAccounts(accountgroup,"Groups", 1);
		
	}

}
