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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_015 {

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
				"Verify on one content location: Verify that Virtual Smart Folder works according to output of contentinfo.-for unicode characters");
		attributeMap.put("JIRA_ID", "BTN-39654");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_015");
		attributeMap.put("SVN_REVISION", "66598");
	}

	public SF_F_015(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_F_015 ..... ",

				1);
		/**
		 * Register Smart Folder
		 *
		 */
		
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_15_축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_15_copy_축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó";

		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copy);
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/whenever.mp4", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/GXFStreams/Profile.gxf", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
		
		
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Name", new String[] { "축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó" });
		map.put("Description", new String[] { "Virtual Smart Folder" });
		SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);

		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> innemap4 = new TreeMap<String, String[]>();

		innemap4.put("NameVirtualSF", new String[] { "축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[]{"Number of Audio tracks","is","2"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "AllFormatTestPlan" });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

		outermap = new TreeMap<String, TreeMap<String, String[]>>();
		innemap = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap4 = new TreeMap<String, String[]>();
		innemap4.put("NameVirtualSF", new String[] { "축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó" });
		outermap.put("VirtualSmartFolder", innemap4);
		innemap.put("Filter Name", new String[] { "POSTQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Audio", new String[]{"Number of Audio tracks","is","2"});	
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Copy", new String[] { copy });
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Post QC");

		
		

		map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);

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
		inneMap2.put("Process", new String[] { "축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó" });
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
		if (list.size() == 1) {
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
			
			if (originlist.size() == 3 && listCopyVirtualSmartFOlder1.size()==1 ) {
				flag = 1;
				break;
			} else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :Copy operation is working fine when everything is in UNICODE characters" + " .. ", 1, "EQ", flag, 1);

		
		
		
		}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_F_015 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		try{
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó");
		}
		catch(Exception e){
			
		}

		/** Delete Task. */
		
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_15_축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó";
		String copy = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_F_15_copy_축하 해요ÆªÈßÇªÝ£¹¥¹§íê«ã§ÑÐ«Ó";		
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copy);
		
	}

}
