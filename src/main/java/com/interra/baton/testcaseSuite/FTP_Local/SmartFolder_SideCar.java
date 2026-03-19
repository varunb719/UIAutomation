package com.interra.baton.testcaseSuite.FTP_Local;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SmartFolder_SideCar {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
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
				"<Verify the Smart folder functionality for reference files, if SideCar Analysis is enabled in TestPlan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SmartFolder_SideCar");
		attributeMap.put("SVN_REVISION", "");
	}

	public SmartFolder_SideCar(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for SmartFolder_SideCar ..... ",

				1);
		
		String Path = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "batonDump\\TestPlan\\SideCar_Enabled Test Plan.xml";
		try {
			SuiteUtility.accessSuiteUtility().importSingleTestPlan(Path);
		} 
		catch (Exception e) {
		}
		/**Register Smart Folder**/

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String ftppath = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite\\smart-sidecar";
		String ftpcopyLocation = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite\\post-sidecar";
		String ftpcopyReportLocation = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite\\copyreport-sidecar";
		
		
		String path = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+ "\\ContentLocationSuite\\smart-sidecar";
		String copyLocation = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "\\ContentLocationSuite\\post-sidecar";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + "\\ContentLocationSuite\\copyreport-sidecar";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);
		
		
		TreeMap<String, Long> smartfolderlocationmap = new TreeMap<String, Long>();
		smartfolderlocationmap = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(path));

		/* Register Smart Folder */
		String templateId = Configuration.accessConfiguration().getReportTemplateID();
		TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
		smartFolderMap.put("Path", new String[] {ftppath});
		smartFolderMap.put("File Properties", new String[] {"File Name","matches","*"});
		smartFolderMap.put("QC", new String[] { "SideCar_Enabled Test Plan" });
		smartFolderMap.put("Copy", new String[] { ftpcopyLocation });
		smartFolderMap.put("Copy Report", new String[] { ftpcopyReportLocation, templateId });
		smartFolderMap.put("Related Files", new String[] { "Chinese_Zodiac_5min_mezzanine_prores.mov", "Chinese.+" });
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

		if (report.contains(Configuration.accessConfiguration().getBvrReport("SIDECAR"))) {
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
		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "Chinese_Zodiac_5min_mezzanine_prores");
		/*Validating Report Dumping*/
		SuiteUtility.accessSuiteUtility().validateReportsDumping("FTP", copyReportLocation+"/Chinese_Zodiac_5min_mezzanine_prores");
		
		/*Validating value in PDF*/
		SuiteUtility.accessSuiteUtility().validateValueInPDF("FTP", copyReportLocation+"/Chinese_Zodiac_5min_mezzanine_prores.pdf");

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SmartFolder_SideCar ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		

	}
}
