package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_437 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Check that Encrypted HLS files are move to the target folder when we schedule file through smart folder....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_437");
		attributeMap.put("SVN_REVISION", "67358");
	}

	public SF_A_437(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_437 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);

		SuiteUtility.accessSuiteUtility().directorycontentcopy(
				SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()
						+ "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/HLS_Encrypted/5.4/F02003513____101332001",
				path);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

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
		inneMap1.put("Content", new String[] { "Content Type", "is in", "M3U8" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "MPEG-2 Transport Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "M3U8" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		Browser.getBrowserInstance().delay(2900);
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.contains("Thumbs.db")) {
			list.remove("Thumbs.db");
		}
		try {
			list.remove(".DS_Store");
		} catch (Exception e) {

		}
		if (list.size() == 1 && list.get(0).equals("F02003513____101332001_Layer4_vod_.m3u8")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed..................",
					1, "EQ", 1, 1);

		} else {

			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct Files are Processed   " + list + ".................", 1, "EQ", 0,
					1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0;
		while (count < 70) {
			List<String> originlist2 = new ArrayList<String>();
			originlist2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			System.out.println("The Original; list is   " + originlist2 + "   and the size is   " + originlist2.size());

			if (originlist2.size() == 0) {

				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
								+ " .. ",
						1, "EQ", 1, 1);
				return;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : Checking Smart Folder PostQC Operation After Finishing The Task...."
						+ " .. ",
				1, "EQ", 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_437 ..... ", 1);
		/** Delete Task. */

		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
