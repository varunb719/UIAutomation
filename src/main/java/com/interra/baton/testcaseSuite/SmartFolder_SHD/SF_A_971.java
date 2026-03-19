package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_971 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	int HTTP , TCP , UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that 'result' and other attributes are returned in http, tcp, udp SF alerts for 'script ended ' event for postqc filter");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_971");
		attributeMap.put("SVN_REVISION","94004");
	}

	public SF_A_971(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_971 ..... ",1);
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		/***   Clean Email Queue.  ***/
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_971");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+File.separator+"MP4Streams"+File.separator+"Shakira.mp4", path);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		/***   Adding the Pre QC condition  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PREQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		String executablePath = null;
		String scriptPath = null;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win"){
			executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
			 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump"+File.separator+"Script"+ File.separator +"Script.py";
		}
		else{
			executablePath="/Applications/Baton/python/Python"; 
			scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/Script/Script.py";
		}
		/***  Alerts Details  ***/
		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[]{Values.get("User")});
		inneMap4.put("E-mail Template:", new String[]{"New Template"});
		inneMap4.put("Send a TCP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1729"});
		inneMap4.put("Send a UDP Alert:", new String[]{SuiteUtility.accessSuiteUtility().getSystemIP(),"1234"});
		inneMap4.put("Send an HTTP Alert:", new String[]{"http://"+SuiteUtility.accessSuiteUtility().getSystemIP()+":8088"});
		outermap1.put("Script Execution Completed", inneMap4);
		
		/*** Post QC  ***/
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"MOVEPOSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Execute Script", new String[]{"Asynchronous",executablePath,scriptPath});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap,outermap1,path,"Post QC");

		/*** Now Click on Resume watching   ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.size()==1 && list.contains("Shakira.mp4")){
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Files are not getting Schedule..................", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Files are not getting Schedule..................", 1,"EQ",0,1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(50);
		int count = 0;
		int flag = 0;
		String path1=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator+"batonDump"+File.separator+"WatchDump"+File.separator+"quar_2";
		while(count<30){
			List<String> scriptpath= new ArrayList<String>();
			scriptpath=this.searchFiles(new File(path1),"(.*)", "pattern");
			if(scriptpath.size() == 1 && scriptpath.contains("10 minutes.mxf")){
				TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS :Excution of the Script is running fine.....", 1, "EQ", 1, 1);
				flag = 1;
				break;
			}
			else{
				count+=1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS :Excution of the Script is running fine... ", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(15);
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);

		if(data.get("Subject").trim().equals("scriptExecutionCompleted"))
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
		else
			TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);

		/***  Get data from HTTP.  ***/
		HashMap<String,String> http = new HashMap<String,String>();
		HashMap<String,String> tcp = new HashMap<String,String>();
		HashMap<String,String> udp = new HashMap<String,String>();
		try {
			flag = 0;
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			if(http.containsKey("errors") && http.containsKey("warnings") && http.containsKey("info") 
					&& http.containsKey("reportAvailable") && http.containsKey("progress")  
					&& http.containsKey("startTime") && http.containsKey("completionTime") 
					&& http.containsKey("fatalErrors") && http.containsKey("result"))
				flag = 1;
			

			if(flag == 1 && http.get("eventName").equals("scriptExecutionCompleted") && http.get("eventDescription").equals("scriptExecutionCompleted") 
					&& http.get("progress").equals("100") && http.get("testPlan").equals("QuickTime MP4 Test Plan")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		/***  Get data from TCP.  ***/
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");

			if(tcp.containsKey("errors") && tcp.containsKey("warnings") && tcp.containsKey("info") 
					&& tcp.containsKey("reportAvailable") && tcp.containsKey("progress")  
					&& tcp.containsKey("startTime") && tcp.containsKey("completionTime") 
					&& tcp.containsKey("fatalErrors") && tcp.containsKey("result"))
				flag = 1;
			if(flag == 1 && tcp.get("eventName").equals("scriptExecutionCompleted") && tcp.get("eventDescription").equals("scriptExecutionCompleted") 
					&& tcp.get("progress").equals("100") && tcp.get("testPlan").equals("QuickTime MP4 Test Plan")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",1, 1);
			}else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.",1,"EQ",0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		/**  Get data from UDP.  */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");

			if(udp.containsKey("errors") && udp.containsKey("warnings") && udp.containsKey("info") 
					&& udp.containsKey("reportAvailable") && udp.containsKey("progress")  
					&& udp.containsKey("startTime") && udp.containsKey("completionTime") 
					&& udp.containsKey("fatalErrors") && udp.containsKey("result"))
				flag = 1;
			if(flag == 1 && udp.get("eventName").equals("scriptExecutionCompleted") && udp.get("eventDescription").equals("scriptExecutionCompleted") 
					&& udp.get("progress").equals("100") && udp.get("testPlan").equals("QuickTime MP4 Test Plan")){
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

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_971 ..... ",1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
		SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
		SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_971");
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}


	public List<String> searchFiles(File directory, String searchString, String searchType) {
		String s1= directory.toString();
		System.out.println("The value of the String is  "+s1);
		List<String> listFiles = new ArrayList<String>();
		for(File fileName : directory.listFiles()) {
			if(fileName.isDirectory()) {
				listFiles.addAll(searchFiles(fileName, searchString, searchType));
			}
			else {
				if(searchType.equals("name")) {
					if(fileName.getName().equals(searchString)) {
						listFiles.add(fileName.getAbsolutePath());
					}
				}
				else if(searchType.equals("pattern")) {
					Pattern p = Pattern.compile(searchString);
					Matcher m = p.matcher(fileName.getName());
					if(m.matches()) {
						String s= fileName.getAbsolutePath();
						String [] array=null;
						if(s.contains("\\")){
							array=s.split("\\\\");	
						}
						if(s.contains("/")){
							array=s.split("/");	
						}
						if(array.length!=0){
							int length =array.length;
							listFiles.add(array[length-1]);
						}
					}
				}
			}
		}
		String del=null;
		for(String s :listFiles){
			if(s.contains("Thumbs.db")){
				del=s;
				break;
			}
		}
		listFiles.remove(del);
		return listFiles;
	}
}

