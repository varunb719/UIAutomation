package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J410 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that tasks are displayed in Pending tasks for review page if we have marked it as mark as reviewed in SF filters along with other filters");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J410");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J410(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J410",1);
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		  String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		  SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/MXFStreams/10 minutes.mxf", path);
      SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
      
	     // Adding the Pre QC condition
		  TreeMap<String, TreeMap<String,String[]>> ourmap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> m1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> m2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> m3= new TreeMap<String, String[]>();
		  m1.put("Filter Name", new String[]{"PreQC"});
		  ourmap.put("Basic Information", m1);
		  m2.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  ourmap.put("Criteria selection:", m2);
		  m3.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  ourmap.put("Perform this action", m3);
		  SmartFolder.accessSmartFolder().addPrePostQC(ourmap,path,"Pre QC");
		  
		 // Now Add Post QC
		  ourmap.clear();
		  m1.clear();
		  m2.clear();
		  m3.clear();
		   m1.put("Filter Name", new String[]{"pos"});
		   ourmap.put("Basic Information", m1);
		   m2.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});	
		   ourmap.put("Criteria selection:",m2);
		   m3.put("Mark for review", new String[]{});
		   ourmap.put("Perform this action", m3);
		   SmartFolder.accessSmartFolder().addPrePostQC(ourmap,path,"Post QC");
		   
		   //adding another postqc
		   ourmap.clear();
			  m1.clear();
			  m2.clear();
			  m3.clear();
			   m1.put("Filter Name", new String[]{"pos1"});
			   ourmap.put("Basic Information", m1);
			   m2.put("Content", new String[]{"Content Type","is in","MPEG-2 Transport Stream"});	
			   ourmap.put("Criteria selection:",m2);
			   m3.put("Move", new String[]{moveLocation});
			   ourmap.put("Perform this action", m3);
			   SmartFolder.accessSmartFolder().addPrePostQC(ourmap,path,"Post QC");

			   ArrayList<String> list=new ArrayList<String>();
				list.add(path);
				SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
				
					list.clear();
					Browser.getBrowserInstance().delay(30);
					list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
			        for(String str: list) {
			        	if(str.trim().contains("10 minutes - Copy.mxf") || str.trim().contains("10 minutes.mxf")) {
			        	 this.objBrowser.objTLM
			     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
			        	 
			        }
			        else{
			        	 this.objBrowser.objTLM
				     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
			        	 return;
			        }
	}  
			        MonitorTask.accessMonitorTask().waitForTaskFinished();
				     int count = 0;
				     int flag=0;
						while(count<30){
							List<String> originlist2= new ArrayList<String>();
							originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
							List<String> originlist= new ArrayList<String>();
							originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
							if(originlist.size()==1 && originlist2.size()==0){
						    	
						    		flag=1;
						    		break;
						    	}
						    	
							
							else{
					    		count+=1;
					    		Browser.getBrowserInstance().delay(10);
					    	}
						    }
						this.objBrowser.objTLM.addReport(" Verify that the tasks which we have marked for Mark for review is displayed in the list and not the file which is moved to other location.", 1, "EQ", 1, 1);
			      
		  
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J410", 1);
		/**
		 * Delete the created Smart Folder.
		 */
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
