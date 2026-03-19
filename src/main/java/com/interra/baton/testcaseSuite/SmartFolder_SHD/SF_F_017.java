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

public class SF_F_017 {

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
		attributeMap.put("SCENARIO","Verify on one content location: Verify that Virtual Smart Folder works according to output of contentinfo.Smart folder having 3 Process operations under same action.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_F_017");
		attributeMap.put("SVN_REVISION", "66598");
	}

	public SF_F_017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_017 ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17_copy";
		String copy2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17_copy2";
		String copy3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17_copy3";
		String copyReport2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_F_17_copyReport2";
		String copyReport3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_F_17_copyReport3";


		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy);
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy2);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy3);
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReport2);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReport3);

		
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/whenever.mp4", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/example.mxf", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/GXFStreams/Profile.gxf", path);
		
		
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_17_1" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_17_1" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Video Format", "is in", "MPEG-4 (Part 2) Video" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_17_1" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Video", new String[] { "Video Format", "is in", "MPEG-4 (Part 2) Video" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		
		
//		Creating Virtual Folder 2 
		
		map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_17_2" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_17_2" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[] { "Number of Audio tracks", "is", "2" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Global Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_17_2" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[] { "Number of Audio tracks", "is", "2" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy2 });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		
		/**
		 * After adDding Post QC Edit The Filter
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { copyReport2, "Detailed Report" });
		inneMap5.put("XML", new String[] { copyReport2 });
		inneMap5.put("XLS", new String[] { copyReport2, "Detailed Report" });
		inneMap5.put("BVR", new String[] { copyReport2 });
		outermap.put("Copy Report", inneMap5);
		outermap.put("VirtualSmartFolder", innemap4);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "POSTQC");

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		
//		Creating Virtual Folder 3 
		
		map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "Virtual_SF_17_3" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_17_3" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "Virtual_SF_17_3" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy3 });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");
		
		
		/**
		 * After adDding Post QC Edit The Filter
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		inneMap5 = new TreeMap<String, String[]>();
		inneMap5.put("PDF", new String[] { copyReport3, "Detailed Report" });
		inneMap5.put("XML", new String[] { copyReport3 });
		inneMap5.put("XLS", new String[] { copyReport3, "Detailed Report" });
		inneMap5.put("BVR", new String[] { copyReport3 });
		outermap.put("Copy Report", inneMap5);
		outermap.put("VirtualSmartFolder", innemap4);
		SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap, path, "POSTQC");

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });
		

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[] {"File Name","matches","*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Process", new String[] { "Virtual_SF_17_1", "Virtual_SF_17_2", "Virtual_SF_17_3" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");
		
		/**
		 * Now Click on Resume watching
		 */
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,
				"Pick up files which have been added in meantime");

		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 3) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1, "EQ", 0, 1);
			
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		int count = 0;
		int flag = 0;
		while (count < 30) {

			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");
			List<String> listCopyVirtualSmartFOlder1 = new ArrayList<String>();
			listCopyVirtualSmartFOlder1 = SuiteUtility.accessSuiteUtility().searchFiles(new File(copy), "(.*)", "pattern");
			List<String> listCopyVirtualSmartFOlder2 = new ArrayList<String>();
			listCopyVirtualSmartFOlder2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(copy2), "(.*)", "pattern");
			List<String> listCopyVirtualSmartFOlder3 = new ArrayList<String>();
			listCopyVirtualSmartFOlder3 = SuiteUtility.accessSuiteUtility().searchFiles(new File(copy3), "(.*)", "pattern");
			List<String> listCopyReportVirtualSmartFOlder2 = new ArrayList<String>();
			listCopyReportVirtualSmartFOlder2 = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReport2), "(.*)", "pattern");
			List<String> listCopyReportVirtualSmartFOlder3 = new ArrayList<String>();
			listCopyReportVirtualSmartFOlder3 = SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReport3), "(.*)", "pattern");
			
			if (originlist.size() == 3 && listCopyVirtualSmartFOlder1.size()==1  && listCopyVirtualSmartFOlder2.size()==1  && listCopyVirtualSmartFOlder3.size()==1 && listCopyReportVirtualSmartFOlder2.size()==4
					&& listCopyReportVirtualSmartFOlder3.size()==4) {
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : All Virtual Smart Folders created are working fine" + " .. ", 1, "EQ", flag, 1);

		
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReport2+"/Profile");
		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED", copyReport3+"/example");
		
		
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_017 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_17_1");
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_17_2");
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_17_3");

		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17_copy";
		String copy2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17_copy2";
		String copy3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_17_copy3";
		String copyReport2 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_F_17_copyReport2";
		String copyReport3 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()
				+ "/BatonDump/WatchDump/SF_F_17_copyReport3";
		
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copy);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copy2);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReport2);

		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copy3);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReport3);
		
	}

}
