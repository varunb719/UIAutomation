package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_E_096 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that smart folder setting for Don't overwrite the files at destination during file transfer is working properly.-for Virtual Smartfolder.for Copy operation.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_096");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public SF_E_096(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_E_096..... ",

				1);

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_E_096";
		String copylocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_096_copy";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_096_copyReport";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copylocation);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReportLocation);

		String filePath = SuiteUtility.accessSuiteUtility().getSharedLocationPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MXF/SF_E_079/10 minutes.mxf",
				path);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_E_96" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_E_96" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_E_96" });
		outermap.put("VirtualSmartFolder", innemap4);

		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copylocation });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { copyReportLocation, "Detailed Report" });
		inneMap5.put("XML", new String[] { copyReportLocation });
		inneMap5.put("XLS", new String[] { copyReportLocation, "Detailed Report" });
		inneMap5.put("BVR", new String[] { copyReportLocation });
		outermap.put("Copy Report", inneMap5);
		outermap.put("VirtualSmartFolder", innemap4);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "POSTQC");

		TreeMap<String, String> set = new TreeMap<String, String>();
		TreeMap<String, TreeMap<Integer, TreeMap<String, String>>> outermap1 = new TreeMap<String, TreeMap<Integer, TreeMap<String, String>>>();
		set.put("Don't overwrite the files at destination during file transfer", "ON");
		set.put("VirtualSmartFolder", "Virtual_SF_E_96");
		SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/BatonDump/TestStreams/MXF/10 minutes.mxf",
				copylocation);

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] { "File Name", "matches", "*" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual_SF_E_96" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		/**
		 * Clone the Smart Folder
		 */

		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if (list.size() == 1 && list.contains("10 minutes.mxf")) {
			this.objBrowser.objTLM.addReport(" [Report::SmartFolder] : Correct files has been scheduled...............",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::SmartFolder] : Correct files has been scheduled.....   " + list + ".................", 1,
					"EQ", 0, 1);
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		int flag = 0;
		while (count < 30) {
			List<String> originlist2 = new ArrayList<String>();
			originlist2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(copylocation), "(.*)", "pattern");
			List<String> listReports = new ArrayList<String>();
			listReports = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReportLocation), "(.*)",
					"pattern");
			if (originlist.size() == 2 && originlist2.size() == 1 && listReports.size() == 4) {

				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}

		// Now check for the size of report
		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : File has been copied to destination  ", 1,
				"EQ", flag, 1);

		File file = new File(copylocation);

		double sizefile = file.listFiles()[0].length();

		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Size of file "
				+ file.listFiles()[0].getName() + " is  ...." + file.listFiles()[0].length() + "...", 1);
		double sizefile1 = file.listFiles()[1].length();

		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : Size of file "
				+ file.listFiles()[1].getName() + " is  ...." + file.listFiles()[1].length() + "...", 1);
		if (sizefile < sizefile1) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : S/F Setting Dont OverWrite File is working fine for for Copy Operation in PREQC filter ",
					1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(

					" [ REPORT | Smart Folder ] :MESS :S/F Setting Dont OverWrite File is working fine for for Copy Operation in PREQC filter  ",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_E_088..... ", 1);
		/** Delete Task. */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_E_096";
		String copylocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_096_copy";
		String copyReportLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_E_096_copyReport";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copylocation);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReportLocation);
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolder();
		} catch (Exception e) {

		}
		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {
		}

		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_E_96");
	}
}
