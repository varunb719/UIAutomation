package com.interra.baton.testcaseSuite.Shared_Local;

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

public class SmartFolder_referencedMXF_Format {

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
		attributeMap.put("TESTCASE_ID", "SmartFolder_referencedMXF_Format");
		attributeMap.put("SVN_REVISION", "71477");
	}

	public SmartFolder_referencedMXF_Format(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for SmartFolder_referenced mxf_Format ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+ File.separator + "ContentLocationSuite" + File.separator + "smart-referenced mxf";
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+ File.separator + "ContentLocationSuite" + File.separator + "post-referenced mxf";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+ "BatonDump" + File.separator + "ContentLocationSuite" + File.separator + "copyreport-referenced mxf";

		
		HashMap<String, String> goldenBVRDetails = new HashMap<>();
		goldenBVRDetails.put("filePath", path +File.separator +"Nike_spot.mxf");
		goldenBVRDetails.put("growing", "True");
		goldenBVRDetails.put("fileDisplayName", "Nike_spot.mxf");
		goldenBVRDetails.put("smartFolderPath", path);
		goldenBVRDetails.put("contentLocation", "\\\\192.168.4.181\\BatonGuiAutomation_SHARED");
		goldenBVRDetails.put("dst", copyLocation +File.separator +"Nike_spot.mxf");
		goldenBVRDetails.put("method", "copy");
		
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);

		TreeMap<String, Long> smartfolderlocationmap = new TreeMap<String, Long>();
		smartfolderlocationmap = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(path));
//
		/*Register Smart Folder*/
		String templateId = Configuration.accessConfiguration().getReportTemplateID();
		TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
		smartFolderMap.put("Path", new String[] {path});
		smartFolderMap.put("Content", new String[] { "content_type", "is_in", "MXF" });
		smartFolderMap.put("QC", new String[] { "ALLFORMATTESTPLAN_NEW" });
		smartFolderMap.put("Copy", new String[] { copyLocation });
		smartFolderMap.put("Copy Report", new String[] { copyReportLocation, templateId });
		String smartFolderId = SmartFolder.accessSmartFolder().registerSmartFolderwithFiltersUsingAPI(smartFolderMap);

		/*Resume watching Smart Folder*/
		 SmartFolder.accessSmartFolder().smartFolderResumeWatchingUsingAPI(smartFolderId);

		 /*Verify files on task page*/
		 String taskID = SmartFolder.accessSmartFolder().checkForFilesOnTaskPage();
		 
		 /*Wait for task to finish*/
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

		/*Getting BVR report value from Configuration.yaml*/
		String report = SmartFolder.accessSmartFolder().getBVRReport(taskID);
		
		System.out.println(report);

		if (report.contains(Configuration.accessConfiguration().getBvrReport("REFRENCED_MXF"))) {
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
		int output;
		while (count<Configuration.accessConfiguration().getCountForWhileLoop("SmallCount")) {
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
		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "Nike_spot");
		
		SmartFolder.accessSmartFolder().CompareXMLandBVR(taskID);
		
		/*Validating Release BVR attributes with Golden BVR Attributes*/
		SmartFolder.accessSmartFolder().validateGoldenData(taskID, "Nike_spot", goldenBVRDetails);
		
		/*Validating Report Dumping*/
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReportLocation+"/Nike_spot");
		
		/*Validating value in PDF*/
		SuiteUtility.accessSuiteUtility().validateValueInPDF("SHARED", copyReportLocation+"/Nike_spot.pdf");

//		File file = new File(copyReportLocation + "/Nike_spot.pdf");
//		double size = file.length();
//		System.out.println("The Size of the file is  pdf  " + size);
//		if (size > 200000.0 && file.exists()) {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 1, 1);
//		} else {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 0, 1);
//		}
//
//		file = new File(copyReportLocation + "/Nike_spot.bvr");
//		size = 0;
//		size = file.length();
//		System.out.println("The Size of the file is bvr   " + size);
//		if (size > 10000.0 && file.exists()) {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 1, 1);
//		} else {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 0, 1);
//		}
//
//		file = new File(copyReportLocation + "/Nike_spot.xls");
//		size = 0;
//		size = file.length();
//		System.out.println("The Size of the file is xls   " + size);
//		if (size > 15000.0 && file.exists()) {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 1, 1);
//		} else {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 0, 1);
//		}
//
//		file = new File(copyReportLocation + "/Nike_spot.xml");
//		size = 0;
//		size = file.length();
//		System.out.println("The Size of the file is xml   " + size);
//		if (size > 7000.0 && file.exists()) {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 1, 1);
//		} else {
//			this.objBrowser.objTLM.addReport(
//					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "
//							+ size + "   ...." + " .. ",
//					1, "EQ", 0, 1);
//		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SmartFolder_referenced mxf_Format ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"
				+ File.separator + "ContentLocationSuite" + File.separator + "copyreport-referenced mxf";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator
				+ "BatonDump" + File.separator + "ContentLocationSuite" + File.separator + "post-referenced mxf";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);

	}

}
