package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F052 {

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
		attributeMap.put("SCENARIO", "<To verify that alert created by USER should not work for ADMINISTRATOR/PLANNER.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F052");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F052 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F052.",1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert52");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/** Schedule a file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf","Material eXchange Format (MXF) Test Plan","null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			if(data.get("Subject").trim().equals("Task is Completed"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is not correct.",1);
			}catch(Exception error){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct. Exception : " + error.toString(),1);
				}
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/** Schedule a file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf","Material eXchange Format (MXF) Test Plan","null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data != null)
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by user should not work for Admin.",1,"EQ",0, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by user should not work for Admin.",1,"EQ",1, 1);
		/** Log in with user. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/** Schedule a file. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf","Material eXchange Format (MXF) Test Plan","null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data != null)
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by user should not work for Planner.",1,"EQ",0, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by user should not work for Planner.",1,"EQ",1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F052.", 1);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Delete Task. */
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		
	}

}
