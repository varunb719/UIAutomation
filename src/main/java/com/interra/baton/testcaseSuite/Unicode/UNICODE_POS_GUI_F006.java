package com.interra.baton.testcaseSuite.Unicode;

import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_F006 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that alerts feature is working fine when the alert event is "
				+ "Task is Aborted when stream name is in unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_F006");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_F006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_F006.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Clean mail in queue. */
		 NetworkServices.accessNetworkSer().ClearEMailQueue();
		/** Initialize Listener. */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/** Create Alert. */
		String page = "Task Alerts";
		HashMap<String, String> alertInfo = new HashMap<String, String>();
		alertInfo.put("Name", "Task_Abort");
		alertInfo.put("When", "Task is Aborted");
		alertInfo.put("Send an E-mail alert", "ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template", "New Template");
		alertInfo.put("Send a TCP Message", "ON," + SuiteUtility.accessSuiteUtility().getSystemIP()+ ",1729");
		alertInfo.put("Send a UDP Message", "ON," + SuiteUtility.accessSuiteUtility().getSystemIP() + ",1234");
		alertInfo.put("Send an HTTP Message", "ON,http://" + SuiteUtility.accessSuiteUtility().getSystemIP() + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by", "All Users");
		// Create new alert.
		 Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get mail count */
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/** Schedule a file. */
		/**  Schedule file. **/
//		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/UniCodeStreams/ÚªÝªÔªãª«§-D.ts.mxf";
		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/UniCodeStreams/ÚªÝªÔªãª«§-D.ts.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 
//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/TestStreams/UniCodeStreams/ÚªÝªÔªãª«§-D.ts.mxf","Global Test Plan With all check enable","null");
		/** Wait for completion of file. */
		Browser.getBrowserInstance().delay(5);
    	 MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		/** Get data from Mail. */
		Browser.getBrowserInstance().delay(20);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
//		System.out.println(data);
		try{
			
		if (data.get("Subject").trim().equals("Task is Aborted"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 1, 1);
		    else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 0, 1);
		
		if (data.get("Attachment(s)").contains("ÚªÝªÔªãª«§-D") || data.get("Attachment(s)").contains("ÚªÝªÔªãª«§"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.", 1, "EQ", 1, 1);
		    else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.", 1, "EQ", 0, 1);
		}
		catch (Exception e) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Mail found on server" + e.getMessage() ,1,"EQ",0, 1);
			}

		/** Get data from HTTP. */
		HashMap<String, String> http = new HashMap<String, String>();
		HashMap<String, String> tcp = new HashMap<String, String>();
		HashMap<String, String> udp = new HashMap<String, String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if (http.get("eventName").equals("Task is Aborted")) {
				TLM.accessTLM().addReport(
						"[REPORT | Testcase] : Correct HTTP alert with correct Event name is recieved.", 1, "EQ", 1, 1);
			} 
			else {
				TLM.accessTLM().addReport(
						"[REPORT | Testcase] : Correct HTTP alert with correct Event name is recieved.", 1, "EQ", 0, 1);
			}
			if (http.get("title").equals("ÚªÝªÔªãª«§-D.ts.mxf")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Title received in Alert", 1, "EQ", 1, 1);
			} 
			else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Title received in Alert", 1, "EQ", 0, 1);
			}
		} 
		catch (Exception e) {
			TLM.accessTLM().addReport(
					"[REPORT | Testcase] : Correct HTTP alert is recieved. Reason : " + e.getMessage(), 1, "EQ", 0, 1);
		}
		/** Get data from TCP. */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if (tcp.get("eventName").equals("Task is Aborted")) {
				TLM.accessTLM().addReport(
						"[REPORT | Testcase] : Correct tcp alert with correct Event name is recieved.", 1, "EQ", 1, 1);
			}
			else {
				TLM.accessTLM().addReport(
						"[REPORT | Testcase] : Correct tcp alert with correct Event name is recieved.", 1, "EQ", 0, 1);
			}
			if (tcp.get("title").equals("ÚªÝªÔªãª«§-D.ts.mxf")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Title received in Alert", 1, "EQ", 1, 1);
			} 
			else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Title received in Alert", 1, "EQ", 0, 1);
			}
		} 
		catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct tcp alert is recieved. Reason : " + e.getMessage(),
					1, "EQ", 0, 1);
		}
		/** Get data from UDP. */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if (udp.get("eventName").equals("Task is Aborted")) {
				TLM.accessTLM().addReport(
						"[REPORT | Testcase] : Correct udp alert with correct Event name is recieved.", 1, "EQ", 1, 1);
			} 
			else {
				  TLM.accessTLM().addReport(
						"[REPORT | Testcase] : Correct udp alert with correct Event name is recieved.", 1, "EQ", 0, 1);
			}
			if (udp.get("title").equals("ÚªÝªÔªãª«§-D.ts.mxf")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Title received in Alert", 1, "EQ", 1, 1);
			} 
			else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Title received in Alert", 1, "EQ", 0, 1);
			}
		} 
		catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct udp alert is recieved. Reason : " + e.getMessage(),
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_F006.",
				1);
		/** Kill processes. */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		SuiteUtility.accessSuiteUtility().deleteAllAlertApi();
//		/** Delete Alerts. */
//		try {
//			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
//		} catch (Exception e) {
//			e.printStackTrace();
//		}

	}

}
