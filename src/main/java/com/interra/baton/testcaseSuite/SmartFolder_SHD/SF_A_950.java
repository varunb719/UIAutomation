package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_A_950 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	TreeMap<String, String> map;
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
				"Verify alert on Baton Health page for smart folder Post QC filter Copy Report operation Failure is displayed with file name and Smart folder name ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_950");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_A_950(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_950 ..... ",

				1);

		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_950");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String copyReportLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_950_copyReport");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReportLocation);

		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MP4Streams/Shakira.mp4", path);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_A_950", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}

		Response response_Filters = null;

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "Test" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[] { "Global Test Plan", "normal", "", "" });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Pre QC", null);
		if (response_Filters.getStatusCode() != 200) {
			TLM.accessTLM().addReport(
					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
							+ response_Filters.getBody().asString(),
					1, "EQ", 0, 1);
			return;
		}

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap_copyReport = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PostQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("Copy Report", new String[] { "PDF", copyReportLocation, "Summarized View Report" });
		outermap.put("Perform this action", innerMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		SuiteUtility.accessSuiteUtility().deleteFolder(copyReportLocation);

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).contains("Shakira.mp4")) {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled.. ..", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled...", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		list.clear();
		int count = 0;
		int flag = 0;
		while (count < 10) {
			List<String> originalist = new ArrayList<String>();
			originalist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> copyReportlist = new ArrayList<String>();
			copyReportlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReportLocation), "(.*)",
					"pattern");
			if (copyReportlist.size() == 4 && originalist.size() == 1) {
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Copy Report Operation Fail is working fine ....." + " .. ", 1, "EQ",
				flag == 0 ? 1 : 0, 1);

		// Verify the alert
		count = 0;
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");

		list = new ArrayList<String>();
		list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("Task Alerts");

		count = 0;
		for (String str : list) {
			System.out.println(str);
			if (str.contains("copy report operation failed for file: " + path + "\\" + "Shakira.mp4"
					+ " from Smart Folder: " + path)) {
				count++;
				break;
			}
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Correct Alert is there in the Baton Heatlth >> Task Alert Section ....."
						+ " .. ",
				1, "EQ", count == 1 ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_950 ..... ", 1);
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_950"));
		SuiteUtility.accessSuiteUtility()
				.deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_950_copyReport"));
	}

}
