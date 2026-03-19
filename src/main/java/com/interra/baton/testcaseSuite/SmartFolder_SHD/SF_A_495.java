package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_495 {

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
		attributeMap.put("SCENARIO", "Verify on one content location: Verify that proper Error Should be Reported if Allowed Core Limit is less then Specified Core Limit in Smart Folder Pre QC filter");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_495");
		attributeMap.put("SVN_REVISION", "73483");
	}

	public SF_A_495(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_495 ..... ",

				1);

		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_495";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath + "/MXFStreams/2232.mxf", path);

		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);

		/**
		 * Adding the Pre QC condition
		 */
		TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
		TreeMap<String, String[]> innemap = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[] { "PREQC" });
		outermap.put("Basic Information", innemap);
		inneMap1.put("Content", new String[] { "Content Type", "is in", "Material eXchange Format" });
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[] { "Material eXchange Format (MXF) Test Plan", "4" });
		outermap.put("Perform this action", inneMap2);

		SmartFolder.accessSmartFolder().addPrePostQC(outermap, path, "Pre QC");

			outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"PREQC1"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Content", new String[]{"Content Type", "is in", "MP4 File"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("QC", new String[]{"Global Test Plan", "2"});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		

		
		ArrayList<String> list = new ArrayList<String>();
		list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list,"Pick up files which have been added in meantime");

		Browser.getBrowserInstance().delay(30);
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if (list.size() == 2 && list.contains("2232.mxf") && list.contains("Shakira.mp4")) {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : Baton schedule correct files from the Smart Folder. .........", 1, "EQ",
					1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1, "EQ", 0, 1);
			return;
		}
		
		
		
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToAdd = new ArrayList<String>();
		ColumnsToAdd.add("Cores");
		AddRemove.put("ADD", ColumnsToAdd);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		// For checking the core per task is 3
		
		int Cores = -1;
		int FileCol = -1;
		int reportflag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elem);
			FileCol = objTable.getColIdxOfHeader("File");
			Cores = objTable.getColIdxOfHeader("Cores");
			if (Cores > 0)
				break;
		}

		for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			Table objTable = new Table(elemObj);
			try {
				if (objTable.getCellInstance(0, FileCol).getText().equals("2232.mxf")
						&& objTable.getCellInstance(0, Cores).getText().equals("4")) {
					reportflag++;
				}
				if (objTable.getCellInstance(0, FileCol).getText().equals("Shakira.mp4")
						&& objTable.getCellInstance(0, Cores).getText().equals("2")) {
					reportflag++;
				}
			} catch (Exception e) {
			}

		}
		
		
		this.objBrowser.objTLM.addReport(
				" [Report::MonitorTask] : The File is Scheduled by Smart Folder according to the cores specified in main Checker.......", 1,
				"EQ", reportflag, 2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_495 ..... ", 1);

		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_495";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		
		try {
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		} catch (Exception e) {

		}
		
		TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Cores");
		AddRemove.put("Remove", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
		
	
	}
}
