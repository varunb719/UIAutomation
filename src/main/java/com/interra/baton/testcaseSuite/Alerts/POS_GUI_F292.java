package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F292 {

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
		attributeMap.put("SCENARIO", "<Verify working when all four checks are enabled "
				+ "result is partial, result is unknown, result is incomplete "
				+ "and task aborted and task is aborted manually and Result is Partial.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F292");
		attributeMap.put("SVN_REVISION", "65230");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_F292 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
	this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F292.", 1);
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
	alertInfo.put("Name","Alert292");
	alertInfo.put("When","Result is Incomplete,Result is Unknown,Result is Partial,Task is Aborted");
	alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
	alertInfo.put("Using Template","New Template");
	alertInfo.put("Send this alert for tasks scheduled by","All Users");
	Alerts.accessAlerts().addAlerts(page, alertInfo);
	
	int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
	/** Change core per task*/
	String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
	HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
	HashMap<String , String> checkerCore1 = new HashMap<String , String>();
	checkerCore1.put("Allocated Cores", "1");
	checkerCore1.put("Cores per Task", "1");
	checkerCoreMap.put(Localchecker,checkerCore1 );
	Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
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
	/**  Abort task.  */
	MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
	/**  Get data from Mail.  */
	Browser.getBrowserInstance().delay(5);
	data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
	try{
		TLM.accessTLM().addReport("[REPORT | Testcase] : Mail Subject : " + data.get("Subject"),1);
	if(data.get("Subject").trim().contains("Result is Partial") || data.get("Subject").trim().contains("Task is Aborted"))
		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
	else
		TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
	if(data.get("Attachment(s)").contains("HD056849"))
		TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",1, 1);
	else
		TLM.accessTLM().addReport("[REPORT | Testcase] : Attached file in Mail is correct.",1,"EQ",0, 1);
	}catch(Exception e){
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct mail alert is recieved. Reason : " + e.getMessage() ,1,"EQ",0, 1);
	}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F292.", 1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		/**  Kill processes.  */
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		/** Change core per task*/
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
	}

}
