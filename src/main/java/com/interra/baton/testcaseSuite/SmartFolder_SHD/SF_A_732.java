package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PostgresUtil;

import io.restassured.response.Response;

//TODO:TO validate with Neeraj as issue is existingit is making folder and then copying the file
public class SF_A_732 {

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
				"<Verify that TIFF files are scheduled fine through Shared SF and Post QC Move operation is happening fine.......>"
				+"Verify that if setting of “Analyze image sequence files as a package” is enabled in smart folder then only one TIFF files is scheduled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_732, SF_E_144");
		attributeMap.put("SVN_REVISION", "76706");
	}

	public SF_A_732(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_732, SF_E_144 ..... ",

				1);

//		Empty Scan Record Table.
		SmartFolder.accessSmartFolder().deleteAllScanRecords();
		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_144");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_144_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);

		Response smartFolder = null;
		JSONObject responseobj;
		String SFId;
		smartFolder = RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_E_144", "SmartFolder REST API",
				null);
		responseobj = new JSONObject(smartFolder.getBody().asString());
		SFId = responseobj.getString("id");

		/**
		 * File Copy
		 */
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(
				filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/7.0/TIFF/Tiff_16bit_0000", path);
		List<String> originallist = new ArrayList<String>();
		originallist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
		System.out.println("The size of the original list   " + originallist.size());

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Video Format", "is in", "TIFF Video" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		/**
		 * Now Click on Resume watching
		 */
		JSONObject objSettings = new JSONObject();
		objSettings.put("image_sequence", true);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings, SFId, null);

		JSONArray listSF = new JSONArray();
		listSF.put(SFId);
		RestApiCaller.accessRestApiCaller().resumeWatchingSmartFolder(listSF,
				"Pick up files which have been added in meantime");
		ArrayList<String> list = new ArrayList<String>();
		Browser.getBrowserInstance().delay(500);
		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.contains("Thumbs.db")) {
			list.remove("Thumbs.db");
		}
		try {
			list.remove(".DS_Store");
		} catch (Exception e) {

		}
		if (list.size() == 1 && list.get(0).contains(".tif")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct Files are Processed..................",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct Files are Processed   " + list + ".................", 1, "EQ", 0,
					1);
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		while (count < 100) {

			List<String> originlist = new ArrayList<String>();
			List<String> movelist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			System.out.println("The value of the original list is   " + originlist
					+ "The size of the original list is   " + originlist.size());
			movelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");

			if (originlist.size() == 0 && movelist.size() == originallist.size()) {

				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Move operation of TIFF Files.............."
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
				" [ REPORT | Smart Folder ] :MESS:Post QC filter is working fine for Move operation......................"
						+ " .. ",
				1, "EQ", 0, 1);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_732 ..... ", 1);
		/** Delete Task. */
		SmartFolder.accessSmartFolder().deleteAllScanRecords();
		PostgresUtil.accessPostgresUtil().close_Connection();
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_121");
		SuiteUtility.accessSuiteUtility().deleteFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_C_121_moveLocation");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
