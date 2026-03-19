package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_450 {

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
		attributeMap.put("SCENARIO","<Check that all reports are dumped to target folder and Check alert for report is copied when we select copy report option and also select copy operation>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "SF_A_450,SF_A_972");
		attributeMap.put("SVN_REVISION","71589");
	}

	public SF_A_450(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_450 ..... ",	1);

		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
//		NetworkServices.accessNetworkSer().ClearEMailQueue();
		RestApiCaller.accessRestApiCaller().clear_queueOfSMTPServer(null);
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP  = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP  = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_450");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation_SF_A_450 = SmartFolder.accessSmartFolder().getSmartFolderPath("moveLocation_SF_A_450");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation_SF_A_450);

		/*** Register Smart Folder   ***/
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});

		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"AAC"+File.separator+"ConformanceBitStreams"+File.separator+"aac_lc"+File.separator+"L5_8000.aac",path);

		/***  Adding the Pre QC condition  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"Test"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Audio Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PostName"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy Report", new String[]{"PDF",moveLocation_SF_A_450,"Detailed Report"});
		outermap.put("Perform this action", inneMap2);


		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("Report is copied", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");
		
		/*** After   adDding Post QC Edit The Filter  ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("Copy", new String[]{moveLocation_SF_A_450});
		outermap.put("Perform these actions", inneMap5);

		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");

		/** * Now Click on Resume watching   ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.get(0).equals("L5_8000.aac")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0;
		int flag = 0;
		while(count<30){
			List<String> originlist2= new ArrayList<String>();
			originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			List<String> originlist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation_SF_A_450),"(.*)", "pattern");
			if(originlist.size()==2 && originlist2.size()==1 && originlist.contains("L5_8000.aac") && originlist2.contains("L5_8000.aac")){
				flag = 1;
				break;
			}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		TLM.accessTLM().addReport(	" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Move  operation...", 1, "EQ", flag, 1);

		File file = new File(moveLocation_SF_A_450+"/L5_8000.pdf");
		double size = file.length();
		System.out.println("The Size of the file is  pdf  "+size);
		if(size>20000.0 && file.exists()){
			TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] : MESS : Check that option to copy report is working properly for PDF  " +size, 1, "EQ", 1, 1);
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] : MESS : Check that option to copy report is working properly for PDF  " +size, 1, "EQ", 0, 1);
		}
		Browser.getBrowserInstance().delay(10);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);

		if(data.get("Subject").trim().equals("reportIsCopied"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		/***  Get data from HTTP.  ***/
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp  = new HashMap<String,String>();
		HashMap<String,String> udp  = new HashMap<String,String>();
		
		try {
			flag = 0;
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.containsKey("errors") && http.containsKey("warnings") && http.containsKey("info") 
					&& http.containsKey("reportAvailable") && http.containsKey("progress")  
					&& http.containsKey("startTime") && http.containsKey("completionTime") 
					&& http.containsKey("fatalErrors") && http.containsKey("result"))
				flag = 1;
			
			if(flag == 1 && http.get("eventName").equals("reportIsCopied") && http.get("eventDescription").equals("reportIsCopied") 
					&& http.get("progress").equals("100") && http.get("testPlan").equals("Audio Test Plan")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		/***  Get data from TCP.  ***/
		try {
			flag = 0;
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");

			if(tcp.containsKey("errors") && tcp.containsKey("warnings") && tcp.containsKey("info") 
					&& tcp.containsKey("reportAvailable") && tcp.containsKey("progress")  
					&& tcp.containsKey("startTime") && tcp.containsKey("completionTime") 
					&& tcp.containsKey("fatalErrors") && tcp.containsKey("result"))
				flag = 1;

			if(flag == 1 && tcp.get("eventName").equals("reportIsCopied") && tcp.get("eventDescription").equals("reportIsCopied") 
					&& tcp.get("progress").equals("100") && tcp.get("testPlan").equals("Audio Test Plan")){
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

			if(udp.containsKey("errors") && tcp.containsKey("warnings") && udp.containsKey("info") 
					&& udp.containsKey("reportAvailable") && udp.containsKey("progress")  
					&& udp.containsKey("startTime") && udp.containsKey("completionTime") 
					&& udp.containsKey("fatalErrors") && udp.containsKey("result"))
				flag = 1;

			if(flag == 1 && udp.get("eventName").equals("reportIsCopied") && udp.get("eventDescription").equals("reportIsCopied") 
					&& udp.get("progress").equals("100") && udp.get("testPlan").equals("Audio Test Plan")){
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
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_450 ... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
		}
		/***  Kill processes.  ***/
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/***  Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_450");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		String moveLocation_SF_A_450 = SmartFolder.accessSmartFolder().getSmartFolderPath("moveLocation_SF_A_450");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation_SF_A_450);
	}

}
