package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_916 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	TreeMap<String, String[]> map1;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify on one content location: Verify that shortcuts can be scheduled via SF, and copy/move operation is happening properly if shortcut is placed at SAN and original file is placed at UNC location");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_916");
		attributeMap.put("SVN_REVISION","95167");
	}

	public SF_A_916(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for SF_A_916 .....",1);
		String TestDirpath = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "WatchDump"+File.separator+"SF_A_916";
		String CLPATH = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "WatchDump";
		File TestDir = new File(TestDirpath);
		/***  if the directory does not exist, create it  ***/
		try {
			if (!TestDir.exists()) {
				TestDir.mkdirs();
				TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  SF_A_916 Folder is now created.", 1);
			} else {
				TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder already created.", 1);
			}
		} catch (Exception error) {
			TLM.accessTLM().addReport(" [ MESS | executeTestcase ] :  Test Folder not created.", 1);
		}
		/***   Register the above created directory as Content Location     ***/
		map = new TreeMap<String, String>();
		map.put("Name *", "TestSANLocation");
		map.put("Location *", CLPATH);
		
		if (ContentLoc.accessContentLoc().isContentLocationExists(CLPATH, 1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location already exists", 1);
		} else {
			ContentLoc.accessContentLoc().registerContentLoaction("SAN", map, 1);
			Browser.getBrowserInstance().delay(5);
		}

		/*** Copy shortcut file from local to Shared  the shortcut file is being created from SAS storage***/
		String filePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "ShortCutsFile" + File.separator + "Err_Omkara - Shortcut.lnk";
		SuiteUtility.accessSuiteUtility().filecopy(filePath, TestDirpath);

		String copyReport_SF_A_916 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"copyReport_SF_A_916";
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(copyReport_SF_A_916);
		TreeMap<String, String[]> map = new TreeMap<String, String[]>();
		map.put("Path",new String[]{TestDirpath});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(TestDirpath);

		/*** Adding the Pre QC condition  ***/
		TreeMap<String, TreeMap<String,String[]>> outermap = new TreeMap<String, TreeMap<String,String[]>>();
		TreeMap<String, String[]> innemap  = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap1 = new TreeMap<String, String[]>();
		TreeMap<String, String[]> inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"PreQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,TestDirpath,"Pre QC");

		/***   Now Add Post QC   ***/
		outermap = new TreeMap<String, TreeMap<String,String[]>>();
		innemap  = new TreeMap<String, String[]>();
		inneMap1 = new TreeMap<String, String[]>();
		inneMap2 = new TreeMap<String, String[]>();
		innemap.put("Filter Name", new String[]{"POSTQC"});
		outermap.put("Basic Information", innemap);
		inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		outermap.put("Criteria selection:", inneMap1);
		inneMap2.put("Move", new String[]{copyReport_SF_A_916});
		outermap.put("Perform this action", inneMap2);
		SmartFolder.accessSmartFolder().addPrePostQC(outermap,TestDirpath,"Post QC");

		/*** Now Click on Resume watching    ***/
		ArrayList<String> list = new ArrayList<String>();
		list.add(TestDirpath);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		list.clear();
		list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		if(list.contains("Err_Omkara.mp3")){
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
		}
		else{
			TLM.accessTLM().addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag = MonitorTask.accessMonitorTask().getScheduledTask("Err_Omkara.mp3");
		TLM.accessTLM().addReport("[SF_A_916 ]: Original file is scheduled instead of Shortcut file ", 1, "EQ", flag, 1);
		String file = copyReport_SF_A_916+File.separator+"Err_Omkara - Shortcut.lnk";
		File f = new File(file); 
		TLM.accessTLM().addReport("[SF_A_916 ]: Shortcut is being copy instead of original file at UNC Location", 1, "EQ", f.exists()?1:0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for SF_A_916 ..... ",1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){

		}
		
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		String path = SuiteUtility.accessSuiteUtility().getXSANaddress() + File.separator + "WatchDump"+File.separator+"SF_A_916";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		String copyReport_SF_A_916 = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"copyReport_SF_A_916";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(copyReport_SF_A_916);
		
		/***    Delete SAN Content Location  ***/
		
		String s = map.get("Location *");
		String [] contentLoc={s+" on "+SuiteUtility.accessSuiteUtility().getSystemName()};
		ContentLoc.accessContentLoc().deleteConLocation(contentLoc, 1);
		
		
		String[] contentLocArr = { SuiteUtility.accessSuiteUtility().getXSANaddress() +File.separator+"WatchDump"+File.separator + "SF_A_916" };
		if (ContentLoc.accessContentLoc().isContentLocationExists(contentLocArr[0],1)) {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Content location still exists", 1);
			ContentLoc.accessContentLoc().deleteConLocation(contentLocArr, 1);
			TLM.accessTLM().addReport(" [ REPORT | cleanState ] : Content Location Removed. Successfully : ", 1);
		}
		/***  Delete Task.   ***/
		
	}
}