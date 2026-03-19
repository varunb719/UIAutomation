package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.commons.io.FileUtils;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_652 {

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
	String smartfolderID = "";

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the fragmented MP4 file is scheduled properly from Smart folder and move operation is working fine.");
		attributeMap.put("JIRA_ID", "CFO-354, BTN-39479");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_652");
		attributeMap.put("SVN_REVISION", "94856");
	}

	public SF_A_652(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_652 ..... ",

				1);
		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_652";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_652_move";

		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility()
				.directorycontentcopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/v6.1_P7_Fragmented_MPEGDASH/Taken3", path);
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		 TreeMap<String, TreeMap<String,String[]>> outermap= new
		 TreeMap<String, TreeMap<String,String[]>>();
		 TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		 TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		 TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		 innemap.put("Filter Name", new String[]{"PreQC"});
		 outermap.put("Basic Information", innemap);
		 inneMap1.put("Content", new String[]{"Content Type","is in","MPEG Dash File"});
		 outermap.put("Criteria selection:", inneMap1);
		 inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		 outermap.put("Perform this action", inneMap2);
		 SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		 /**
		 * Now Add Post QC
		 */
		 outermap= new TreeMap<String, TreeMap<String,String[]>>();
		 innemap= new TreeMap<String, String[]>();
		 inneMap1= new TreeMap<String, String[]>();
		 inneMap2= new TreeMap<String, String[]>();
		 innemap.put("Filter Name", new String[]{"POSTQC"});
		 outermap.put("Basic Information", innemap);
		 inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		 outermap.put("Criteria selection:", inneMap1);
		 inneMap2.put("Move", new String[]{moveLocation});
		 outermap.put("Perform this action", inneMap2);
		 SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		
		
		
		
		 /**
		 * After adDding Post QC Edit The Filter
		 */
		 outermap= new TreeMap<String, TreeMap<String,String[]>>();
		 TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
		 TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
		 inneMap5.put("PDF", new String[]{"With File","Detailed Report"});
		 inneMap5.put("XML", new String[]{"With File"});
		 inneMap5.put("XLS", new String[]{"With File","Detailed Report"});
		 inneMap5.put("BVR", new String[]{"With File"});
		 outermap.put("Copy Report", inneMap5);
		 SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");

		


		/* Now Click on Resume watching */
		ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		list.clear();
		Browser.getBrowserInstance().delay(600);
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("2b7d9a04-f8c4-48a2-b11c-4b0d72af3cc9.mpd")) {
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...." + list, 1, "EQ", 0, 1);
			return;

		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int count = 0;
		int flag = 0;
		while (count < 60) {

			List<String> originlist = new ArrayList<String>();
			originlist = SuiteUtility.accessSuiteUtility().searchFiles(new File(path), "(.*)", "pattern");

			List<String> moveList = new ArrayList<String>();
			moveList = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation), "(.*)", "pattern");

			if (originlist.size() == 0 && moveList.size() == 355) {
				flag = 1;
				break;
			}

			else {
				count += 1;
				Browser.getBrowserInstance().delay(10);
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS : All files have been moved with All reports" + " .. ", 1, "EQ", flag,
				1);

		SuiteUtility.accessSuiteUtility().validateReportsDumping("SHARED",
				moveLocation + "/2b7d9a04-f8c4-48a2-b11c-4b0d72af3cc9");

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_652 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {

		}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_652";
		String moveLocation = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_652_move";

		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation);
	}

}
