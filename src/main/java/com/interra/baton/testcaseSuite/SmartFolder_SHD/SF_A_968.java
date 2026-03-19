package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_968 {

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
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for 'File copy or move start ' event for postqc filter");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_968");
		attributeMap.put("SVN_REVISION","94959");
	}

	public SF_A_968(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_968 ..... ",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_968");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String SF_A_968_Movelocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_968_Movelocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(SF_A_968_Movelocation);

		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MXFStreams"+File.separator+"2232.mxf",path);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/*** Adding the Pre QC condition   ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PREQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		/*** Now Add Post QC   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PostName"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{SF_A_968_Movelocation});
		outermap.put("Perform this action", inneMap2);


		TreeMap<String, TreeMap<String, String[]>> outermap1=new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("File copy or move starts", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("2232.mxf")){
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		try{
			data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
			if(data.get("Subject").trim().equals("fileStartsCopyingOrMoving"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		}
		catch(Exception e){

		}
		/***  Get data from HTTP.  ***/
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp  = new HashMap<String,String>();
		HashMap<String,String> udp  = new HashMap<String,String>();
		int flag = 0;
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			if(tcp.containsKey("errors") && tcp.containsKey("warnings") && tcp.containsKey("info") 
					&& tcp.containsKey("reportAvailable") && tcp.containsKey("progress")  
					&& tcp.containsKey("startTime") && tcp.containsKey("completionTime") 
					&& tcp.containsKey("fatalErrors") && tcp.containsKey("result"))
				flag = 1;
			if(flag == 1 && tcp.get("eventName").equals("fileStartsCopyingOrMoving") && tcp.get("eventDescription").equals("fileStartsCopyingOrMoving") 
					&& tcp.get("progress").equals("100") && tcp.get("testPlan").equals("Material eXchange Format (MXF) Test Plan")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**  Get data from UDP.  */
		try {
			flag = 0;
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			if(udp.containsKey("errors") && udp.containsKey("warnings") && udp.containsKey("info") 
					&& udp.containsKey("reportAvailable") && udp.containsKey("progress")  
					&& udp.containsKey("startTime") && udp.containsKey("completionTime") 
					&& udp.containsKey("fatalErrors") && udp.containsKey("result"))
				flag = 1;
			if(flag == 1 && udp.get("eventName").equals("fileStartsCopyingOrMoving") && udp.get("eventDescription").equals("fileStartsCopyingOrMoving") 
					&& udp.get("progress").equals("100") && udp.get("testPlan").equals("Material eXchange Format (MXF) Test Plan")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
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
			if(flag == 1 && http.get("eventName").equals("fileStartsCopyingOrMoving") && http.get("eventDescription").equals("fileStartsCopyingOrMoving") 
					&& http.get("progress").equals("100") && http.get("testPlan").equals("Material eXchange Format (MXF) Test Plan")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_968 ..... ",1);
		/***  Delete Task. ***/
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolder();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_968");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		String SF_A_968_Movelocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_968_Movelocation");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(SF_A_968_Movelocation);
	}
}
