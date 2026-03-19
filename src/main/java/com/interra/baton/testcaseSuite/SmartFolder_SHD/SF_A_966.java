package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_966 {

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
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for 'Task is Aborted' event for preqc filter");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_966");
		attributeMap.put("SVN_REVISION","94816");
	}

	public SF_A_966(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_966 .....",1);
		TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Combo");
		list.add("Ignore");
		innerMap2.put("If format not supported by Baton",list);
		innerMap2.put("If format not supported by Test Plan",list);
		innerMap1.put("Errors", innerMap2);
		FormatTable.put("Common settings", innerMap1);
		Testplan.accessTestplan().verificationsettings(FormatTable);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/*** Register Smart Folder  ***/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_966");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);

		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"BatonQA"+File.separator+"Baton Installer"+File.separator+"Smoke_Test_Build"+File.separator+"Baton"+File.separator+"7.4"+File.separator+"Baton_Enterprise_v7.4_Win64_88087.msi",path);
		/***  Change the Smart folder to Advance mode   ***/
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PREQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"ALLFORMATTESTPLAN_NEW"});
		outermap.put("Perform this action", inneMap2);

		/***    Alerts Details  ***/
		TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("Result is incomplete or unknown", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Pre QC");
		
		/*** Now Click on Resume watching    ***/
		list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		Browser.getBrowserInstance().delay(20);
//		MonitorTask.accessMonitorTask().waitForTaskFinished();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.size()==1 && list.get(0).equals("Baton_Enterprise_v7.4_Win64_88087.msi")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}
		Browser.getBrowserInstance().delay(9);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		
		if(data.get("Subject").trim().equals("resultIncompleteUnknownPartial"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		/***   Get data from HTTP.  ***/
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		int flag = 0;
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");

			if(http.containsKey("fatalErrors") && http.containsKey("errors") && http.containsKey("warnings")
					&& http.containsKey("info") && http.containsKey("progress") && http.containsKey("startTime")
					   && http.containsKey("completionTime") && http.containsKey("resultDescription"))
			flag = 1;
			if(flag == 1 && http.get("eventName").equals("resultIncompleteUnknownPartial") && http.get("reportAvailable").equals("True") 
					      && http.get("testPlanName").equals("ALLFORMATTESTPLAN_NEW")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/***    Get data from TCP.    ***/
		try {
			flag = 0;
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			
			if(tcp.containsKey("fatalErrors") && tcp.containsKey("errors") && tcp.containsKey("warnings")
					&& tcp.containsKey("info") && tcp.containsKey("progress") && tcp.containsKey("startTime")
					   && tcp.containsKey("completionTime") && tcp.containsKey("resultDescription"))
			flag = 1;
			if(flag == 1 && tcp.get("eventName").equals("resultIncompleteUnknownPartial")  && tcp.get("reportAvailable").equals("True") 
					   && tcp.get("testPlanName").equals("ALLFORMATTESTPLAN_NEW")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/***  Get data from UDP.  ***/
		try {
			flag = 0;
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.containsKey("fatalErrors") && udp.containsKey("errors") && udp.containsKey("warnings")
					&& tcp.containsKey("info") && udp.containsKey("progress") && udp.containsKey("startTime")
					   && tcp.containsKey("completionTime") && tcp.containsKey("resultDescription"))
			flag = 1;
			if(flag == 1 && udp.get("eventName").equals("resultIncompleteUnknownPartial")  && udp.get("reportAvailable").equals("True") 
					   && udp.get("testPlanName").equals("ALLFORMATTESTPLAN_NEW")){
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

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_966 ..... ",1);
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
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_966");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>> FormatTable= new TreeMap<String,TreeMap<String,TreeMap<String,ArrayList<String>>>>();
		TreeMap<String,TreeMap<String,ArrayList<String>>>  innerMap1= new TreeMap<String,TreeMap<String,ArrayList<String>>>();
		TreeMap<String,ArrayList<String>> innerMap2= new TreeMap<String,ArrayList<String>>();
		ArrayList<String> list=new ArrayList<String>();
		list.add("Combo");
		list.add("Error");
		innerMap2.put("If format not supported by Baton",list);
		innerMap2.put("If format not supported by Test Plan",list);
		innerMap1.put("Errors", innerMap2);
		FormatTable.put("Common settings", innerMap1);
		Testplan.accessTestplan().verificationsettings(FormatTable);
	}
}