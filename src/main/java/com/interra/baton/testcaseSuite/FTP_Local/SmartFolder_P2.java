package com.interra.baton.testcaseSuite.FTP_Local;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;

import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

import com.amazonaws.auth.AWSCredentials;
import com.amazonaws.auth.BasicAWSCredentials;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.amazonaws.services.s3.model.Bucket;
import com.amazonaws.services.s3.model.CannedAccessControlList;
import com.amazonaws.services.s3.model.ListObjectsRequest;
import com.amazonaws.services.s3.model.ObjectListing;
import com.amazonaws.services.s3.model.ObjectMetadata;
import com.amazonaws.services.s3.model.PutObjectRequest;
import com.amazonaws.services.s3.model.S3ObjectSummary;

import com.amazonaws.AmazonServiceException;

public class SmartFolder_P2 {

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
				"<Verify the Smart folder functionality for reference files, if the action specified for Pre QC is QC and that for Post QC is Copy Report and Delete>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SmartFolder_P2_Format");
		attributeMap.put("SVN_REVISION", "71477");
	}

	public SmartFolder_P2(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for SmartFolder_P2_Format ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		ArrayList<String> ext = new ArrayList<>();
		ext.add("bmp");
		Folders.accessFolders().deleteIgnoredFileExtension(ext);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		String ftppath = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite" + File.separator + "smart-p2";
		String ftpcopyLocation = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite" + File.separator + "post-p2";
		String ftpcopyReportLocation = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite" + File.separator + "copyreport-p2";
		
		
		String path = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+ File.separator + "ContentLocationSuite" + File.separator + "smart-p2";
		String copyLocation = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + File.separator + "ContentLocationSuite" + File.separator + "post-p2";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + File.separator + "ContentLocationSuite" + File.separator + "copyreport-p2";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);
		
		
		TreeMap<String, Long> smartfolderlocationmap = new TreeMap<String, Long>();
		smartfolderlocationmap = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(path));

		/* Register Smart Folder */
		String templateId = Configuration.accessConfiguration().getReportTemplateID();
		TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
		smartFolderMap.put("Path", new String[] {ftppath});
		smartFolderMap.put("Content", new String[] { "content_type", "is_in", "P2 Clip" });
		smartFolderMap.put("QC", new String[] { "ALLFORMATTESTPLAN_NEW" });
		smartFolderMap.put("Copy", new String[] { ftpcopyLocation });
		smartFolderMap.put("Copy Report", new String[] { ftpcopyReportLocation, templateId });
		
		String smartFolderId = SmartFolder.accessSmartFolder().registerSmartFolderwithFiltersUsingAPI(smartFolderMap);

		/* Resume watching Smart Folder */
		SmartFolder.accessSmartFolder().smartFolderResumeWatchingUsingAPI(smartFolderId);

		/* Verify files on task page */
		String taskID = SmartFolder.accessSmartFolder().checkForFilesOnTaskPage();

		/* Wait for task to finish */
		String finishTask = SuiteUtility.accessSuiteUtility().waitforFinishTask(taskID);

		if (finishTask.equals("The Verification of the Scheduled task is Completed")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file....." + " .. ", 1,
					"EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file....." + " .. ", 1,
					"EQ", 0, 1);
		}

		/* Getting BVR report value from Configuration.yaml */
		String report = SmartFolder.accessSmartFolder().getBVRReport(taskID);

		System.out.println(report);

		if (report.contains(Configuration.accessConfiguration().getBvrReport("P2"))) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
							+ " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
							+ " .. ",
					1, "EQ", 0, 1);
		}
		
		int count = 0;
		int flag = 0;
		int output = 0;
		if(smartfolderlocationmap.containsKey("Thumbs.db")){
			smartfolderlocationmap.remove("Thumbs.db");
		}
		if(smartfolderlocationmap.containsKey("LASTCLIP.TXT")){
			smartfolderlocationmap.remove("LASTCLIP.TXT");
		}
		while (count < Configuration.accessConfiguration().getCountForWhileLoop("SmallCount")) {
			TreeMap<String, Long> sizemap_aftercopy = new TreeMap<>();
			TreeMap<String, Long> sizemap_Copyreport = new TreeMap<>();
			sizemap_aftercopy = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(copyLocation));
			sizemap_Copyreport = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(copyReportLocation));
			if(smartfolderlocationmap.containsKey("Thumbs.db")){
				smartfolderlocationmap.remove("Thumbs.db");
			}
			if (sizemap_aftercopy.size() == smartfolderlocationmap.size() && sizemap_Copyreport.size() == 4) {
				output = SuiteUtility.accessSuiteUtility().CompareFileofFoldersSharedandFTP(smartfolderlocationmap,
						sizemap_aftercopy);
				if (output == 1) {
					this.objBrowser.objTLM.addReport("Size of all the files are same after POST QC Copy operation", 1,"EQ", 1, 1);
					flag++;
					break;
				} else {

					break;
				}
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(" Smart Folder PostQC Copy Operation is working fine."+ " .. ",1, "EQ", flag, 1);
		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "0001OE");
		/*Validating Report Dumping*/
		SuiteUtility.accessSuiteUtility().validateReportsDumping("FTP", copyReportLocation+"/0001OE");
		
		/*Validating value in PDF*/
		SuiteUtility.accessSuiteUtility().validateValueInPDF("FTP", copyReportLocation+"/0001OE.pdf");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SmartFolder_P2_Format ..... ", 1);
		
		ArrayList<String> ext = new ArrayList<>();
		ext.add("bmp");
		Folders.accessFolders().addIgnoredFileExtension(ext);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		

	}

}
