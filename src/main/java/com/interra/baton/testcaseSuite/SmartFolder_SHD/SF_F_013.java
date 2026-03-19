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

public class SF_F_013 {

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
				"Verify that Virtual Smart Folder works according to output of contentinfo.-parameters Content Type , Resolution.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_F_013");
		attributeMap.put("SVN_REVISION", "66598");
	}

	public SF_F_013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_013 ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_13";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_13_copy";
		String copyMainSmartFolder = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_13_copyMainSmartFolder";
		String copyReport = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_F_13_copyReport";

		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReport);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyMainSmartFolder);

		
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Netflix/E320103DSizzle_Trailer-3D720.MP4", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/GXFStreams/Profile.gxf", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/MOV/AppleProRES/aceofbase.mp4_422_1280_720_60p_48khz.mov", path);
		
		
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_13" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMapQC = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_13" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_13" });
		outermap.put("VirtualSmartFolder", innemap4);
		
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Resolution", "is in", "720p HD (1280x720)" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		/**
		 * After adDding Post QC Edit The Filter
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { copyReport, "Detailed Report" });
		inneMap5.put("XML", new String[] { copyReport });
		inneMap5.put("XLS", new String[] { copyReport, "Detailed Report" });
		inneMap5.put("BVR", new String[] { copyReport });
		outermap.put("Copy Report", inneMap5);
		outermap.put("VirtualSmartFolder", innemap4);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "POSTQC");

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);

		/**
		 * Adding the Pre QC condition
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		inneMapQC = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "MP4 File", "General eXchange Format" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual_SF_13" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("QC", new String[] { "Global Test Plan" });
		outermap.put("Perform these actions", inneMap5);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "PREQC");
		

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();

		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "General eXchange Format", "MP4 File" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copyMainSmartFolder });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 5) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1, "EQ", 0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		int flag = 0;
		while (count < 30) {

			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> listCopyVirtualSmartFOlder = new ArrayList<String>();
			listCopyVirtualSmartFOlder = SuiteUtility.accessSuiteUtility().searchFiles(new File(copy), "(.*)", "pattern");
			List<String> listMainSmartFolder = new ArrayList<String>();
			listMainSmartFolder = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyMainSmartFolder), "(.*)", "pattern");
			
			
			if (originlist.size() == 3 && listCopyVirtualSmartFOlder.size()==2 && listMainSmartFolder.size()==3) {

				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Report has been dumped to target folder" + " .. ", 1, "EQ", flag, 1);

		
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReport+"/aceofbase.mp4_422_1280_720_60p_48khz");
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReport+"/E320103DSizzle_Trailer-3D720");
		
		
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_046 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_13");

		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_13";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_13_copy";
		String copyMainSmartFolder = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_13_copyMainSmartFolder";
		String copyReport = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_F_13_copyReport";
		
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copy);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyMainSmartFolder);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReport);
		
	}

}
