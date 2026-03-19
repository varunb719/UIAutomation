package com.interra.baton.testcaseSuite.Shared_Local;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SmartFolder_EBU_TT {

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
		attributeMap.put("SCENARIO","<Verify the Smart folder functionality for reference files, if the action specified for Pre QC is QC and that for Post QC is Copy Report and Delete>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SmartFolder_EBU_TT_Format");
		attributeMap.put("SVN_REVISION", "95977");
	}

	public SmartFolder_EBU_TT(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SmartFolder_EBU_TT_Format . ",1);
		/**Register Smart Folder**/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+ File.separator + "ContentLocationSuite" + File.separator + "smart-ebu-tt";
		String copyLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator + "BatonDump"+ File.separator + "ContentLocationSuite" + File.separator + "post-ebu-tt";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+ "BatonDump" + File.separator + "ContentLocationSuite" + File.separator + "copyreport-ebu-tt";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);
		
		TreeMap<String, Long> smartfolderlocationmap = new TreeMap<String, Long>();
		smartfolderlocationmap = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(path));

		/* Register Smart Folder */
		
		String templateId = Configuration.accessConfiguration().getReportTemplateID();
		TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
		smartFolderMap.put("Path", new String[] {path});
		smartFolderMap.put("File Properties", new String[] { "external_essence", "is_not", "true" });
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
			TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file.", 1,"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : The verification is completed for the file.", 1,"EQ", 0, 1);
		}

		/* Getting BVR report value from Configuration.yaml */
		String report = SmartFolder.accessSmartFolder().getBVRReport(taskID);

		System.out.println(report);

		if (report.contains(Configuration.accessConfiguration().getBvrReport("EBU_TT"))) {
			TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct",1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"+ " .. ",1, "EQ", 0, 1);
		}

		String contentLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		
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
					TLM.accessTLM().addReport("Size of all the files are same after POST QC Copy operation", 1,"EQ", 1, 1);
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
		TLM.accessTLM().addReport(" Smart Folder PostQC Copy Operation is working fine."+ " .. ",1, "EQ", flag, 1);
		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "ebu-tt-sample-file-horizontal-position.xml");
		
		SmartFolder.accessSmartFolder().CompareXMLandBVR(taskID);

		/*Validating Report Dumping*/
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReportLocation +"/ebu-tt-sample-file-horizontal-position");
		
		/*Validating value in PDF*/
		SuiteUtility.accessSuiteUtility().validateValueInPDF("SHARED", copyReportLocation+"/ebu-tt-sample-file-horizontal-position.pdf");

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for SmartFolder_EBU_TT_Format .", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
