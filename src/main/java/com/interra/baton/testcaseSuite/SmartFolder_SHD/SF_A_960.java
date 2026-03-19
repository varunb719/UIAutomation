package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_960 {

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
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for 'File verified without problem' event for preqc filter");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_960");
		attributeMap.put("SVN_REVISION","94816");
	}

	public SF_A_960(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_960 .....",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		/*** Register Smart Folder  ***/
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"SF_A_960";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MP3"+File.separator+"Main Hoon Don.mp3", path);
		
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
		inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		outermap.put("Perform this action", inneMap2);

		/***    Alerts Details  ***/
		TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("File verified without problem", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Pre QC");
		
		/*** Now Click on Resume watching    ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.size()==1 && list.get(0).equals("Main Hoon Don.mp3")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(30);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data.get("Subject").trim().equals("fileVerifiedWithoutProblem"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		/***   Get data from HTTP.  ***/
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");

			if(http.get("eventName").equals("fileVerifiedWithoutProblem") && http.get("errors").equals("0") && http.get("status").equals("Finished")
					&& http.get("resultDescription").equals("File has 0 errors, 0 warnings") && http.get("progress").equals("100")
					   && http.get("reportAvailable").equals("True") && http.get("testPlanName").equals("AllFormatTestPlan") && http.get("fatalErrors").equals("0")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/***    Get data from TCP.    ***/
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");

			if(tcp.get("eventName").equals("fileVerifiedWithoutProblem") && tcp.get("errors").equals("0")  && tcp.get("status").equals("Finished")
					&& tcp.get("resultDescription").equals("File has 0 errors, 0 warnings") && tcp.get("progress").equals("100")
					   && tcp.get("reportAvailable").equals("True") && tcp.get("testPlanName").equals("AllFormatTestPlan") && tcp.get("fatalErrors").equals("0")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/***  Get data from UDP.  ***/
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.get("eventName").equals("fileVerifiedWithoutProblem") && udp.get("errors").equals("0")  && udp.get("status").equals("Finished")
					&& udp.get("resultDescription").equals("File has 0 errors, 0 warnings") && udp.get("progress").equals("100")
					   && udp.get("reportAvailable").equals("True") && udp.get("testPlanName").equals("AllFormatTestPlan") && udp.get("fatalErrors").equals("0")){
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

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_960 ..... ",1);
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
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"SF_A_960";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}
}