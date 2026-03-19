package com.interra.baton.testcaseSuite.Alerts;


import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F427 {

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
		attributeMap.put("SCENARIO", "<Verify that user is able to get Testplan alert created for each version testplan>");
		attributeMap.put("JIRA_ID", "BTN-21076");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F427, POS_GUI_F425");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_F427 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F427.",1);
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		//  Create test plan versions
		TestplanNew.accessTestplanNew().copyTestplan("Material eXchange Format (MXF) Test Plan", "My_Testplan", "OK");
		//Testplan.accessTestplan().copyTestplan("Material eXchange Format (MXF) Test Plan", "My_Testplan", "OK");	
		Testplan.accessTestplan().createTestplanVersion("My_Testplan", "Ver1");
		Testplan.accessTestplan().createTestplanVersion("My_Testplan", "Ver2");
		// Create alerts for each version
		String Testplanpage = "Test Plan Alerts";
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String,String> alertInfo1 = new HashMap<String,String>();
		HashMap<String,String> alertInfo2=new HashMap<String,String>();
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
		alertInfo2.put("Name","TestAlert2");
		alertInfo2.put("Test Plan","My_Testplan:2");
		alertInfo2.put("When","File is verified with Errors");
		alertInfo2.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo2.put("Using Template","New Template");
		alertInfo2.put("Send a TCP Message","ON,"+ Localchecker + ",1729");
		alertInfo2.put("Send a UDP Message","ON,"+ Localchecker + ",1234");
		alertInfo2.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo2.put("Send this alert for tasks scheduled by","Current User");
		Alerts.accessAlerts().addAlerts(Testplanpage, alertInfo1);
		Alerts.accessAlerts().addAlerts(Testplanpage, alertInfo2);
		
		/* Validation for alert1 */
 		NetworkServices.accessNetworkSer().ClearEMailQueue();
 		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
 		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("My_Testplan");
		verifyFileParams.addElement("1");
		verifyFileParams.addElement("Immediate");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+"/Baton Regression/Oliver_Data/Data2/LargeStreams/MXF/VMMA/test bvg anne1.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
         MonitorTask.accessMonitorTask().waitForTaskFinished();
         Browser.getBrowserInstance().delay(10);
 		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail for alert1 is correct.",1,"EQ",data.get("Subject").trim().equals("Task is Completed") ? 1 : 0, 1);
			}catch(Exception e){}
		/* Validation for alert2 */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
 		int Count1 = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
 		Vector verifyFileParams2 = new Vector();
 		verifyFileParams2.addElement("My_Testplan");
 		verifyFileParams2.addElement("2");
 		verifyFileParams2.addElement("Immediate");
 		verifyFileParams2.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() 
				+"/Baton Regression/Oliver_Data/Data2/LargeStreams/MXF/VMMA/ANYSTREAM ZVRAYMON test.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
        MonitorTask.accessMonitorTask().waitForTaskFinished();
        Browser.getBrowserInstance().delay(10);
        /**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count1);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail for alert2 is correct.",1,"EQ",
					data.get("Subject").trim().equals("File is verified with Errors") ? 1 : 0 , 1);
			}catch(Exception e){}
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F427.", 1);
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
		/** Delete testplan.  */
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("My_Testplan");
		}
		catch(Exception e){
			e.printStackTrace();}
		}

    }



