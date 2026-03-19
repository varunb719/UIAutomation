package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_052 {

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
				"<Verify that Ignore sub folder setting is working fine when SF is copied.'.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_052, SF_E_107");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public SF_E_052(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_052 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		String clonepath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(clonepath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		File f = new File(path + "/Test1");
		if (!f.exists()) {
			f.mkdir();
		}
		f = new File(clonepath + "/Test1");
		if (!f.exists()) {
			f.mkdir();
		}

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		TreeMap<String, String> set = new TreeMap<String, String>();
		TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> outermap1 = new TreeMap<String, TreeMap<Integer, TreeMap<String, String>>>();

		/* SF_E_107- Checking proper toaster message */
		set.put("Depth level to traverse sub folders", "#$$%%$");
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		int check = SuiteUtility.accessSuiteUtility()
				.verifyToastContent("Invalid input for depth level to traverse sub folders.");
		this.objBrowser.objTLM.addReport(
				" [Report::SmartFolder] : Baton does not accept wrong inputs in Depth Level settings of smart folder. ",
				1, "EQ", check, 1);
		/* SF_E_107- Ends Here */

		set.put("Depth level to traverse sub folders", "0");
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);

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
		inneMap2.put("QC", new String[] { "Audio Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		String filePath = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/smallStream/abc.mp3", clonepath);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/smallStream/asdf.mp3", clonepath);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/smallStream/small.mp3", clonepath + "/Test1");
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/smallStream/xyz.mp3", clonepath + "/Test1");

		/**
		 * Clone the Smart Folder
		 */
		TreeMap<String, String> map1 = new TreeMap<String, String>();
		map1.put("Description:", "This is the Clone Smart Folder ");
		map1.put("Select folder:", clonepath);
		map1.put("Name:", "watch_2");
		SmartFolder.accessSmartFolder().cloneSmartFolder(map1, path);
		Browser.getBrowserInstance().delay(5);
		ArrayList<String> list = new ArrayList<String>();
		list.add(clonepath);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if (list.size() == 2 && list.contains("abc.mp3") && list.contains("asdf.mp3")) {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Baton would not  QC the stream placed inside the smart folder after clone...............",
					1, "EQ", 1, 1);
			return;
		}

		this.objBrowser.objTLM.addReport(
				" [Report::SmartFolder] : Baton would QC the stream placed inside the smart folder  after clone   "
						+ list + ".................",
				1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_052 ..... ", 1);
		/** Delete Task. */
		String clonepath = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_2";
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_1";
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(clonepath);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
