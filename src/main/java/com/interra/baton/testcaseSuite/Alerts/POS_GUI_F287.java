package com.interra.baton.testcaseSuite.Alerts;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_F287 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	int HTTP ;
	int TCP ;
	int UDP ;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<verify working of email alert Result is Partial>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F287");
		attributeMap.put("SVN_REVISION", "69194");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_F287 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F287.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		/** Change core per task*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Initialize Listener.  */
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/**  Create new alert. */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert287");
		alertInfo.put("When","Result is Partial");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","New Template");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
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
		//  Updated code for Abort all task in progress while task is in progress-  failed this test case in some version - new method added- Garima
		SuiteUtility.accessSuiteUtility().checkAndAbortTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf");

//		Browser.getBrowserInstance().delay(5);
//		/**  Abort task.  */
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try{
//			AdminBaton.execute("Tasks.abortAllTasksInProgress", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
		/**  Get data from Mail.  */
		Browser.getBrowserInstance().delay(15);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
		if(data.get("Subject").trim().equals("Result is Partial"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		if(data.get("Attachment(s)").contains("HD056849"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Mail not received.",1,"EQ",0, 1);
		}
		
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F287.", 1);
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
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		/** Change core per task*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "2");
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	}

}
