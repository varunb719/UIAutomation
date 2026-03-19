package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_959 {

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
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for 'Task is Cancelled' event for preqc filter");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_959");
		attributeMap.put("SVN_REVISION","94946");
	}

	public SF_A_959(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_959 ..... ",1);
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		Checkers.accessCheckers().makecheckerSecondary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP  = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP  = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_959");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MP3"+File.separator+"Main Hoon Don.mp3",path);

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
		inneMap2.put("QC", new String[]{"Allchecks_enabled_globaltestplan"});
		outermap.put("Perform this action", inneMap2);

		/***    Alerts Details  ***/
		TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("Task is cancelled", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Pre QC");
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		
		 list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1  && list.get(0).contains("Main Hoon Don.mp3") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
   		.addReport("MESS :file has been scheduled...", 1,"EQ",0,1);
	       return;
	       }
		
		MonitorTask.accessMonitorTask().adminAction("Cancel All Tasks In Queue");
		Browser.getBrowserInstance().delay(30);

		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
		if(data.get("Subject").trim().equals("taskCancelled"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		/***  Get data from HTTP.  ***/
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		int flag = 0;
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.containsKey("errors") && udp.containsKey("warnings") && udp.containsKey("info") 
					&& udp.containsKey("reportAvailable") && udp.containsKey("progress")  
					&& udp.containsKey("startTime") && udp.containsKey("completionTime") 
					&& udp.containsKey("fatalErrors") && udp.containsKey("result"))
				flag = 1;
			if(flag == 1 && udp.get("eventName").equals("taskCancelled") && udp.get("eventCode").equals("taskCancelled") 
					&& udp.get("resultDescription").equals("Result not available") && udp.get("progress").equals("0")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}

		try {
			flag = 0;
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");

			if(http.containsKey("errors") && http.containsKey("warnings") && http.containsKey("info") 
					&& http.containsKey("reportAvailable") && http.containsKey("progress")  
					&& http.containsKey("startTime") && http.containsKey("completionTime") 
					&& http.containsKey("fatalErrors") && http.containsKey("result"))
				flag = 1;
			if(flag == 1 && http.get("eventName").equals("taskCancelled") && http.get("eventCode").equals("taskCancelled") 
					&& http.get("resultDescription").equals("Result not available") && http.get("progress").equals("0")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		/**  Get data from TCP.  */
		try {
			flag = 0;
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");

			if(tcp.containsKey("errors") && tcp.containsKey("warnings") && tcp.containsKey("info") 
					&& tcp.containsKey("reportAvailable") && tcp.containsKey("progress")  
					&& tcp.containsKey("startTime") && tcp.containsKey("completionTime") 
					&& tcp.containsKey("fatalErrors") && tcp.containsKey("result"))
				flag = 1;
			if(flag == 1 && tcp.get("eventName").equals("taskCancelled") && tcp.get("eventCode").equals("taskCancelled") 
					&& tcp.get("resultDescription").equals("Result not available") && tcp.get("progress").equals("0")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_959 ..... ",1);
		/***  Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_959");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		Checkers.accessCheckers().makecheckerPrimary(Localchecker + "@" + SuiteUtility.accessSuiteUtility().getCheckerport());
	}
}
