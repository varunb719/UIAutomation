package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F054 {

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
		attributeMap.put("SCENARIO", "<To verify that alert created by ADMIN should not work for PLANNER/USER.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F054");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F054 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F054.",1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		/**  Clean mail in queue.  */
		RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create Alert.  */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","With_Errors");
		alertInfo.put("When","File is verified with Errors");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
        /** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data.get("Subject").trim().equals("File is verified with Errors"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		/** Log in with planner. */
		Browser.getBrowserInstance().delay(10);
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data != null)
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by ADMIN should not work for PLANNER.",1,"EQ",0, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by ADMIN should not work for PLANNER.",1,"EQ",1, 1);
		/** Log in with user. */
		Browser.getBrowserInstance().delay(10);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);

		RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data != null)
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by ADMIN should not work for USER.",1,"EQ",0, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : alert created by ADMIN should not work for USER.",1,"EQ",1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F054.", 1);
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
