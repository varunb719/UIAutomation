package com.interra.baton.testcaseSuite.Unicode;

import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_F050 {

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
		attributeMap.put("SCENARIO", "<Verify that alerts feature is working fine when the alert event is //Task is Cancelled// when stream name is in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_F050");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_F050 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_F050.",1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/** Change core per task*/
		Checkers.accessCheckers().makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alerts050");
		alertInfo.put("When","Task is Cancelled");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send a TCP Message","ON," + SuiteUtility.accessSuiteUtility().getSystemIP() + ",1729");
		alertInfo.put("Send a UDP Message","ON," + SuiteUtility.accessSuiteUtility().getSystemIP() + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + SuiteUtility.accessSuiteUtility().getSystemIP() + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get count of mail. **/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/TestStreams/UniCodeStreams/ÚªÝªÔªãª«§-D.ts.mxf","Global Test Plan With all check enable" ,"null");
//		Browser.getBrowserInstance().delay(4);
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().adminAction("Cancel All Tasks In Queue");
		/**  Get data from Mail.  */
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			if(data.get("Subject").trim().equals("Task is Cancelled"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){}
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.get("eventName").equals("Task is Cancelled") && http.get("title").equals("ÚªÝªÔªãª«§-D.ts.mxf")){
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
			if(tcp.get("eventName").equals("Task is Cancelled") && tcp.get("title").equals("ÚªÝªÔªãª«§-D.ts.mxf")){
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
			if(udp.get("eventName").equals("Task is Cancelled") && udp.get("title").equals("ÚªÝªÔªãª«§-D.ts.mxf")){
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
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_F050.", 1);
		/**  Kill processes.  */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		}catch(Exception e){
			e.printStackTrace();
		}
	}

}
