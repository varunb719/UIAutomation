package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class VR_F_0090 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;
	int HTTP ;
	int TCP ;
	int UDP ;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton send an appropriate alert when the result of "
				+ "any task is modified in Baton from other user.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0090");
		attributeMap.put("SVN_REVISION","73043");
		attributeMap.put("Edition", "NotStandard");
	}
	public VR_F_0090 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase(){
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0090.",	1);	
	/** Get mail details. */
	HashMap<String, String> data = new HashMap<String, String>();
	HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
	/**  Clean mail in queue.  */
	NetworkServices.accessNetworkSer().ClearEMailQueue();
	/**  Initialize Listener.  */
	this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
	this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
	this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
	/**  Create Alert.  */
	String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
	String page = "Task Alerts";
	HashMap<String,String> alertInfo = new HashMap<String,String>();
	alertInfo.put("Name","Alert734");
	alertInfo.put("When","Task result is updated");
	alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
	alertInfo.put("Using Template","New Template");
	alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
	alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
	alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
	alertInfo.put("Send this alert for tasks scheduled by","All Users");
	// Create new alert.
	Alerts.accessAlerts().addAlerts(page, alertInfo);
	/**
	 * Create a new user with admin rights.
	 */
	usermap= new TreeMap<String, String>();
	usermap.put("Name *", "AdminUser0090");
	usermap.put("Login ID *", "AdminUser0090");
	usermap.put("Password *", "AdminUser0090");
	usermap.put("Confirm Password *", "AdminUser0090");
	Accounts.accessAccounts().registerUser(usermap, 1);
	/** Edit user property. */
	HashMap <String, String> LoginID = new HashMap <String, String>();
	LoginID.put("Login ID", "AdminUser0090");
	HashMap <String, String> Roles = new HashMap <String, String>();
	Roles.put("Baton Viewer", "yes");
	Roles.put("System Administrator", "yes");
	Roles.put("Test Plans Manager", "yes");
	Roles.put("User", "yes");
	HashMap <String, HashMap <String, String>> data1 = new HashMap <String, HashMap <String, String>>();
	data1.put("Roles", Roles);
	data1.put("Login ID", LoginID);
	Accounts.accessAccounts().editUserAccount(data1, "Save");
	Navigator.navigateTo("TASKS");
	/** Schedule a file. **/
	AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	Vector verifyFileParams = new Vector();
	verifyFileParams.addElement("Global Test Plan");
	verifyFileParams.addElement("");
	verifyFileParams.addElement("High");
	verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()	+ "/MXFStreams/10 minutes.mxf");	
	/*******************************************************************/
	try {
		AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
	/** Wait for task finished.**/
	MonitorTask.accessMonitorTask().waitForTaskFinished();
	/** Logout and login with created user. **/
	Home.accessHome().batonLogout(1);
	Browser.getBrowserInstance().delay(2);
	Home.accessHome().batonLogin("AdminUser0090","AdminUser0090",1);
	Browser.getBrowserInstance().delay(2);
	/** Get mail count*/
	int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
	/** Open file in VR. **/
	Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
	/** Starting Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
	VerificationReport.accessVerificationReport().ignoreActions("All Errors");
	/** Finishing Review in VR. **/
	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
	/** Close VR. **/
	VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	/**  Get data from Mail.  */
	Browser.getBrowserInstance().delay(5);
	data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
	try{
	if(data.get("Subject").trim().equals("Task result is updated"))
		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
	else
		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
	}catch(Exception e){
		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is not correct. Reason : " + data,1,"EQ",0, 1);
	}
	/**  Get data from HTTP.  */
	HashMap<String,String> http = new HashMap<String,String>();
	HashMap<String,String> tcp = new HashMap<String,String>();
	HashMap<String,String> udp = new HashMap<String,String>();
	try {
		http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
		if(http.get("eventName").equals("Task result is updated")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
		}
	} catch (Exception e) {
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
	}
	/**  Get data from TCP.  */
	try {
		tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
		if(tcp.get("eventName").equals("Task result is updated")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
		}
	} catch (Exception e) {
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
		
	}
	/**  Get data from UDP.  */
	try {
		udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
		if(udp.get("eventName").equals("Task result is updated")){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
		}else{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
		}
	} catch (Exception e) {
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
	}
	
	}

	
	

	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0090",1); 
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Logout and login with Admin. **/
		Home.accessHome().batonLogout(2);
		Browser.getBrowserInstance().delay(2);
		Home.accessHome().batonLogin("admin","admin",1);
		Browser.getBrowserInstance().delay(2);
		/** Navigate to Search under Tasks. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		/**
		 * Delete the created user.
		 */
		Home.accessHome().batonLogout(1);
		/** Login */
		Home.accessHome().batonLogin("admin","admin",1);
		String[] account = { usermap.get("Name *") };
		Accounts.accessAccounts().deleteAccounts(account, "Users", 1);
     }
	  
}

