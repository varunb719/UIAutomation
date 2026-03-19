package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.PostgresUtil;
import com.interra.baton.library.sustainableLib.PureRest;
import com.interra.baton.testcaseSuite.Azure_Local.SmartFolder_AES3;

import io.restassured.response.Response;

public class SF_E_145 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if setting of “Analyze image sequence files as a package” is disabled in smart folder then all the TIFF files are scheduled individually");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_145");
		attributeMap.put("SVN_REVISION", "");
	}

	public SF_E_145(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Execution initiated for SF_E_145. ", 1);

		/** Register Smart Folder **/
		
		

//		Empty Scan Record Table.
		SmartFolder.accessSmartFolder().deleteAllScanRecords();
		
		String checker = SuiteUtility.accessSuiteUtility().localChecker();
		
		
		HashMap<String, Integer> idAddressMap = RestApiCaller.accessRestApiCaller().getListOfAllCheckers(null);
		Integer allocated_cores = 4;
		Integer core_per_task = 1;
		RestApiCaller.accessRestApiCaller().updateCoresofGivenID(idAddressMap.values().iterator().next(), allocated_cores, core_per_task, null);
		
		
		  HashMap<String, String> checker_data = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(checker, null);
		  
		  Object coresObj = checker_data.get("core_per_task");
		  String cores = (coresObj != null) ? coresObj.toString() : "";
		
		/** Register Smart Folder **/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_145");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_145_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);

		Response smartFolder = null;
		JSONObject responseobj;
		String SFId;
		smartFolder = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().registerSFUsingRESTAPI(path, "SF_E_145",
				"SmartFolder REST API", null);
		responseobj = new JSONObject(smartFolder.getBody().asString());
		SFId = responseobj.getString("id");

		/** Adding the Pre QC condition **/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("Video", new String[] { "video_format", "is_in", "TargaVideo" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("qc", new String[] { "ALLFORMATTESTPLAN_NEW", "normal", cores, "" });
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Pre QC", null);

		TreeMap<String, String[]> innerMap3 = new TreeMap<String, String[]>();
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innermap = new TreeMap<String, String[]>();
		innerMap1 = new TreeMap<String, String[]>();
		innerMap2 = new TreeMap<String, String[]>();
		innerMap3 = new TreeMap<String, String[]>();
		innermap.put("Filter Name", new String[] { "PostQC" });
		outermap.put("Basic Information", innermap);
		innerMap1.put("Video", new String[] { "video_format", "is_in", "TargaVideo" });
		outermap.put("Criteria selection:", innerMap1);
		innerMap2.put("move", new String[] { moveLocation });
		outermap.put("Perform this action", innerMap2);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId, "Post QC", null);

		JSONObject objSettings = new JSONObject();
		objSettings.put("image_sequence", false);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().updateSmartFolderSettings(objSettings, SFId, null);

		JSONArray sfIDs = new JSONArray();
		sfIDs.put(SFId);

		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		this.copysomefile(filePath
				+ "/Baton Regression/BatonQA/StreamsforPriorityRegression/7.0/TARGA/1VN2T-NASCAR-COKE DAYTONA-NEXT SATURDAY 6-30 PM-ET",
				path);

		JSONArray sfIds = new JSONArray();
		sfIds.put(SFId);
		SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().smartFolderResumeWatching_RestAPI(sfIds, null);
		Browser.getBrowserInstance().delay(300);
		ArrayList<String> list = new ArrayList<String>();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 20) {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled.. ..", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport("MESS :file has been scheduled...", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		while (count < 30) {

			List<String> sourcelist = new ArrayList<String>();
			List<String> movelist = new ArrayList<String>();
			sourcelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			movelist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			System.out.println("The value of the original list is   " + sourcelist
					+ "The size of the original list is   " + sourcelist.size());
			System.out.println("The value of the defaultlist list is   " + movelist
					+ "The size of the defaultlist list is   " + movelist.size());

			if (movelist.size() == 20 && sourcelist.size() == 0) {
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Move Operation is working fine for Smart Folder......"
								+ " .. ",
						1, "EQ", 1, 1);
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_145 ..... ", 1);
		PostgresUtil.accessPostgresUtil().close_Connection();
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {
			e.printStackTrace();
		}
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_145");
		SuiteUtility.accessSuiteUtility().deleteFolder(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_E_145_moveLocation");
		SuiteUtility.accessSuiteUtility().deleteFolder(moveLocation);
		
		//Total core -2 and allocated core /2 logic //
		RestApiCaller.accessRestApiCaller().setCheckerUsesAtDefaultLimit(null);
	}
	
	
	private void copysomefile(String sourceDir , String targetDir) {
        try {
            // Create destination folder if not exists
            Files.createDirectories(Paths.get(targetDir));

            // Get the list of files sorted by name
            List<Path> files = Files.list(Paths.get(sourceDir))
                    .filter(Files::isRegularFile)
                    .sorted()
                    .limit(20)  // take only first 20
                    .collect(Collectors.toList());

            System.out.println("Total files found: " + files.size());
            for (Path file : files) {
                Path destinationFile = Paths.get(targetDir, file.getFileName().toString());
                Files.copy(file, destinationFile, StandardCopyOption.REPLACE_EXISTING);
                System.out.println("Copied: " + file.getFileName());
            }

            System.out.println("\n✅ Successfully copied first 20 files!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
	}
