package com.interra.baton.testcaseSuite.FTP_Local;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SmartFolder_WAV_Package_2 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify the Smart folder functionality for related files, when media content in smart folder settings is enabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SmartFolder_WAV_Package_2");
		attributeMap.put("SVN_REVISION", "");
	}

	public SmartFolder_WAV_Package_2(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for SmartFolder_WAV_Package ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String ftppath = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite" + File.separator + "smart-wav package";
		String ftpcopyLocation = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite" + File.separator + "post-wav package";
		String ftpcopyReportLocation = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "ContentLocationSuite" + File.separator + "copyreport-wav package";
		
		
		String path = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation()+ File.separator + "ContentLocationSuite" + File.separator + "smart-wav package";
		String copyLocation = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + File.separator + "ContentLocationSuite" + File.separator + "post-wav package";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + File.separator + "ContentLocationSuite" + File.separator + "copyreport-wav package";
		String mainFilesPath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() + File.separator + "ContentLocationSuite" + File.separator + "wav package";
		
		SuiteUtility.accessSuiteUtility().directorycontentcopy(mainFilesPath, path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReportLocation);
		// Clean Project Directory. 
		String oldDir = "C:\\Baton\\projects";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(oldDir);


		TreeMap<String, Long> smartfolderlocationmap = new TreeMap<String, Long>();
		smartfolderlocationmap = SuiteUtility.accessSuiteUtility().getFilesSizefromSharedandFTPLocation(new File(path));
		
		String templateId = Configuration.accessConfiguration().getReportTemplateID();
		TreeMap<String, String[]> smartFolderMap = new TreeMap<String, String[]>();
		smartFolderMap.put("Path", new String[] {ftppath});
		smartFolderMap.put("File Properties", new String[] {"File Name","matches","*"});
		smartFolderMap.put("QC", new String[] { "ALLFORMATTESTPLAN_NEW" });
		smartFolderMap.put("Move", new String[] { ftpcopyLocation });
		smartFolderMap.put("Related Files", new String[] { "Baton_Test_File_HEVC_VIDEO_with_STEREO.mov", "Baton_Test_File_MONO-AUDIO-.*" });
		smartFolderMap.put("Copy Report", new String[] { ftpcopyReportLocation, templateId });
		smartFolderMap.put("Media Content", new String[] { "false" });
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
		
		if (report.contains(Configuration.accessConfiguration().getBvrReport("WAV_PACKAGE"))) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
							+ " .. ",
							1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					"[ REPORT | Smart Folder ] :MESS : Correct heirarchy is found with no unknown format, BVR report is correct"
							+ " .. ",
							1, "EQ", 0, 1);
		}

		int count = 0;
		int flag = 0;
		int output;
		while (count<Configuration.accessConfiguration().getCountForWhileLoop("SmallCount")) {

			TreeMap<String, Long> sizemap_sourceFolder = new TreeMap<>();
			TreeMap<String, Long> sizemap_aftercopy = new TreeMap<>();
			TreeMap<String, Long> sizemap_Copyreport = new TreeMap<>();

			sizemap_aftercopy = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(copyLocation));
			sizemap_Copyreport = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(copyReportLocation));
			sizemap_sourceFolder = SuiteUtility.accessSuiteUtility()
					.getFilesSizefromSharedandFTPLocation(new File(path));
			if (sizemap_aftercopy.size()==5 && sizemap_sourceFolder.size()==0 && sizemap_Copyreport.size() == 4) {
				output = SuiteUtility.accessSuiteUtility().CompareFileofFoldersSharedandFTP(sizemap_sourceFolder,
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
		this.objBrowser.objTLM.addReport(" Smart Folder PostQC Move Operation is working fine."+ " .. ",1, "EQ", flag, 1);
		SmartFolder.accessSmartFolder().validateTaskInfoAttributes(taskID, "Baton_Test_File_HEVC_VIDEO_with_STEREO.mov");
		/*Validating Report Dumping*/
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReportLocation+"/Baton_Test_File_HEVC_VIDEO_with_STEREO");

		/*Validating value in PDF*/
		SuiteUtility.accessSuiteUtility().validateValueInPDF("SHARED", copyReportLocation+"/Baton_Test_File_HEVC_VIDEO_with_STEREO.pdf");
		
		/** */
		flag = 0 ;
		File file1 = new File(oldDir);
		if(file1.isDirectory()){
			for(String name : file1.list()){
				if(name.contains("Baton_Test_File_HEVC_VIDEO_with_STEREO_mov")){
					BufferedReader br = null;
					try {
						String sCurrentLine;
						br = new BufferedReader(new FileReader(oldDir +"\\" +name + "\\checker.cfg" ));
						while ((sCurrentLine = br.readLine()) != null) {
							if(sCurrentLine.toString().contains("relatedavfiles")&&
									sCurrentLine.toString().contains("C:\\Baton\\projects\\Baton_Test_File_HEVC_VIDEO_with_STEREO_mov_"+taskID+"\\downloads\\Baton_Test_File_MONO-AUDIO-C.wav")&&
									sCurrentLine.toString().contains("C:\\Baton\\projects\\Baton_Test_File_HEVC_VIDEO_with_STEREO_mov_"+taskID+"\\downloads\\Baton_Test_File_MONO-AUDIO-BL.wav")&&
									sCurrentLine.toString().contains("C:\\Baton\\projects\\Baton_Test_File_HEVC_VIDEO_with_STEREO_mov_"+taskID+"\\downloads\\Baton_Test_File_MONO-AUDIO-BR.wav")&&
									sCurrentLine.toString().contains("C:\\Baton\\projects\\Baton_Test_File_HEVC_VIDEO_with_STEREO_mov_"+taskID+"\\downloads\\Baton_Test_File_MONO-AUDIO-LFE.wav")){
								flag = 1;
								break;
							}
						}
					} catch (Exception e) {
						e.printStackTrace();
					}
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Related Files path present", 1,"EQ", flag, 1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		/** Open Verification Report. **/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Baton_Test_File_HEVC_VIDEO_with_STEREO.mov");
				
//		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Info");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Info");
		
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getSpanWithtitle("Expand All"));
		
		Browser.getBrowserInstance().delay(1);
		
		WebElement audiochannel = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[text()='Audio Channels']//following-sibling::td//span//span"));	
		
		TLM.accessTLM().addReport(" REPORT | TestCases ] : channel count should be 5", 1, "EQ",audiochannel.getText().trim().equals("5")?1:0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(
				" [ Testcase | cleanState ] : Execution initiated for SmartFolder_WAV_Package ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}
}
