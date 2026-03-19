package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_F519 {
	public HashMap<String, String> attributeMap;

	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;
	String classData;
	String newClass;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that in case of Email alerts  - This action performed by *username..."
                                       + "should always come in in the Mail body where the username signifies the user that created"
                                        + " That particular Alert.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F519");
		attributeMap.put("SVN_REVISION", "1");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F519 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * Author : Garima *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F519.", 1);
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Get Mail Detail.", 1);
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create Task Alert.  */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert519");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get count of mails. */
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
        /** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MP3/Err_Omkara.mp3");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		Alerts.accessAlerts().gotoAlertsPage();
		WebElement e = CommonUtility.getElement("CREATED_BY_HEADER");
		System.out.println(e.getAttribute("class"));		
		if(e.isDisplayed()){
			classData = e.getAttribute("class");	
			if(classData.contains("dgrid-column")){
				int i = classData.indexOf("dgrid-column");
				System.out.println(i);
				newClass =classData.substring(i, i+14);
				this.objBrowser.objTLM.addReport("'Created By' Column exist ", 1, "EQ",1,1);
			}
			else{
				this.objBrowser.objTLM.addReport("'Created By' Column exist ", 1, "EQ",0,1);
			}
			
		}
		//Alerts.accessAlerts().getHeaderNameInAlert("Created By");
		Alerts.accessAlerts().getElementFromAlertPage(newClass);
		
		/**  Get data from Mail.  */
		
		
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		TLM.accessTLM().addReport("Data in mail is : " + data, 1);
		int flg;
		if (data.get("Message") != null) {
			TLM.accessTLM().addReport("DAta in message is : " + data.get("Message"), 1);
			if(data.get("Message").contains("This action performed by")){
				flg = 1;
			}
			else{
				flg =0;
			}
			TLM.accessTLM().addReport(
				"[ REPORT | POS_GUI_F519 ] :   ... ",
				1, "EQ",
				flg,
				1);
		}
		else {
			TLM.accessTLM().addReport(
					"[ REPORT | POS_GUI_F519 ] : Mail Body is blank   ... ",1, "EQ",0,	1);
		}
	
		
		
		
		
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F519.", 1);
		ArrayList<String> list1 = new ArrayList<String>();
        list1.add("Alert519");
		Alerts.accessAlerts().deleteAlert(list1, "OK");
		
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		
		
		
	}


}
