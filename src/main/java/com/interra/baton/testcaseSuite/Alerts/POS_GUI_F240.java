package com.interra.baton.testcaseSuite.Alerts;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F240 {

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
		attributeMap.put("SCENARIO", "<Verify the Subject of Alert Email for an Alert in case of the following status of a task.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F240");
		attributeMap.put("SVN_REVISION", "65010");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F240 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F240.", 1);
		/** Get mail details. */
		

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Clean mail in queue.  */
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		/**  Create new Email alert template. */
		Browser.getBrowserInstance().delay(3);
		Alerts.accessAlerts().addEmailAlertTemplate("Template240");
		List<String> Subject = new ArrayList<String>();
		Subject.add("status");
		List<String> Template = new ArrayList<String>();
		Template.add("Baton Default Report");
		HashMap <String,List<String>> data1 = new HashMap<String,List<String>>();
		data1.put("Subject", Subject);
		data1.put("Report Template", Template);
        Alerts.accessAlerts().editEmailAlertTemplate("Template240",data1);
		/**  Create Alert.  */
		String page = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","NewTemplate_240");
		alertInfo.put("When","Task is Completed,Task is Cancelled");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Template240");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/** Get mail count*/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3","Audio Test Plan" ,"null");
		/**  Wait for completion of file.  */
		Browser.getBrowserInstance().delay(5);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Get data from Mail.  */
		Browser.getBrowserInstance().delay(5);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Mail Data : " + data.get("Subject"),1);
		if(data.get("Subject").trim().contains("Finished"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","Global Test Plan With all check enable" ,"null");
//		Browser.getBrowserInstance().delay(5);
//		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
//		try{
//			AdminBaton.execute("Tasks.abortAllTasksInProgress", new Vector());
//			}catch(Exception e){
//				e.printStackTrace();
//				}
//		Browser.getBrowserInstance().delay(5);
		

		HashMap<String, String> taskMap = new HashMap<>();
		String path = SuiteUtility.accessSuiteUtility().
				getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"TestStreams"+ File.separator+ "GXFStreams"+ File.separator+"Astral"+File.separator+ "HD056849.gxf";
		taskMap.put("media_file", path);
        taskMap.put("priority", "Normal");
        taskMap.put("test_plan", "Global Test Plan With all check enable");
        taskMap.put("needed_cores", "4");
	//	RestApiCaller.accessRestApiCaller().createTask("", "Create a Task", taskMap, null);
		
		SuiteUtility.accessSuiteUtility().checkAndAbortTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+  File.separator+ "GXFStreams"+ File.separator+"Astral"+File.separator+ "HD056849.gxf");


		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Mail Data : " + data.get("Subject"),1);
			if(data.get("Subject").trim().equals("Aborted"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			}catch(Exception e){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
				}
		/** Change core per task*/
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
		/**  Schedule a file.  */
		Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);	
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		Browser.getBrowserInstance().delay(5);
		try{
			AdminBaton.execute("Tasks.cancelAllTasksInQueue", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		Browser.getBrowserInstance().delay(5);
		/**  Get data from Mail.  */
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		try{
			TLM.accessTLM().addReport("[REPORT | Testcase] : Mail Data : " + data,1);
		if(data.get("Subject").trim().equals("Cancelled"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}catch(Exception e){
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F240.", 1);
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
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,
		String>(); variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
		/** Delete Email Alert Template. */
		List<String> array = new ArrayList<String>();
		array.add("Template240");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		
		
		
	}

}
