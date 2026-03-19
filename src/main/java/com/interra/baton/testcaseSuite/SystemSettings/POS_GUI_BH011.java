package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import java.net.HttpURLConnection;
import java.net.InetAddress;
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
import com.interra.baton.library.appSpecificLib.ContentLoc;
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

public class POS_GUI_BH011 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify moving of files downloaded locally If custom folder does not have write permission.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH011");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_BH011(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * @throws IOException 
	 * @throws InterruptedException 
	 * 
	 * @throws XmlRpcException *
	 ************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public final void executeTestcase() throws IOException, InterruptedException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH011", 1);
		
		
//		Register Local Location.
		
		String path = "D:\\testFolder";
        File folder = new File(path);

        if (folder.exists()) {
        	folder.delete();
            folder.mkdirs();
        }
        else {
        	folder.mkdirs();
        }

        
        
        TreeMap<String, String> map = new TreeMap<String, String>();
		map = new TreeMap<String, String>();
		map.put("Name *", "LocalLocation");
		map.put("Location *",path);
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(map.get("Location *"), 1)) {
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_BH011 ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
		}

		
		HashMap<String, String> chekerDetails_Map = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		System.out.println(chekerDetails_Map);

		Object id = chekerDetails_Map.get("id");
		int ID = RestApiCaller.accessRestApiCaller().getIdOfChecker(SuiteUtility.accessSuiteUtility().localChecker(), null);
		
		String download_folder_Path = path;
		
		
		JSONArray locations = new JSONArray();
		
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
		
		
		 // Remove write permission for Everyone
        Process process = new ProcessBuilder(
                "cmd", "/c",
                "icacls \"" + path + "\" /deny Everyone:(W)"
        ).inheritIO().start();

        int exitCode = process.waitFor();
        System.out.println("Permission command exit code: " + exitCode);
		

		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		org.json.simple.JSONObject obj = new org.json.simple.JSONObject();
		/**Register HTTP Content Location*/
	 	obj.clear();
		obj.put("locName", "HTTP_Test");
		obj.put("username", "");
		obj.put("password", "");
		obj.put("host", SuiteUtility.accessSuiteUtility().getHTTPAddress());
		obj.put("protocol", "Http");
		obj.put("port",SuiteUtility.accessSuiteUtility().getHTTPPort());
		Vector SharedStream = new Vector();
		SharedStream.addElement("http");
		SharedStream.addElement(obj.toJSONString());
		try{
			AdminBaton.execute("Setup.ContentLocations.registerContentLocation",SharedStream );
		}catch(Exception e){
			e.printStackTrace();
		}
		String streamPath = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
				+ SuiteUtility.accessSuiteUtility().getHTTPPort()+ "/GXF/Profile.gxf";
		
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
		Browser.getBrowserInstance().delay(10);
		int flag1=0;
		String taskID = SmartFolder.accessSmartFolder().checkForFilesOnTaskPage();
		Browser.getBrowserInstance().delay(10);
		String data="";
		try {
			data = new String(Files.readAllBytes(
					Paths.get(projectfolderpath+File.separator+"Profile_gxf_" + taskID + "\\monitorlog.txt")));
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		if (data.contains("Error in moving local copy [WinError 5] Access is denied: 'D:\\\\testFolder\\\\Profile_gxf_"+taskID+"'")) {
			flag1 = 1;
		}
		
        this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_BH011 ] : File is unable to get copied into the folder when folder permission was removed.",
				1, "EQ", flag1==1 ? 1 : 0, 1);
        
        process = new ProcessBuilder(
                "cmd", "/c",
                "icacls \"" + path + "\" /remove:d Everyone /T /C"
        ).inheritIO().start();

        exitCode = process.waitFor();
        System.out.println("Restore permission exit code: " + exitCode);


        // Delete folder
        boolean deleted = folder.delete();
        System.out.println("Folder deleted: " + deleted);
		
        File file_GXF = new File(projectfolderpath+File.separator+"Profile_gxf_" + taskID + "\\downloads\\Profile.gxf");
        
        this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_BH011 ] : File has to remain downloaded in project folder.",
				1, "EQ", file_GXF.exists() ? 1 : 0, 1);
		
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH011", 1);
		
		
		try{
			String folderPath = "D:\\testFolder";
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		}
		
		catch (Exception e) {
			e.printStackTrace();
		}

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
		
		
		
		try {

			String path = "D:\\testFolder on "+ InetAddress.getLocalHost().getHostName();
			/* Delete existing Content Location */
			ArrayList<String> locationArr = new ArrayList<String>();
			locationArr.add(path);
			RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		try {

			String http_location = "http://" + SuiteUtility.accessSuiteUtility().getHTTPAddress() + ":"
					+ SuiteUtility.accessSuiteUtility().getHTTPPort();
			/* Delete existing Content Location */
			ArrayList<String> locationArr = new ArrayList<String>();
			locationArr.add(http_location);
			RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		
		
	}
}