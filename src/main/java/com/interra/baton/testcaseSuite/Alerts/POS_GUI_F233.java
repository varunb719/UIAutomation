package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F233 {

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
		attributeMap.put("SCENARIO", "<Verify that Baton shows alert event, task result and task status in the "
				+ "subject of Alert e- mail for normal alert.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F233");
		attributeMap.put("SVN_REVISION", "66094");
	}

	public POS_GUI_F233 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F233.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Create new Email alert template. */
		Browser.getBrowserInstance().delay(3);
		Alerts.accessAlerts().addEmailAlertTemplate("Template233");
		List<String> Subject = new ArrayList<String>();
		Subject.add("event");
		Subject.add("result");
		Subject.add("status");
		List<String> Description = new ArrayList<String>();
		Description.add("This is New Template Description.");
		List<String> Template = new ArrayList<String>();
		Template.add("Baton Default Report");
		List<String> Attachments = new ArrayList<String>();
		Attachments.add("PDF");
		Attachments.add("XLS");
		Attachments.add("BVR");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Description", Description);
		data1.put("Report Template", Template);
		data1.put("Attachments", Attachments);
        Alerts.accessAlerts().editEmailAlertTemplate("Template233",data1);
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert_233");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Template233");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get mail count*/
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
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		//TODO Check output then use as validation.
		if(data.get("Subject").trim().contains("Finished"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F233.", 1);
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
		/** Delete Email Alert Template. */
		List<String> array = new ArrayList<String>();
		array.add("Template233");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		
		
		
	}

}
