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

public class SF_A_599 {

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
				"Verify that if we register smart folder for the pre qc and post qc filter and given restriction for file properties> file size select dropdown “between” and size limit set as 5 to 10 “MB” then picked files from folders according to given input.");
		attributeMap.put("JIRA_ID", "BTN-39712");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_599");
		attributeMap.put("SVN_REVISION", "94856");
	}

	public SF_A_599(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * 
	 * @throws IOException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_599 ..... ",

				1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_599";
		
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);

		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path", new String[] { path });
		map.put("Name:", new String[] { "SmartFolderAutomation" });

		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/MP3/Node Specific/Urzu Urzu Durkut.mp3", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/MP3/Node Specific/Err_Omkara.mp3", path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/Baton Regression/BatonQA/StreamsforPriorityRegression/MP3/Node Specific/Main Hoon Don.mp3", path);
		SmartFolder.accessSmartFolder().registerSmartFolder(map);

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
		 inneMap1.put("File Properties", new String[]{"File Size","between","5","10","MB"});
		 outermap.put("Criteria selection:", inneMap1);
		 inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		 outermap.put("Perform this action", inneMap2);
		 SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		

		/* Now Click on Resume watching */
		ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		list.clear();

		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if (list.size() == 1 && list.get(0).equals("Err_Omkara.mp3")) {
			this.objBrowser.objTLM.addReport(" [Report::MonitorTask] : Correct File is scheduled when file size is between 5 and 10 MB.......",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] :Correct File is scheduled when file size is between 5 and 10 MB" + list, 1, "EQ", 0, 1);

		}


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_599 ..... ", 1);
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}

		try {
			SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		} catch (Exception e) {

		}

		String path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "/BatonDump/WatchDump/SF_A_599";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	}

}
