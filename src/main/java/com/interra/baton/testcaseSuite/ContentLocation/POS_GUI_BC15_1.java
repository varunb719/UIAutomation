package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BC15_1 {

	/***********************
	 * Testcase Attributes *
	 ***********************/
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	int HTTP;
	int TCP;
	int UDP;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Working of smart folder alerts are coming in Advanced mode.-SAN location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BC15_1");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_BC15_1(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BC15_1", 1);
		/*** Register SAN Content Location  ***/
		String SancontentLocArr =SuiteUtility.accessSuiteUtility().getXSANaddress();
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", SancontentLocArr);
		if (ContentLoc.accessContentLoc().isContentLocationExists(SancontentLocArr, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}

		String path = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC15" + File.separator + "watch_1";
		File dir = new File(path);
		// create multiple directories at the same time
		boolean successful = dir.mkdirs();
		if (successful) {
			// created the directories successfully
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Directories are now created.", 1);
		} else {
			// something failed trying to create the directories
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create directories.", 1);
		}
		String copyLocation = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC15" + File.separator + "play_1";
		File copydir = new File(copyLocation);
		boolean flag2 = copydir.mkdir();
		if (flag2) {
			// created the directories successfully
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Play1 Folder was created successfully.", 1);
		} else {
			// something failed trying to create the directories
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create Play1 Folder.", 1);
		}
		String copyreportLocation = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC15" + File.separator + "quar_1";
		File copyreportdir = new File(copyreportLocation);
		boolean flag1 = copyreportdir.mkdir();
		if (flag1) {
			// created the directories successfully
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Quar1 Folder was created successfully.", 1);
		} else {
			// something failed trying to create the directories
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create Quar1 Folder.", 1);
		}
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		Browser.getBrowserInstance().delay(3);
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		HashMap<String, String> data = new HashMap<String, String>();
		
		// Clean Email Queue.
		NetworkServices.accessNetworkSer().ClearEMailQueue();
		this.HTTP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("HTTP");
		this.TCP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("TCP");
		this.UDP = SuiteUtility.accessSuiteUtility().InitiateTCPUDPListener("UDP");
		int Count = SuiteUtility.accessSuiteUtility().getNumberOfMails(Values);
		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Global Test Plan" });
		outermap.put("Perform this action", inneMap2);

		TreeMap<String, TreeMap<String, String[]>> outermap1 = new TreeMap<String, TreeMap<String, String[]>>();

		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("Send an E-mail Alert:", new String[] { Values.get("User") });
		inneMap4.put("E-mail Template:", new String[] { "New Template" });
		String LocalIp = SuiteUtility.accessSuiteUtility().localChecker();
		inneMap4.put("Send a TCP Alert:", new String[] { LocalIp, "1729" });
		inneMap4.put("Send a UDP Alert:", new String[] { LocalIp, "1234" });
		inneMap4.put("Send an HTTP Alert:", new String[] { "http://" + LocalIp + ":8088" });
		outermap1.put("Task is completed", inneMap4);
		SmartFolder.accessSmartFolder().addPrePostQCwithAlerts(outermap, outermap1, path, "Pre QC");
		/**
		 * Now Add Post QC 1
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PostQC1" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copyLocation });
		outermap.put("Perform this action", inneMap2);
		
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		/**
		 * Edit Smart folder
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { copyreportLocation });
		inneMap5.put("XML", new String[] { copyreportLocation });
		inneMap5.put("XLS", new String[] { copyreportLocation });
		inneMap5.put("BVR", new String[] { copyreportLocation });
		outermap.put("Copy Report", inneMap5);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "PostQC1");
		/**
		 * Now Click on Resume watching
		 */
		String allfilePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(
				allfilePath
						+ "/Baton Regression/Oliver_Data/Data1/TestStreams/MP4Streams/MOV/AppleProRES/aceofbase.mp4_422_1440_1080_30p_48khz.mov",
				path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		Browser.getBrowserInstance().delay(5);
		list.clear();
 		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.contains("aceofbase.mp4_422_1440_1080_30p_48khz.mov")) {
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct File is Processed..................", 1, "EQ",
					1, 1);

		} else {
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct File is Processed..................", 1, "EQ",
					0, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		try {
			data = SuiteUtility.accessSuiteUtility().getMailContents(Values, Count);
			System.out.println("the detailed of data   " + data);

			System.out.println("the value of the subject is   " + data.get("Subject"));
			if (data.get("Subject").trim().equals("taskCompleted"))
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 1, 1);
			else
				TLM.accessTLM().addReport("[REPORT | Testcase] : Subject of Mail is correct.", 1, "EQ", 0, 1);

		} catch (Exception e) {
		}
		/** Get data from HTTP, TCP and UDP. */
		HashMap<String, String> http = new HashMap<String, String>();
		HashMap<String, String> tcp = new HashMap<String, String>();
		HashMap<String, String> udp = new HashMap<String, String>();
		/** Get data from TCP. */
		try {
			tcp = SuiteUtility.accessSuiteUtility().getlistenerData("TCP");
			
			if (tcp.get("eventName").equals("taskCompleted") && tcp.get("eventCode").equals("taskCompleted")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct TCP alert is recieved.", 1, "EQ", 0, 1);
			}
		} catch (IOException e) {
			e.toString();
		}
		/** Get data from UDP. */
		try {
			udp = SuiteUtility.accessSuiteUtility().getlistenerData("UDP");
			
			if (udp.get("eventName").equals("taskCompleted") && udp.get("eventCode").equals("taskCompleted")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct UDP alert is recieved.", 1, "EQ", 0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		/** Get data from HTTP. */
		try {
			http = SuiteUtility.accessSuiteUtility().getlistenerData("HTTP");
			TLM.accessTLM().addReport("[REPORT | Testcase] : HTTP Data : " + http, 1);
			if (http.get("eventName").equals("taskCompleted") && http.get("eventCode").equals("taskCompleted")) {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.", 1, "EQ", 1, 1);
			} else {
				TLM.accessTLM().addReport("[REPORT | Testcase] : Correct HTTP alert is recieved.", 1, "EQ", 0, 1);
			}
		} catch (IOException e) {
			e.printStackTrace();
		}
		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> locationlist = new ArrayList<String>();
			locationlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> copylist = new ArrayList<String>();
			copylist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation), "(.*)", "pattern");
			List<String> copyreList = new ArrayList<String>();
			copyreList = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyreportLocation), "(.*)", "pattern");
			if (copyreList.size() == 4 && copylist.size() == 1
					&& copylist.contains("aceofbase.mp4_422_1440_1080_30p_48khz.mov") && locationlist.size() == 1
					&& locationlist.contains("aceofbase.mp4_422_1440_1080_30p_48khz.mov")) {
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Smart Folder ] :MESS : All file removed in Smart folder ......." + " .. ", 1, "EQ", flag,
				1);
		/**
		 * Delete the outer directory created.
		 */
		String OuterDirPath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC15";
		File outerDir = new File(OuterDirPath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		if (outerDir.exists()) {
			outerDir.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BC15_1 ..... ", 1);
		 SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		 /**  Kill processes.  */
			SuiteUtility.accessSuiteUtility().killprocess(this.HTTP);
			SuiteUtility.accessSuiteUtility().killprocess(this.TCP);
			SuiteUtility.accessSuiteUtility().killprocess(this.UDP);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			 AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
