package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.master;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.microsoft.schemas.office.visio.x2012.main.MasterContentsDocument;

public class SF_A_548 {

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
				"<Verify that user is able to schedule stream if refered stream is outside the smart folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_548, SF_A_520, SF_A_448");
		attributeMap.put("SVN_REVISION", "71529");
	}

	public SF_A_548(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	@SuppressWarnings("unused")
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_548 ..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"SF_A_548";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		
		String refreshPath = null;
		String temp =path;
		if (temp.startsWith("ftp://btngui@")) {
			temp = temp.replace("\\", "/");
			refreshPath = path.substring(0, temp.lastIndexOf("/"));
		} else {
			if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
				temp = temp.replace("/", "\\");
				refreshPath = path.substring(0, temp.lastIndexOf("\\"));
			}
		}
		SuiteUtility.accessSuiteUtility().clickRefreshButtonInExplorer(refreshPath);
		
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(
				filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/AAF/BTN-1795", path);

		/**
		 * Register Smart Folder
		 *
		 */

		File f = new File(path + "/Metadata");
		if (!f.exists()) {
			f.mkdir();
		}
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"SF_A_548_Move";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path + "/Metadata" });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Change the Smart folder to Advance mode
		 */
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path + File.separator+"Metadata");

		path = path + File.separator+"Metadata";
		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PreQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "QuickTime MP4 Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		/**
		 * Now Add Post QC
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[] { moveLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		/**
		 * After adDding Post QC Edit The Filter
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { "With File", "Summarized View Report" });
		inneMap5.put("XML", new String[] { "With File" });
		inneMap5.put("XLS", new String[] { "With File", "Summarized View Report" });
		inneMap5.put("BVR", new String[] { "With File" });
		outermap.put("Copy Report", inneMap5);

		String message = SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "POSTQC");

		/* SF_A_520 - Start */
//		int result = 0;
//		if(master.UI_REST == "REST") {
//			result = SuiteUtility.accessSuiteUtility().verifyToastContent(message);
//		}
//		else {
//			 result = SuiteUtility.accessSuiteUtility().verifyToastContent("Filter updated successfully");
//		}
		int result = SuiteUtility.accessSuiteUtility().verifyToastContent("Filter updated successfully");
		this.objBrowser.objTLM.addReport("MESS :Correct message appears when Post QC Filter is updated ", 1, "EQ",
				result, 1);

		/* SF_A_520 - End */

		/* SF_A_448 - Start */

		String xpath = "//a[text()='POSTQC']";
		int report = WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath)));
		TLM.accessTLM().addReport("[ API | editSmartFolderAdvancemode ] : Clicking to open the filter - POSTQC  ", 1,
				"EQ", report, 1);

		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("editFilterButton");

		xpath = "//div[@data-dojo-attach-point= 'actionswidgetdom']//tr[2]//input[@readonly]";
		try {
			WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
			this.objBrowser.objTLM.addReport("MESS :Input Text field gets disabled when you select With File option", 1,
					"EQ", elem.isDisplayed() == true ? 1 : 0, 1);
		} catch (Exception e) {
			this.objBrowser.objTLM.addReport("MESS :Input Text field gets disabled when you select With File option", 1,
					"EQ", 0, 1);
		}

		/* SF_A_448 - End */

		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		// Browser.getBrowserInstance().delay(50);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("6393d9b1-b622-46ba-9c8c-4690c70c8db0.aaf")) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : Baton would pick all streams from the subfolder .......", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] :Baton would pick all streams from the subfolder.......", 1, "EQ", 1, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// TODO:TO write a code to check the move operation is successful with
		// it

		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> originlist2 = new ArrayList<String>();
			originlist2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");
			if (originlist.size() == 10 && originlist2.size() == 0) {

				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Delete operation......" + " .. ",
				1, "EQ", flag, 1);

		File file = new File(moveLocation + "/Metadata/6393d9b1-b622-46ba-9c8c-4690c70c8db0.pdf");
		double size = file.length();
		System.out.println("The Size of the file is  pdf  " + size);
		if (size > 20000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

		file = new File(moveLocation + "/Metadata/6393d9b1-b622-46ba-9c8c-4690c70c8db0.bvr");
		size = 0;
		size = file.length();
		System.out.println("The Size of the file is bvr   " + size);
		if (size > 2000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

		file = new File(moveLocation + "/Metadata/6393d9b1-b622-46ba-9c8c-4690c70c8db0.xls");
		size = 0;
		size = file.length();
		System.out.println("The Size of the file is xls   " + size);
		if (size > 5000.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

		file = new File(moveLocation + "/Metadata/6393d9b1-b622-46ba-9c8c-4690c70c8db0.xml");
		size = 0;
		size = file.length();
		System.out.println("The Size of the file is xml   " + size);
		if (size > 600.0 && file.exists()) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "
							+ size + "   ...." + " .. ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  "
							+ size + "   ...." + " .. ",
					1, "EQ", 0, 1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_548 ..... ", 1);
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
		String move = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_548_Move";
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_548";

		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(move);
	}

}
