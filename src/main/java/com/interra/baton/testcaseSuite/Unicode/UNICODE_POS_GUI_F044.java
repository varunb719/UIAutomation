package com.interra.baton.testcaseSuite.Unicode;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_F044 {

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
		attributeMap.put("SCENARIO", "<Verify that alerts feature is working fine when the alert event is //File is verified without Problems//  when stream name is in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_F044");
		attributeMap.put("SVN_REVISION", "70947");
	}

	public UNICODE_POS_GUI_F044 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_F044.",1);
		
				
		/** Get mail details. */
//		HashMap<String, String> data = new HashMap<String, String>();
//		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
//		/**  Clean mail in queue.  */
//		NetworkServices.accessNetworkSer().ClearEMailQueue();
//		/**  Initialize Listener.  */
//		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
//		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
//		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
//		/**  Create Alert.  */
//		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
//		String page = "Task Alerts";
//		HashMap<String,String> alertInfo = new HashMap<String,String>();
//		alertInfo.put("Name","Alert44");
//		alertInfo.put("When","File is verified without Problems");
//		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
//		alertInfo.put("Using Template","New Template");
//		alertInfo.put("Send a TCP Message","ON," + SuiteUtility.accessSuiteUtility().getSystemIP() + ",1729");
//		alertInfo.put("Send a UDP Message","ON," + SuiteUtility.accessSuiteUtility().getSystemIP() + ",1234");
//		alertInfo.put("Send an HTTP Message","ON,http://" + SuiteUtility.accessSuiteUtility().getSystemIP() + ":" + "8088");
//		alertInfo.put("Send this alert for tasks scheduled by","All Users");
//		// Create new alert.
//		Alerts.accessAlerts().addAlerts(page, alertInfo);
//		/** Get mail count*/
//		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
//		/**  Schedule a file.  */
////		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
////				+ "/BatonDump/TestStreams/UniCodeMP3/¥«¹«§A.ts" ,"Audio Test Plan","null");
//		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
//				+ "/BatonDump/TestStreams/UniCodeMP3/¥«¹«§A.ts" ,"Audio Test Plan","null");
//		/**  Wait for completion of file.  */
//		Browser.getBrowserInstance().delay(4);
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
//		/**  Get data from Mail.  */
//		Browser.getBrowserInstance().delay(20);
//		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
//		if(data.get("Subject").trim().equals("File is verified without Problems"))
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
//		else
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
//		if(data.get("Attachment(s)").contains("¥«¹«§A") || data.get("Attachment(s)").contains("Â¥Â«Â¹Â«Â§A"))
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
//		else
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
//		
//		/**  Get data from HTTP.  */
//		HashMap<String,String> http = new HashMap<String,String>();
//		HashMap<String,String> tcp = new HashMap<String,String>();
//		HashMap<String,String> udp = new HashMap<String,String>();
//		try {
//			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
//			if(http.get("eventName").equals("File is verified without Problems") && http.get("title").equals("¥«¹«§A.ts")){
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
//			}else{
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
//			}
//		} catch (Exception e) {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
//		}
//		/**  Get data from TCP.  */
//		try {
//			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
//			if(tcp.get("eventName").equals("File is verified without Problems") && tcp.get("title").equals("¥«¹«§A.ts")){
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
//			}else{
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
//			}
//		} catch (Exception e) {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
//		}
//		/**  Get data from UDP.  */
//		try {
//			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
//			if(udp.get("eventName").equals("File is verified without Problems") && udp.get("title").equals("¥«¹«§A.ts")){
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
//			}else{
//				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
//			}
//		} catch (Exception e) {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
//		}
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for UNICODE_POS_GUI_F044.", 1);
		/**  Kill processes.  */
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
