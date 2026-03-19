package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_025 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify on one content location: Verify Email,TCP,UDP,HTTP alerts are working for Virtual Smart Folder.-for Pre-QC filter");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_025");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public SF_F_025(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_25 ..... ",

				1);

		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_25";
		String movelocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_25_move";
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(movelocation);

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);

		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("Send an E-mail Alert:", new String[] { Values.get("User") });
		inneMap5.put("E-mail Template:", new String[] { "New Template" });
		inneMap5.put("Send a TCP Alert:", new String[] { SuiteUtility.accessSuiteUtility().getSystemIP(), "1729" });
		inneMap5.put("Send a UDP Alert:", new String[] { SuiteUtility.accessSuiteUtility().getSystemIP(), "1234" });
		inneMap5.put("Send an HTTP Alert:",
				new String[] { "http://" + SuiteUtility.accessSuiteUtility().getSystemIP() + ":8088" });
		outermap1.put("Task is started", inneMap5);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap, outermap1, path, "Pre QC");
		

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF" });
		outermap.put("VirtualSmartFolder", innemap4);

		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { movelocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual_SF" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if (list.size() == 1 && list.contains("Shakira.mp4")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct files has been scheduled...............",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct files has been scheduled.....   " + list + ".................", 1,
					"EQ", 0, 1);
		}

		
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// Browser.getBrowserInstance().delay(20);
		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> originlist2 = new ArrayList<String>();
			originlist2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(movelocation), "(.*)", "pattern");
			if (originlist.size() == 1 && originlist2.size() == 1) {

				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : File is being copied thorugh Virtual Smart Folder" + " .. ", 1,
				"EQ", flag, 1);
		
		
		data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
	      
		try{
			if(data.get("Subject").trim().equals("taskStarted"))
					TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",1, 1);
				
			}catch(Exception e){
				
					TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.",1,"EQ",0, 1);
			}
	      
	       /**
	        * 
	        */
	       /**  Get data from HTTP.  */
			HashMap<String,String> http = new HashMap<String,String>();
			HashMap<String,String> tcp = new HashMap<String,String>();
			HashMap<String,String> udp = new HashMap<String,String>();
			try {
				http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
				
				if(http.get("eventName").equals("taskStarted") && http.get("eventCode").equals("taskStarted")){
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved from Virtual Smart Folder",1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved from Virtual Smart Folder",1,"EQ",0, 1);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			/**  Get data from TCP.  */
			try {
				tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
				
				if(tcp.get("eventName").equals("taskStarted") && tcp.get("eventCode").equals("taskStarted")){
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved from Virtual Smart Folder",1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved from Virtual Smart Folder",1,"EQ",0, 1);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
			/**  Get data from UDP.  */
			try {
				udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
				
				if(udp.get("eventName").equals("taskStarted") && udp.get("eventCode").equals("taskStarted")){
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved from Virtual Smart Folder",1,"EQ",1, 1);
				}else{
					TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved from Virtual Smart Folder",1,"EQ",0, 1);
				}
			} catch (IOException e) {
				e.printStackTrace();
			}
		
		
		
		
		
		
		
		
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_002..... ", 1);
		/** Delete Task. */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_25";
		String movelocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_25_move";
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolder();
			SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF");
		} catch (Exception e) {

		}

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);

		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(movelocation);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
