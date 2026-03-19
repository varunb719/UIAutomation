package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F374 {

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
		attributeMap.put("SCENARIO", "<Verify that a new event Required Review Finished is added in Task Alert and is working fine.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F374,POS_GUI_F380");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F374 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F374.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**Import test plan**/
		try {
			Testplan.accessTestplan().RemoveAndImportTestPlan("Review_Required_TestPlan");
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		/**  Create Alert.  */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","POS_GUI_F374");
		alertInfo.put("When","Required review for task is finished");
		alertInfo.put("Test Plan","Review_Required_TestPlan");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by","Current User");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Review_Required_TestPlan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(3);
		 /**Click on OK Button on popup.**/
		 Browser.getBrowserInstance().delay(5);
		 WebElement confirmPopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		 if(confirmPopup != null) {
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirm Popup appears. ", 1);
			 /**Click on OK on popup.**/
			 for(WebElement elem : ElementParser.accessParser().getListOfElements("input", confirmPopup)) {
				 if(null != elem.getAttribute("type") && elem.getAttribute("type").contains("button") && elem.getAttribute("value").equals("OK")) {
					 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on OK Button on popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
					 Browser.getBrowserInstance().delay(2);
					 break;
				 }
			 }
			 Browser.getBrowserInstance().delay(2);
		 } else {
			 TLM.accessTLM().addReport("[REPORT | executeTestcase] : Confirm popup does not appear. ", 1);
		 }
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**  Get data from Mail.  */
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] Mail Data : " +data,1);
			if(data.get("Subject").trim().equals("Required review for task is finished"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			if(data.get("Attachment(s)").contains("10 minutes"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){
			
		}
		/**  Get data from HTTP.  */
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.get("eventName").equals("Required review for task is finished")){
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
			if(tcp.get("eventName").equals("Required review for task is finished")){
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
			if(udp.get("eventName").equals("Required review for task is finished")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/** Clean the alert resources.  **/
		/**  Kill processes.  */
		//SuiteUtility.accessSuiteUtility().killPythonProcess();
//		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
//		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
//		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/** Log in with other user**/
		Browser.getBrowserInstance().delay(5);
		/**  Get data from Mail.  */
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams.clear();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Open VR. **/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		Browser.getBrowserInstance().delay(5);
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		Browser.getBrowserInstance().delay(5);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] Mail Data : " +data,1);
			if(data == null)
				TLM.accessTLM().addReport("[REPORT | Testcase] : Mail not generated.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Mail not generated.",1,"EQ",0, 1);
			}catch(Exception e){ }
		/**  Get data from HTTP.  */
		http = new HashMap<String,String>();
		tcp = new HashMap<String,String>();
		udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http != null){
				TLM.accessTLM().addReport("[REPORT | Testcase] : HTTP not generated.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : HTTP not generated.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from TCP.  */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if(tcp != null){
				TLM.accessTLM().addReport("[REPORT | Testcase] : TCP not generated.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : TCP not generated.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp != null){
				TLM.accessTLM().addReport("[REPORT | Testcase] : UDP not generated.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : UDP not generated.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F374.", 1);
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
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Review_Required_TestPlan", null);
		
		
	}

}
