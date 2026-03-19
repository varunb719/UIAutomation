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

public class SmartFolder_TS {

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
		attributeMap.put("TESTCASE_ID", "SmartFolder_ts_Format");
		attributeMap.put("SVN_REVISION", "71477");
	}

	public SmartFolder_TS(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for SmartFolder_ts_Format ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+ File.separator + "ContentLocationSuite" + File.separator + "ts";
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+ File.separator + "ContentLocationSuite" + File.separator + "post-ts";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+ "BatonDump" + File.separator + "ContentLocationSuite" + File.separator + "copyreport-ts";

		TreeMap<String, Long> smartfolderlocationmap = new TreeMap<String, Long>();
		smartfolderlocationmap = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(path));

		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);
		

		/* Register Smart Folder */
		String templateId = Configuration.accessConfiguration().getReportTemplateID();
		TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
		smartFolderMap.put("Path", new String[] {path});
		smartFolderMap.put("Content", new String[] { "content_type", "is_in", "MPEG2TS" });
		smartFolderMap.put("QC", new String[] { "ALLFORMATTESTPLAN_NEW" });
		smartFolderMap.put("Copy", new String[] { copyLocation });
		smartFolderMap.put("Copy Report", new String[] { copyReportLocation, templateId });
		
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

		if (report.contains(Configuration.accessConfiguration().getBvrReport("TS"))) {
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
		while (count < Configuration.accessConfiguration().getCountForWhileLoop("SmallCount")) {
			TreeMap<String, Long> sizemap_aftercopy = new TreeMap<>();
			TreeMap<String, Long> sizemap_Copyreport = new TreeMap<>();
			sizemap_aftercopy = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(copyLocation));
			sizemap_Copyreport = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(copyReportLocation));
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
//		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "ÃÂÃÂµÃÂÃÂÃÂ¸ÃÂÃÂ¾ÃÂ²ÃÂ°ÃÂ½ÃÂ¸ÃÂµ ÃÂºÃÂ¸ÃÂÃÂ°ÃÂ¹ÃÂÃÂºÃÂ¾ÃÂ³ÃÂ¾ ÃÂÃÂ·ÃÂÃÂºÃÂ°");
		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "тестирование китайского языка");
		
		SmartFolder.accessSmartFolder().CompareXMLandBVR(taskID);

		/*Validating Report Dumping*/
//		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReportLocation+"/ÃÂÃÂµÃÂÃÂÃÂ¸ÃÂÃÂ¾ÃÂ²ÃÂ°ÃÂ½ÃÂ¸ÃÂµ ÃÂºÃÂ¸ÃÂÃÂ°ÃÂ¹ÃÂÃÂºÃÂ¾ÃÂ³ÃÂ¾ ÃÂÃÂ·ÃÂÃÂºÃÂ°");
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReportLocation+"/тестирование китайского языка");
		
		/*Validating value in PDF*/
//		SuiteUtility.accessSuiteUtility().validateValueInPDF("SHARED", copyReportLocation+"/ÃÂÃÂµÃÂÃÂÃÂ¸ÃÂÃÂ¾ÃÂ²ÃÂ°ÃÂ½ÃÂ¸ÃÂµ ÃÂºÃÂ¸ÃÂÃÂ°ÃÂ¹ÃÂÃÂºÃÂ¾ÃÂ³ÃÂ¾ ÃÂÃÂ·ÃÂÃÂºÃÂ°.pdf");
		SuiteUtility.accessSuiteUtility().validateValueInPDF("SHARED", copyReportLocation+"/тестирование китайского языка.pdf");
		
//		File file = new File(copyReportLocation + "/ÃÂÃÂÃÂÃÂµÃÂÃÂÃÂÃÂÃÂÃÂ¸ÃÂÃÂÃÂÃÂ¾ÃÂÃÂ²ÃÂÃÂ°ÃÂÃÂ½ÃÂÃÂ¸ÃÂÃÂµ ÃÂÃÂºÃÂÃÂ¸ÃÂÃÂÃÂÃÂ°ÃÂÃÂ¹ÃÂÃÂÃÂÃÂºÃÂÃÂ¾ÃÂÃÂ³ÃÂÃÂ¾ ÃÂÃÂÃÂÃÂ·ÃÂÃÂÃÂÃÂºÃÂÃÂ°.pdf");
//		double size = file.length();
//		System.out.println("The Size of the file is  pdf  " + size);
//		if (size > 20000.0 && file.exists()) {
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
//		file = new File(copyReportLocation + "/ÃÂÃÂÃÂÃÂµÃÂÃÂÃÂÃÂÃÂÃÂ¸ÃÂÃÂÃÂÃÂ¾ÃÂÃÂ²ÃÂÃÂ°ÃÂÃÂ½ÃÂÃÂ¸ÃÂÃÂµ ÃÂÃÂºÃÂÃÂ¸ÃÂÃÂÃÂÃÂ°ÃÂÃÂ¹ÃÂÃÂÃÂÃÂºÃÂÃÂ¾ÃÂÃÂ³ÃÂÃÂ¾ ÃÂÃÂÃÂÃÂ·ÃÂÃÂÃÂÃÂºÃÂÃÂ°.bvr");
//		size = 0;
//		size = file.length();
//		System.out.println("The Size of the file is bvr   " + size);
//		if (size > 9000.0 && file.exists()) {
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
//		file = new File(copyReportLocation + "/ÃÂÃÂÃÂÃÂµÃÂÃÂÃÂÃÂÃÂÃÂ¸ÃÂÃÂÃÂÃÂ¾ÃÂÃÂ²ÃÂÃÂ°ÃÂÃÂ½ÃÂÃÂ¸ÃÂÃÂµ ÃÂÃÂºÃÂÃÂ¸ÃÂÃÂÃÂÃÂ°ÃÂÃÂ¹ÃÂÃÂÃÂÃÂºÃÂÃÂ¾ÃÂÃÂ³ÃÂÃÂ¾ ÃÂÃÂÃÂÃÂ·ÃÂÃÂÃÂÃÂºÃÂÃÂ°.xls");
//		size = 0;
//		size = file.length();
//		System.out.println("The Size of the file is xls   " + size);
//		if (size > 1000.0 && file.exists()) {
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
//		file = new File(copyReportLocation + "/ÃÂÃÂÃÂÃÂµÃÂÃÂÃÂÃÂÃÂÃÂ¸ÃÂÃÂÃÂÃÂ¾ÃÂÃÂ²ÃÂÃÂ°ÃÂÃÂ½ÃÂÃÂ¸ÃÂÃÂµ ÃÂÃÂºÃÂÃÂ¸ÃÂÃÂÃÂÃÂ°ÃÂÃÂ¹ÃÂÃÂÃÂÃÂºÃÂÃÂ¾ÃÂÃÂ³ÃÂÃÂ¾ ÃÂÃÂÃÂÃÂ·ÃÂÃÂÃÂÃÂºÃÂÃÂ°.xml");
//		size = 0;
//		size = file.length();
//		System.out.println("The Size of the file is xml   " + size);
//		if (size > 6000.0 && file.exists()) {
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
				" [ Testcase | cleanState ] : Execution initiated for SmartFolder_ts_Format ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
