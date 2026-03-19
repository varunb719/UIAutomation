package com.interra.baton.testcaseSuite.ContentLocation;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BC17 {

	/***********************
	 * Test case Attributes *
	 ***********************/
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "\"Verify that smart folder setting for \"\"Don't overwrite the files at destination during file transfer\"\" is working properly.\r\n" + 
				"-for Copy operation.for SAN location");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BC17");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_BC17(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Test case *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BC17", 1);
		String path = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC17" + File.separator+ "watch_1";
		TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Smart Folder Location is : " + path, 1);
		File dir = new File(path);
		/*** create multiple directories at the same time  ***/
		boolean successful = dir.mkdirs();
		if (successful) {
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Directories are now created.", 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create directories.", 1);
		}

		String copyLocation = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC17"+ File.separator + "play_1";
		File copydir = new File(copyLocation);
		TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Folder Location to copy files : " + copyLocation, 1);
		boolean flag2 = copydir.mkdir();
		if (flag2) {
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Play1 Folder was created successfully.", 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create Play1 Folder.", 1);
		}

		String copyreportLocation = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC17"+ File.separator + "quar_1";
		File copyreportdir = new File(copyreportLocation);
		TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Folder Location to copy reports : " + copyreportLocation, 1);
		boolean flag1 = copyreportdir.mkdir();
		if (flag1) {
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Quar1 Folder was created successfully.", 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Failed to create Quar1 Folder.", 1);
		}

		/*** Register SAN Content Location  ***/
		String SancontentLocArr =SuiteUtility.accessSuiteUtility().getXSANaddress();
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", SancontentLocArr);
		if (ContentLoc.accessContentLoc().isContentLocationExists(SancontentLocArr, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}

		SmartFolder.accessSmartFolder().DeleteAllSmartFolder();
		Browser.getBrowserInstance().delay(10);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/*** Change the Smart folder to Advance mode  ***/
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MXF/SF_E_079/10 minutes.mxf",path);

		TreeMap<String, String> set = new TreeMap<String, String>();
		TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> outermap1 = new TreeMap<String, TreeMap<Integer, TreeMap<String, String>>>();
		set.put("Don't overwrite the files at destination during file transfer", "ON");
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);

		/*** Adding the PreQC condition*/
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*.*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copyLocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MXF/10 minutes.mxf",copyLocation);

		/*** Now Click on Resume watching ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("10 minutes.mxf")) {
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1, "EQ",
					1, 1);
		} else {
			//TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...." + list, 1,
			//		"EQ", 0, 1);
		//	return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(30);
		File file = new File(copyLocation);
		double sizefile = file.listFiles()[0].length();
		TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Size of file "+ file.listFiles()[0].getName() + " is  ...." + file.listFiles()[0].length() + "...", 1);
		double sizefile1 = file.listFiles()[1].length();
		TLM.accessTLM().addReport(" [ REPORT | Smart Folder ] :MESS : Size of file "+ file.listFiles()[1].getName() + " is  ...." + file.listFiles()[1].length() + "...", 1);
		if (sizefile < sizefile1) {
			TLM.accessTLM().addReport(" Smart Folder Setting Don't overwrite the files at destination during file transfer is working fine for Copy operation ",1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("Smart Folder Setting Don't overwrite the files at destination during file transfer is working fine for Copy operation",1, "EQ", 0, 1);
		}
		String deletecreatedFolder = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "Test_BC17";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(deletecreatedFolder);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_BC17 ..... ", 1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		String[] contentLoc = { SuiteUtility.accessSuiteUtility().getXSANaddress() + "\\ on " + SuiteUtility.accessSuiteUtility().getSystemName() };
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
