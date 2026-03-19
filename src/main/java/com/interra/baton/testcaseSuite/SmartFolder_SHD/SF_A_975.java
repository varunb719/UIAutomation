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
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_975 {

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
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for 'post qc action fail ' event");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_975");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_A_975(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_975 .....",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/*** Register Smart Folder  ***/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_975");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_975_move");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);
		/***  Register Smart Folder   ***/
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_975", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		/***   Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"Test"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Video Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PostTest"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{moveLocation});
		outermap.put("Perform this action", inneMap2);

		TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("Pre/Post QC action fails", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");
		

		SuiteUtility.accessSuiteUtility().deleteFolder(moveLocation);

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		
		Browser.getBrowserInstance().delay(120);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		
		if(data.get("Subject").trim().equals("Post QC action fails"))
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
			if(flag == 1 && http.get("eventName").equals("prePostActionFailed") && http.get("eventDescription").equals("prePostActionFailed")){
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
			if(flag == 1 && tcp.get("eventName").equals("prePostActionFailed")  && tcp.get("eventDescription").equals("prePostActionFailed")){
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
			if(flag == 1 && udp.get("eventName").equals("prePostActionFailed")  && udp.get("eventDescription").equals("prePostActionFailed")){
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

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_975 ..... ",1);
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
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_975");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}
}