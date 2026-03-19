package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F253 {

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
		attributeMap.put("SCENARIO", "<Verify that Copy Alert as is working fine for Alerts for all tasks.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F253");
		attributeMap.put("SVN_REVISION", "65010");
	}

	public POS_GUI_F253 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F253.", 1);
		/** Get mail details. */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create a alert. */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert_253");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/**  Copy a Alert. */
		Alerts.accessAlerts().copyAlert(page, "Alert_253", "Copy_Alert_253", "OK");
		/**  Delete First Alert. */
		List<String> deleteAlert = new ArrayList<String>();
		deleteAlert.add("Alert_253");
		Alerts.accessAlerts().deleteAlert(deleteAlert, "OK");
		/**  Edit Second alert. */
		HashMap<String,String> alertInfo2 = new HashMap<String,String>();
		alertInfo2.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo2.put("Using Template","Detailed Alert E-mail");
		Alerts.accessAlerts().editAlert("Copy_Alert_253", alertInfo2);
		/** Get mail count*/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/Animax/TEST-ANIMAX.MXF");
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
		try{
			if(data.get("Subject").trim().contains("Task alert with report details"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			} catch(Exception e){
				
			}
		
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			
			if(http.get("eventName").equals("Task is Completed")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			
			if(tcp.get("eventName").equals("Task is Completed")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			
			if(udp.get("eventName").equals("Task is Completed")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F253.", 1);
		/**  Delete Task. */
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
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		
	}

}
