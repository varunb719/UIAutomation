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

public class SF_F_049 {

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
				"Verify Perform Atomic File Transfer (First creates a temporary file at destination) for virtual smart folder.-if this setting is enabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_049");
		attributeMap.put("SVN_REVISION", "66598");
	}

	public SF_F_049(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_049 ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_2";

		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_49" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		TreeMap<String, String> set = new TreeMap<String, String>();
		TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> outermap1 = new TreeMap<String, TreeMap<Integer, TreeMap<String, String>>>();
		set.put("Perform Atomic File Transfer (First creates a temporary file at destination)", "ON");
		set.put("VirtualSmartFolder", "Virtual_SF_49");
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_49" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_49" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual_SF_49" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		/**
		 * No need to Check Retain smart Folder as it is disable state by
		 * default
		 */
		SuiteUtility.accessSuiteUtility()
				.filecopy(filePath + File.separator + "Baton Regression" + File.separator + "Oliver_Data"
						+ File.separator + "Data2" + File.separator + "LargeStreams" + File.separator
						+ "GXF" + File.separator + "Foxtel" + File.separator + "MH04927-promo.gxf", path);
		/** Now Click on Resume watching*/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("MH04927-promo.gxf")) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		int flag = 0;
		while (count < 100) {

			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copy), "(.*)", "pattern");

			if (flag==0 && originlist.size() == 1 && originlist.get(0).equals("MH04927-promo.gxf.tmp1")) {
				flag++;
				this.objBrowser.objTLM.addReport(
						" [ REPORT | SF ]:File is getting copied as per the setting by using ext. .tmp1 " + " .. ", 1, "EQ", flag, 1);
			}
			else if(flag==1 && originlist.size() == 1 && originlist.get(0).equals("MH04927-promo.gxf") ){
				flag++;
				break;
			}
			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | SF ] : Setting Atomic Transfer is working fine for Virtual SF" + " .. ", 1, "EQ", flag, 2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_046 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_49");

		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String move = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/quar_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
	}

}
