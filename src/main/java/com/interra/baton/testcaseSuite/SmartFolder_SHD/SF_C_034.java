package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_C_034 {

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
				"Verify on one content location: Verify that in Smart Folders, copy/move can not be combined with delete option in Post QC Filter.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_034");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_C_034(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_C_034 ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_034");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_034_move");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);

		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "SF_C_034", "SmartFolder REST API", null).getBody().asString())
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
		innermap.put("Filter Name", new String[] { "PostQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("copy", new String[] { moveLocation });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Post QC", null);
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
		innermap.put("Filter Name", new String[] { "PostQC_move" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("move", new String[] { moveLocation });
		outermap.put("Perform this action", innerMap2);
		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
				"Post QC", null);
		if (response_Filters.getStatusCode() != 200) {
			TLM.accessTLM().addReport(
					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
							+ response_Filters.getBody().asString(),
					1, "EQ", 0, 1);
			return;
		}

//		outermap = new TreeMap<String, TreeMap<String, String[]>>();
//		innermap = new TreeMap<String, String[]>();
//		innerMap1 = new TreeMap<String, String[]>();
//		innerMap2 = new TreeMap<String, String[]>();
//		innermap.put("Filter Name", new String[] { "PostQC_Correct" });
//		outermap.put("Basic Information", innermap);
//		innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
//		outermap.put("Criteria selection:", innerMap1);
//		innerMap2.put("correct", new String[] {"Interra",moveLocation});
//		outermap.put("Perform this action", innerMap2);
//		response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
//				"Post QC", null);
//		if (response_Filters.getStatusCode() != 200) {
//			TLM.accessTLM().addReport(
//					"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
//							+ response_Filters.getBody().asString(),
//					1, "EQ", 0, 1);
//			return;
//		}
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("delete", new String[] {});
		outermap.put("Perform these actions", inneMap4);

		Response response_UpdateFilters = RestApiCaller.accessRestApiCaller().updatePrePostFilters_RESTAPI(outermap,
				SFId, "PostQC", null);
		System.out.println("Body Line: " + response_UpdateFilters.getBody().asString());
		JSONObject objRes = new JSONObject(response_UpdateFilters.getBody().asString());
		String message = objRes.get("message").toString();

		this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Unable to Add Delete after Copy .......", 1, "EQ",
				message.equals("delete is not allowed after copy") ? 1 : 0, 1);

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		inneMap4 = new TreeMap<String, String[]>();
		inneMap4.put("delete", new String[] {});
		outermap.put("Perform these actions", inneMap4);

		response_UpdateFilters = RestApiCaller.accessRestApiCaller().updatePrePostFilters_RESTAPI(outermap,
				SFId, "PostQC_move", null);
		System.out.println("Body Line: " + response_UpdateFilters.getBody().asString());
		objRes = new JSONObject(response_UpdateFilters.getBody().asString());
		message = objRes.get("message").toString();

		this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Unable to Add Delete after Move .......", 1, "EQ",
				message.equals("delete is not allowed after move") ? 1 : 0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_C_034 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {

		}

		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_034"));
		SuiteUtility.accessSuiteUtility()
				.deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_034_move"));

	}

}
