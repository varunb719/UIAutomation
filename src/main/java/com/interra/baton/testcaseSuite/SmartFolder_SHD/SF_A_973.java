package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_973 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for task and file related event from manual post QC action");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_973");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_A_973(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_973 .....",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/*** Register Smart Folder  ***/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);

		String Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/";
		
		HashMap<String, String> Details = new HashMap<String, String>();
		Details.put("Path", SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+"/BatonDump/TestStreams/MXF/10 minutes.mxf");
		Details.put("TestPlan", "Material eXchange Format (MXF) Test Plan");
		Details.put("Priority", "null");  
		
		String Action = "With file" ; 
		
		HashMap<String, String> Actionmap = new HashMap<String, String>(); 
		Actionmap.put("QOperation", "ON");
		Actionmap.put("QWarning", "ON");
		Actionmap.put("QAction", "Copy file to");
		Actionmap.put("QFileLocation", Path + "quar_1/");
		Actionmap.put("SaveReport", "ON");
		Actionmap.put("Formats", "PDF,XML,XLS,BVR");
		Actionmap.put("Templates", "Detailed Report");
		Actionmap.put("Criteria", "Always");
		
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> innerAlert1 = new HashMap<String, String>();
		innerAlert1.put("Mail", Values.get("User"));
		innerAlert1.put("TCP", Localchecker);
		innerAlert1.put("TCPPost", "1729");
		innerAlert1.put("UDP", Localchecker);
		innerAlert1.put("UDPPort", "1234");
		innerAlert1.put("HTTP", "http://"+Localchecker+":8088");
		innerAlert1.put("Template", "New Template");
		innerAlert1.put("Event", "Task is completed");
		
		HashMap<String, HashMap<String, String>> Alertmap = new HashMap<String, HashMap<String, String>>();
		Alertmap.put("1", innerAlert1);
		
		Folders.accessFolders().schedulerWithPostAction(Details, Action, Actionmap, Alertmap);
		/** Wait till file get completed. **/
        MonitorTask.accessMonitorTask().waitForTaskFinished();

		
		Browser.getBrowserInstance().delay(30);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		
		if(data.get("Subject").trim().equals("Task is Completed"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		/***   Get data from HTTP.  ***/
		String[] requiredKeys = {
			    "smartFolderPath", "eventName", "eventDescription", "filePath",
			    "eventName", "eventDescription", "filePath", "taskId", "testPlan",
			    "checker", "status", "statusDescription", "result", "resultDescription",
			    "errors", "warnings", "info", "fatalErrors", "progress", "schedulingTime",
			    "fileFormat", "startTime", "completionTime", "taskDuration",
			    "reportFolder", "allocatedCores", "neededCores", "fileSize",
			    "hasFatalErrors", "reportAvailable", "fileDisplayName", "growing",
			    "principalId", "testPlanVersion", "testPlanRevision", "testPlanGuid",
			    "priority", "taskPath", "taskURL", "checkerAppCrashCount",
			    "taskAttemptCount", "autoQCResult", "autoQCErrors", "autoQCWarnings",
			    "miscData", "isProfile", "contentLocation", "contentLocationId",
			    "eyeballQCReviewStatus", "resultAfterReview", "title", "version",
			    "sfId", "isVirtualSf", "customMediaFilepath", "filterType"
			};

			
		
		
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		int flag = 1;
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");

			for (String key : requiredKeys) {
			    if (!http.containsKey(key)) {
			    	flag=0;
			        System.out.println("Missing key: " + key);
			    }
			}
			if(flag == 1 && http.get("eventName").equals("taskCompleted") && http.get("eventDescription").equals("taskCompleted")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
			TLM.accessTLM().addReport("[REPORT | Testcase] : Exception Ocurred when HTTP alert is recieved.",1,"EQ",0, 1);
		}
		
		/***    Get data from TCP.    ***/
		try {
			flag = 1;
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			
//			if(tcp.containsKey("eventName") && tcp.containsKey("eventDescription") && tcp.containsKey("filePath")
//					&& tcp.containsKey("filterType"))
				for (String key : requiredKeys) {
				    if (!tcp.containsKey(key)) {
				    	flag=0;
				        System.out.println("Missing key: " + key);
				    }
				}
			if(flag == 1 && tcp.get("eventName").equals("taskCompleted")  && tcp.get("eventDescription").equals("taskCompleted")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/***  Get data from UDP.  ***/
		try {
			flag = 1;
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
//			if(udp.containsKey("eventName") && udp.containsKey("eventDescription") && udp.containsKey("filePath")
//					&& tcp.containsKey("filterType"))
			for (String key : requiredKeys) {
			    if (!udp.containsKey(key)) {
			    	flag=0;
			        System.out.println("Missing key: " + key);
			    }
			}
			if(flag == 1 && udp.get("eventName").equals("taskCompleted")  && udp.get("eventDescription").equals("taskCompleted")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_973 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){

		}
		/***  Kill processes.  ***/
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/***  Delete Task.   ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_973");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}
}