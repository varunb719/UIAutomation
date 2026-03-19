package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BC05 {

	/***********************
	 * Testcase Attributes *
	 ***********************/
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Working of smart folder in Advanced mode-from SAN location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BC05");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_BC05(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BC05", 1);
		/**Delete All Smart Folders**/
		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		Browser.getBrowserInstance().delay(5);
		String path = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC05" + File.separator + "watch_1";
		File dir = new File(path);
		// create multiple directories at the same time
		boolean successful = dir.mkdirs();
		if (successful) {
			// created the directories successfully
			System.out.println("directories were created successfully");
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Directories are now created.", 1);
		} else {
			// something failed trying to create the directories
			System.out.println("failed trying to create the directories");
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create directories.", 1);
		}
		String copyLocation = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC05" + File.separator + "play_1";
		File copydir = new File(copyLocation);
		boolean flag2 = copydir.mkdir();
		if (flag2) {
			// created the directories successfully
			System.out.println("Play1 Folder was created successfully");
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Play1 Folder was created successfully.", 1);
		} else {
			// something failed trying to create the directories
			System.out.println("Play1 Folder was not created successfully");
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create Play1 Folder.", 1);
		}
		String copyreportLocation = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC05" + File.separator + "quar_1";
		File copyreportdir = new File(copyreportLocation);
		boolean flag1 = copyreportdir.mkdir();
		if (flag1) {
			// created the directories successfully
			System.out.println("Quar1 Folder was created successfully");
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Quar1 Folder was created successfully.", 1);
		} else {
			// something failed trying to create the directories
			System.out.println("Quar1 Folder was not created successfully");
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create Quar1 Folder.", 1);
		}
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(8);
		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

		/**
		 * Adding the Pre QC condition
		 */
		Browser.getBrowserInstance().delay(10);
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Scanning Type", "is", "Progressive" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Global Test Plan" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		/**
		 * Now Add Post QC 1
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PostQC1" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Resolution", "is in", "Sony HD 1080 (1440x1080)" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copyLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		/**
		 * Edit Smart folder
		 * 
		 * 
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
		SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/Baton Regression/Oliver_Data/Data1/TestStreams/MP4Streams/MOV/AppleProRES/aceofbase.mp4_422_1440_1080_30p_48khz.mov", path);
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.contains("aceofbase.mp4_422_1440_1080_30p_48khz.mov")) {
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct File is Processed..................", 1, "EQ",
					1, 1);

		} else {
			TLM.accessTLM().addReport(" [Report::SmartFolder] : Correct File is Processed..................", 1, "EQ",
					0, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> locationlist = new ArrayList<String>();
			locationlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> copylist = new ArrayList<String>();
			copylist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation), "(.*)", "pattern");
			List<String> copyreList = new ArrayList<String>();
			copyreList = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyreportLocation), "(.*)", "pattern");
			if (copyreList.size() == 4 && copylist.size() == 1 && copylist.contains("aceofbase.mp4_422_1440_1080_30p_48khz.mov")
					&& locationlist.size() == 1 && locationlist.contains("aceofbase.mp4_422_1440_1080_30p_48khz.mov")) {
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
		String OuterDirPath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC05";
		File outerDir = new File(OuterDirPath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(OuterDirPath);
		if (outerDir.exists()) {
			outerDir.delete();
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BC05 ..... ", 1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
