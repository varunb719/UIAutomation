package com.interra.baton.testcaseSuite.SystemSettings;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import java.net.HttpURLConnection;
import java.net.SocketException;
import java.net.URL;

import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;

import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.NodeList;
import org.apache.commons.net.ftp.FTPClient;
import org.apache.commons.net.ftp.FTPFile;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check moving of downloaded file to custom location when scheduled from FTP location");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH013");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_BH013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * @throws IOException 
	 * @throws SocketException 
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	@SuppressWarnings({ "rawtypes", "unchecked" })
	public final void executeTestcase() throws SocketException, IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH013", 1);
		/** Navigate to Baton System Settings under Setup **/
		
		String download_folder_Path_FTP = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(download_folder_Path_FTP);
		
		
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
		retainDownload.put( "move_file_to_custom_loc", download_folder_Path_FTP);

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
		
		
		String streamPath = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/GXFStreams/Profile.gxf";
		long fileSize_FTPLocation = 0;
		FTPClient ftpClient = new FTPClient();

		String host = SuiteUtility.accessSuiteUtility().getFTPIPAddress();
		String user = "btngui";
		String pass = "btngui"; 

		ftpClient.connect(host, 21);
		ftpClient.login(user, pass);

		// Recommended
		ftpClient.enterLocalPassiveMode();

		// Important: Use full remote path
		FTPFile file_ftp = ftpClient.mlistFile("/BatonDump/TestStreams/GXFStreams/Profile.gxf");

		if (file_ftp != null) {
			fileSize_FTPLocation = file_ftp.getSize();
		    System.out.println("File size: " + fileSize_FTPLocation + " bytes");
		} else {
		    System.out.println("File not found or server does not support MLST.");
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		org.json.simple.JSONObject obj = new org.json.simple.JSONObject();
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Disabled_Formats_Global Testplan");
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
		String bvrPath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "XMLREPORT" + File.separator + new File(streamPath).getName() + ".bvr";
		String filePath_BVR = this.getDownloadRepositoryFilePath(bvrPath);
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_BH013 ] : Downloaded FilePath Repository is available in the BVR.", 1, "EQ",(filePath_BVR.contains(download_folder_Path_FTP)) ? 1 : 0 , 1);
		
		
		long fileSize_BVR_downloaded = -1;

	    try {
	        File file = new File(filePath_BVR);

	        if (file.exists() && file.isFile()) {
	        	fileSize_BVR_downloaded = file.length(); // bytes
	        } else {
	            System.out.println("File does not exist or is not a file");
	        }

	    } catch (Exception e) {
	        e.printStackTrace();
	    }
		
	    
		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_BH013 ] : File size of the downloaded files matches with the original file size.", 1, "EQ",(fileSize_BVR_downloaded == fileSize_FTPLocation) ? 1 : 0 , 1);
		
		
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH013", 1);
		String download_folder_Path_FTP = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"\\BatonDump\\WatchDump\\watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(download_folder_Path_FTP);
		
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
		retainDownload.put( "move_file_to_custom_loc", "");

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
		
		
		
	}
}