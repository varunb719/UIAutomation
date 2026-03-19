package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class POS_GUI_BH087 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify “Assign tasks to checker servers in advance” has been removed from Task Manager settings>> Baton system settings");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH087");
	}

	public POS_GUI_BH087(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH087", 1);

		List<HashMap<String, Object>> settingsList = new ArrayList<>();
		HashMap<String, Object> taskManagerSettings = new HashMap<>();
	    HashMap<String, Object> taskManagerValue = new HashMap<>();
	        
        // Correct way to add the key-value pair (no need for escape characters)
	    taskManagerValue.put("max_num_of_files", 2);
	    taskManagerValue.put("enable_restrict_num_files", true);
		taskManagerSettings.put("name", "task_manager");
        taskManagerSettings.put("value", taskManagerValue);

        // Add task_manager setting to the list
        settingsList.add(taskManagerSettings);

        for (HashMap<String, Object> setting : settingsList) {
            JSONObject settingsMap = new JSONObject(setting);
            System.out.println("Formatted JSON: ");
            System.out.println(settingsMap.toString(2));  // Pretty print with indent of 2
        }
        
        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
	    
	    /** Smart folder Scheduling file. **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_BH087");
		String mpegfile =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"/Mpeg2TPTStreams/CSM_MultitaskingKids.mpg";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SuiteUtility.accessSuiteUtility().filecopy(mpegfile, path);
		SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4", path);
		SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/whenever.mp4", path);
		
 
		String SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "POS_GUI_BH087", "SmartFolder REST API", null).getBody().asString())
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
		innermap.put("Filter Name", new String[] { "Pre" });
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
		
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
 
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 0) {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled.. ..", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled...", 1, "EQ", 0, 1);
			return;
		}
		
		/*Cleaning for recheck*/
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {	}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_BH087"));
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		
		/* gain check with copying only 1 file */
		/** Smart folder Scheduling file. **/
		path = SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_BH087");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SuiteUtility.accessSuiteUtility().filecopy(mpegfile, path);
		SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4", path);
		
 
		SFId = new JSONObject(RestApiCaller.accessRestApiCaller()
				.registerSmartFolder(path, "POS_GUI_BH087", "SmartFolder REST API", null).getBody().asString())
						.optString("id", null);
		if (SFId == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
 
		response_Filters = null;
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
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
		
		list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");
 
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		this.objBrowser.objTLM.addReport("MESS : 1 file has been scheduled.. ..", 1, "EQ", list.size()==2 ? 1: 0 , 1);
		
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH087", 1);
		/*Cleaning for recheck*/
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {	}
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("POS_GUI_BH087"));
		RestApiCaller.accessRestApiCaller().deleteAlltask(null);
		
		List<HashMap<String, Object>> settingsList = new ArrayList<>();
		HashMap<String, Object> taskManagerSettings = new HashMap<>();
	    HashMap<String, Object> taskManagerValue = new HashMap<>();
		// Correct way to add the key-value pair (no need for escape characters)
	    taskManagerValue.put("max_num_of_files", 10000);
	    taskManagerValue.put("enable_restrict_num_files", true);
		taskManagerSettings.put("name", "task_manager");
        taskManagerSettings.put("value", taskManagerValue);

        // Add task_manager setting to the list
        settingsList.add(taskManagerSettings);
        // Call the update method
	    RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
	}
}