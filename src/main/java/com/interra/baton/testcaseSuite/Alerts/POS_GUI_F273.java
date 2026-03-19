package com.interra.baton.testcaseSuite.Alerts;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F273 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Now Alert Event name for Normal Alert is reported in z3.log>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F273");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_F273 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F273.",1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String,String> alertInfo2 = new HashMap<String,String>();
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		
		alertInfo2.put("Name","ALert15");
		alertInfo2.put("When","Task is Completed");
		alertInfo2.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo2.put("Using Template","New Template");
		alertInfo2.put("Send a TCP Message","ON," + Localchecker + ",1729");
		alertInfo2.put("Send a UDP Message","ON," + Localchecker + ",1234");
		alertInfo2.put("Send an HTTP Message","ON,http://" + Localchecker + ":" + "8088");
		alertInfo2.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts("Task Alerts", alertInfo2);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/AAC/GeneratedStreams/AACSSR22050/cow2.aac");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
			}
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Check in Z3 log.*/
		int flag = 0 ;
		File file1=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equalsIgnoreCase("win")){
			file1 = new File("C://Baton/checker_server//var//logs//cs.log" );
			}else{
				file1 = new File("/Applications/Baton/batonSites/VerificationManager/log/log_taskschedulerd.log" );
				}
		if(file1.isFile()){
			BufferedReader br = null;
			try {
				String sCurrentLine;
				br = new BufferedReader(new FileReader("C://Baton//checker_server//var//logs//cs.log" ));
				while ((sCurrentLine = br.readLine()) != null) {
					if(sCurrentLine.toString().contains("TaskCompleted") && sCurrentLine.toString().contains("cow2.aac")){
						flag= 1 ;
						break;
					}
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Alert event is displayed in Z3 log.",1,"EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F273.", 1);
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
	}

}
