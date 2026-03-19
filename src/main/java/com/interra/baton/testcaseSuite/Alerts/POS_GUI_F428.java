package com.interra.baton.testcaseSuite.Alerts;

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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F428 {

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
		attributeMap.put("SCENARIO", "<Verify that user is not able to get testplan alert for files scheduled"
				        + " through main testplan and if alert is created for version testplan>");
		attributeMap.put("JIRA_ID", "BTN-21076");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F428");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_F428 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F428.",1);
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		//  Create test plan versions
		Testplan.accessTestplan().copyTestplan("Material eXchange Format (MXF) Test Plan", "My_Testplan", "OK");	
		Testplan.accessTestplan().createTestplanVersion("My_Testplan", "Ver1");
		//Create alert with test plan
		String Testplanpage = "Test Plan Alerts";
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,String> http=new HashMap<String,String>();
		HashMap<String,String> http2=new HashMap<String,String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String,String> alertInfo1 = new HashMap<String,String>();
		HashMap<String,String>  data=new HashMap<String,String>();
		alertInfo1.put("Name","TestAlert");
		alertInfo1.put("Test Plan","My_Testplan:1");
		alertInfo1.put("When","Task is Completed");
		alertInfo1.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo1.put("Using Template","New Template");
		alertInfo1.put("Send a TCP Message","ON,"+ Localchecker + ",1729");
		alertInfo1.put("Send a UDP Message","ON,"+ Localchecker + ",1234");
		alertInfo1.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo1.put("Send this alert for tasks scheduled by","Current User");
		Alerts.accessAlerts().addAlerts(Testplanpage, alertInfo1);
		NetworkServices.accessNetworkSer().ClearEMailQueue();
 		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
 		/********************************************************************************************************************************/	
		/* Validate for testplan without alerts*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+"/Baton Regression/Oliver_Data/Data2/LargeStreams/MXF/VMMA/test bvg anne1.mxf", "My_Testplan","Immediate");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(10);
		/******** Validate for testplan without alerts*/
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			TLM.accessTLM().addReport("[REPORT | Testcase] :No HTTP alert receieved for file without HTTP action.",1,"EQ",http.isEmpty() ? 1:0, 1);
					
			data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
			TLM.accessTLM().addReport("[REPORT | Testcase] :No mail alert receieved for file without email action.",1,"EQ",data==null ? 1:0, 1);
		}
		catch (Exception e) {}
		/********************************************************************************************************************************/	
 	    // Schedule file with version of testplan having alerts
		Folders.accessFolders().scheduleTaskWithVersion(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+"/Baton Regression/Oliver_Data/Data2/LargeStreams/MXF/VMMA/ANYSTREAM ZVRAYMON test.mxf", "My_Testplan","Immediate","1");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(10);
		// Validate alert is received
		try {
			http2 = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP"); 
			TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",http2.get("eventName").equals("Task is Completed")
					&& http2.get("title").equals("ANYSTREAM ZVRAYMON test.mxf") ? 1 : 0, 1);
		}
		catch(Exception e) {}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F428.", 1);
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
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
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("My_Testplan");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
	}
	



