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

public class SF_A_434 {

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
				"<Verify that Smart folder added new  criteria (File Path) in the file properties section, if we select in the File Properties section,File Path criteria and  given unicode file path  with the �matches� dropdown option then unicode stream should be picked successfully in the recent task page.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_434, SF_A_430");
		attributeMap.put("SVN_REVISION", "67358");
	}

	public SF_A_434(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_434, SF_A_430 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
		File f = new File(path + "/Test1");
		if (!f.exists()) {
			f.mkdir();
		}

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
		inneMap1.put("File Properties", new String[] { "File Path", "matches", path + "/Test1/«§-D.ts.ts" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		String allfilePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();

		SuiteUtility.accessSuiteUtility().filecopy(
				SuiteUtility.accessSuiteUtility().getLocalTestStreamPath() + "/UniCodeStreams/«§-D.ts.ts",
				path + "/Test1");
		SuiteUtility.accessSuiteUtility().filecopy(
				SuiteUtility.accessSuiteUtility().getLocalTestStreamPath() + "/UniCodeStreams/ÚªÝªÔªãª«§-D.ts.mxf", path);

		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.contains("Thumbs.db")) {
			list.remove("Thumbs.db");
		}
		try {
			list.remove(".DS_Store");
		} catch (Exception e) {

		}
		if (list.size() == 1 && list.get(0).equals("«§-D.ts.ts")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed..................",
					1, "EQ", 1, 1);
			return;

		}

		this.objBrowser.objTLM.addReport(
				" [Report::SmartFolder] : Correct Files are Processed   " + list + ".................", 1, "EQ", 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_434 ..... ", 1);
		/** Delete Task. */

		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/watch_3";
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
