package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import java.util.stream.Stream;

public class POS_GUI_BH009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify behaviour of moving of file when \"Copy files locally for verification\" check is off in checker, Check for local, unc and san location");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH009");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_BH009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH009", 1);
		
		HashMap<String, String> chekerDetails_Map = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		System.out.println(chekerDetails_Map);

		Object id = chekerDetails_Map.get("id");
		int ID = RestApiCaller.accessRestApiCaller().getIdOfChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		
		String download_folder_Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "\\BatonDump\\WatchDump\\watch_3";
		String contentLocationID = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(SuiteUtility.accessSuiteUtility().getSharedLocationPath(), null);
		
		
		JSONArray locations = new JSONArray();
		locations.put(contentLocationID);
		
		RestApiCaller.accessRestApiCaller().enable_disable_setting_copysharedFilesForVerification(ID, true, locations);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(download_folder_Path);
		
		String projectfolderpath = Configuration.accessConfiguration().getInstallationDrive()+File.separator+"Baton"+File.separator+"projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(projectfolderpath);
		

		List<HashMap<String, Object>> settingsList = new ArrayList<>();

		// Root setting map
		HashMap<String, Object> downloadsSettings = new HashMap<>();
		downloadsSettings.put("name", "downloads");

		// Value object
		HashMap<String, Object> downloadsValue = new HashMap<>();

		// Retain download object
		HashMap<String, Object> retainDownload = new HashMap<>();
		retainDownload.put("retain_file_type", "errorsWarnings");
		retainDownload.put("media_file_cleanup", 30);
		retainDownload.put("move_file_to_custom_loc", download_folder_Path);

		// List for retain_downloads
		List<HashMap<String, Object>> retainDownloadsList = new ArrayList<>();
		retainDownloadsList.add(retainDownload);

		// Add retain_downloads and enable flag
		downloadsValue.put("retain_downloads", retainDownloadsList);
		downloadsValue.put("enable_retain_setting", true);

		// Attach value to root setting
		downloadsSettings.put("value", downloadsValue);

		// Add to settings list
		settingsList.add(downloadsSettings);

		// Debug print (optional)
		for (HashMap<String, Object> setting : settingsList) {
			JSONObject settingsMap = new JSONObject(setting);
			System.out.println("Formatted JSON:");
			System.out.println(settingsMap.toString(2));
		}
//		Update systems settings
		RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		org.json.simple.JSONObject obj = new org.json.simple.JSONObject();
		
		String streamPath = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "\\BatonDump\\TestStreams\\GXFStreams\\Profile.gxf";
		
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("General eXchange Format (GXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(streamPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(streamPath, "BVR");
		String bvrPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT"
				+ File.separator + new File(streamPath).getName() + ".bvr";
		String filePath_BVR = this.getDownloadRepositoryFilePath(bvrPath);
		this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_BH009 ] : Downloaded FilePath Repository must NOT available in the BVR.", 1, "EQ",
				(filePath_BVR.isEmpty()) ? 1 : 0, 1);

		File folder = new File(download_folder_Path);

		if (folder.exists() && folder.isDirectory()) {
		    String[] files = folder.list();
		    boolean isEmpty = files != null && files.length == 0;
		    
		    this.objBrowser.objTLM.addReport(
					" [ REPORT | POS_GUI_BH009 ] : File must not get downloaded in the mentioned directory.",
					1, "EQ", isEmpty ? 1 : 0, 1);
		}
		int flag1=1;
		String taskID = SmartFolder.accessSmartFolder().checkForFilesOnTaskPage();
		
		String data="";
		try {
			data = new String(Files.readAllBytes(
					Paths.get(projectfolderpath+File.separator+"Profile_gxf_" + taskID + "\\monitorlog.txt")));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (data.contains("Download job added to queue") && data.contains("Removing local copy of media file")
				&& data.contains("Local copy of media file removed")) {
			flag1 = 0;
		}
		
        this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_BH009 ] : File is also not downloaded in Project folder",
				1, "EQ", flag1==1 ? 1 : 0, 1);	
		
		
		
	}

	private String getDownloadRepositoryFilePath(String filePath) {
		String downloadFilePath = "";

		try {
			File file = new File(filePath);

			DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
			factory.setNamespaceAware(false);
			factory.setIgnoringComments(true);

			DocumentBuilder builder = factory.newDocumentBuilder();
			Document document = builder.parse(file);
			document.getDocumentElement().normalize();

			NodeList list = document.getElementsByTagName("downloadrepository");

			if (list.getLength() > 0) {
				Element downloadRepo = (Element) list.item(0);

				if (downloadRepo.hasAttribute("filepath")) {
					downloadFilePath = downloadRepo.getAttribute("filepath");
					System.out.println("Download Repository Filepath: " + downloadFilePath);
				}
			}

		} catch (Exception e) {
			e.printStackTrace();
		}

		return downloadFilePath;
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH009", 1);
		String download_folder_Path = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "\\BatonDump\\WatchDump\\watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(download_folder_Path);

		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		try {
			List<HashMap<String, Object>> settingsList = new ArrayList<>();

			// Root setting map
			HashMap<String, Object> downloadsSettings = new HashMap<>();
			downloadsSettings.put("name", "downloads");

			// Value object
			HashMap<String, Object> downloadsValue = new HashMap<>();

			// Retain download object
			HashMap<String, Object> retainDownload = new HashMap<>();
			retainDownload.put("retain_file_type", "all");
			retainDownload.put("media_file_cleanup", 30);
			retainDownload.put("move_file_to_custom_loc", "");

			// List for retain_downloads
			List<HashMap<String, Object>> retainDownloadsList = new ArrayList<>();
			retainDownloadsList.add(retainDownload);

			// Add retain_downloads and enable flag
			downloadsValue.put("retain_downloads", retainDownloadsList);
			downloadsValue.put("enable_retain_setting", false);

			// Attach value to root setting
			downloadsSettings.put("value", downloadsValue);

			// Add to settings list
			settingsList.add(downloadsSettings);

			// Debug print (optional)
			for (HashMap<String, Object> setting : settingsList) {
				JSONObject settingsMap = new JSONObject(setting);
				System.out.println("Formatted JSON:");
				System.out.println(settingsMap.toString(2));
			}
//		Update systems settings
			RestApiCaller.accessRestApiCaller().updateBatonSystemSetting(settingsList, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		HashMap<String, String> chekerDetails_Map = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		System.out.println(chekerDetails_Map);

		Object id = chekerDetails_Map.get("id");
		int ID = RestApiCaller.accessRestApiCaller().getIdOfChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		
		JSONArray locations = new JSONArray();
		
		RestApiCaller.accessRestApiCaller().enable_disable_setting_copysharedFilesForVerification(ID, false, locations);
		
		

	}
}