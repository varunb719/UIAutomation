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

public class POS_GUI_F254 {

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
		attributeMap.put("SCENARIO", "<Verify that Copy Alert as is working fine for Alerts for all testplan.>"
				+ "Verify that User Can  Add Http Alerts Also in Test Plan Alerts");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F254, POS_GUI_F122");
		attributeMap.put("SVN_REVISION", "65010");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F254 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F254.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create a alert. */
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","NewTemplate_254");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		Browser.getBrowserInstance().delay(10);
		/**  Copy a Alert. */
		Alerts.accessAlerts().copyAlert(page, "NewTemplate_254", "Copy_NewTemplate_254", "OK");
		Browser.getBrowserInstance().delay(10);
		/**  Delete First Alert. */
		List<String> deleteAlert = new ArrayList<String>();
		deleteAlert.add("NewTemplate_254");
		Alerts.accessAlerts().deleteAlert(deleteAlert, "OK");
		Browser.getBrowserInstance().delay(10);
		/**  Edit Second alert. */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String batonPort = SuiteUtility.accessSuiteUtility().getBatonPort();
		String Alert = "Copy_NewTemplate_254";
		HashMap<String,String> alertInfo2 = new HashMap<String,String>();
		alertInfo2.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo2.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo2.put("Send an HTTP Message","ON,http://" + Localchecker + ":8088");
		alertInfo2.put("Send this alert for tasks scheduled by","All Users");
		Alerts.accessAlerts().editAlert(Alert, alertInfo2);
		/** Get mail count*/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		Browser.getBrowserInstance().delay(15);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/Animax/TEST-Mystery.MXF");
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
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail : " + data.get("Subject"),1);
			if(data.get("Subject").trim().contains("Task is Completed"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			}catch(Exception e){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
				
			}
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			TLM.accessTLM().addReport("[REPORT | Testcase] : HTTP Data : " + http,1);
			if(http.get("eventName").equals("Task is Completed") && http.get("title").equals("TEST-Mystery.MXF")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. HTTP : ",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved. HTTP : ",1,"EQ",0, 1);
		}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			TLM.accessTLM().addReport("[REPORT | Testcase] : TCP Data : " + tcp,1);
			if(tcp.get("eventName").equals("Task is Completed") && tcp.get("title").equals("TEST-Mystery.MXF")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. TCP : ",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved. TCP : ",1,"EQ",0, 1);
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			TLM.accessTLM().addReport("[REPORT | Testcase] : UDP Data : " + udp,1);
			if(udp.get("eventName").equals("Task is Completed") && udp.get("title").equals("TEST-Mystery.MXF")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. UDP : ",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved. UDP : ",1,"EQ",0, 1);
		}
		
		
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F254.", 1);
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
