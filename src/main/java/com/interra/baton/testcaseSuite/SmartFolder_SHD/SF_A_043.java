package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_043 {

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
		attributeMap
				.put("SCENARIO",
						"<Verify that Baton will not scan anything if user put some smart folder from being watched to idle and again put as being watched.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_043");
		attributeMap
				.put("SVN_REVISION",
						"66225");
	}

	public SF_A_043(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_043 ..... ",
		
						1);
//		Home.accessHome().batonLogin("admin","admin", 1);
		/**
		 * Register Smart Folder
		 *
		 */
	     	TreeMap<String, TreeMap<String, String[]>> map= new TreeMap<String, TreeMap<String,String[]>>();
	     	TreeMap<String, String[]> inneMap= new TreeMap<String, String[]>();
			TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
			inneMap.put("Path", new String[]{SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1"});
			inneMap.put("Name:", new String[]{"Seetting Smart Folder"});
			inneMap.put("Description:", new String[]{"description of the smaret folder is first out"});
			map.put("Basic Information", inneMap);
			inneMap1.put("File Name:", new String[]{"matches","*.*"});
			inneMap1.put("QC with Test Plan:", new String[]{"Audio Test Plan"});
			inneMap1.put("Priority:", new String[]{"Immediate"});
			map.put("Pre-QC Filters", inneMap1);
		SmartFolder.accessSmartFolder().registerSmartFolderWithSettings(map);
//        String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
//        System.out.println("The toaster message is   "+s);
        //Resume Watching
        ArrayList<String> list= new ArrayList<String>();
        list.add(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
        SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
        //Copy Stream
        SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Err_Omkara.mp3", SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
        list.clear();
        list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
        System.out.println("the value under the list is   "+list);
        if(list.isEmpty()){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1,"EQ",0,1);
        	 return;
        }
        
       MonitorTask.accessMonitorTask().waitForTaskFinished();
      MonitorTask.accessMonitorTask().adminAction("Delete All Tasks");
      //Now Again Go to suspend watching
      list.clear();
      list.add(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
      SmartFolder.accessSmartFolder().smartFolderSuspendWatching(list);
      //Copy a file  
      SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/13033b03.mp3",SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
      list.clear();
//      Browser.getBrowserInstance().delay(180);
      list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
      System.out.println("the value after Suspend watching the list is   "+list);
      if(list.isEmpty()){
    	  this.objBrowser.objTLM.addReport(
  				" [ REPORT | Setting ] : No file is scheduled when smart folder is on Suspend State ......"
  						 + " .. ", 1, "EQ", 1, 1);
      	 
      }
      else{
      this.objBrowser.objTLM.addReport(
				" [ REPORT | Setting ] : Button �Resume Watching/Suspend Watching� is working properly......"
						 + " .. ", 1, "EQ", 0, 1); 
      }
      
      //AGain resuming the Smart Folder
      list.clear();
      list.add(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
      SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
      SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MP3/Main Hoon Don.mp3",SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
      list.clear();
      //Now Going to monitor task 
      list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
      MonitorTask.accessMonitorTask().waitForTaskFinished();
      if(list.size()==2 && list.contains("13033b03.mp3") && list.contains("Main Hoon Don.mp3")){
    	  this.objBrowser.objTLM.addReport(
    				" [ REPORT | Smart Folder ] : Baton will not scan anything if user put some smart folder from being watched to idle and again put as being watched......"
    						 + " .. ", 1, "EQ", 1, 1);
        	   return;
      }
      this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] : Baton will not scan anything if user put some smart folder from being watched to idle and again put as being watched......"
						 + " .. ", 1, "EQ", 0, 1);
	}
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_043 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1");
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
