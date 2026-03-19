package com.interra.baton.testcaseSuite.Alerts;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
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

public class POS_GUI_F256 {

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
		attributeMap.put("SCENARIO", "<Verify that user can select different testplan for TestPlan Alerts.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F256 , POS_GUI_F274");
		attributeMap.put("SVN_REVISION", "65010");
	}

	public POS_GUI_F256 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F256.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/** Create New Email Alert Template and Edit it. */
		Alerts.accessAlerts().addEmailAlertTemplate("Template256");
		List<String> Subject = new ArrayList<String>();
		Subject.add("status");
		List<String> Template = new ArrayList<String>();
		Template.add("Detailed Report");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Report Template", Template);
        Alerts.accessAlerts().editEmailAlertTemplate("Template256",data1);
		/**  Create a alert. */
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","NewTemplate_256");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Template256");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get mail count*/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		Browser.getBrowserInstance().delay(10);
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
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		System.out.println(data.get("Subject"));
		try{
		if(data.get("Subject").trim().contains("Finished"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){}
		/** Check in Z3 log.*/
		int flag = 0 ;
		File file1=null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equalsIgnoreCase("win")){
			//file1 = new File("C:/Baton/api_server/log/log_taskschedulerd.log" );
			file1 = new File("C:\\Baton\\checker_server\\var\\logs\\cs.log" );
			
			}else{
				file1 = new File("/Applications/Baton/batonSites/VerificationManager/log/log_taskschedulerd.log" );
				}
		if(file1.isFile()){
			BufferedReader br = null;
			try {
				String sCurrentLine;
				br = new BufferedReader(new FileReader("C:\\\\Baton\\\\checker_server\\\\var\\\\logs\\\\cs.log" ));
				while ((sCurrentLine = br.readLine()) != null) {
					System.out.println(sCurrentLine);
					if(sCurrentLine.toString().contains("TaskCompleted")){
						flag= 1 ;
						break;
					}
				}
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Correct Alert event is displayed in Z3 log.",1,"EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F256.", 1);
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
	}

}
