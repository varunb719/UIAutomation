package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_198 {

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
						"<Verify that Baton is able to scheudle Canopus format file from smart folder..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_198");
		attributeMap
				.put("SVN_REVISION",
						"72262");
	}

	public SF_A_198(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_198 ..... ",
		
						1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","Audio Video Interleaved File"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Video Interleaved (AVI) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  
		  /**
		   * Now Click on Resume watching 
		   */
		   
		   String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/AVIStreams/CanopusHQ/HQX-HighQuality.avi",path);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/ASFStreams/WMA/test1_WMA_40_v2_5kbps_8kHz_1.asf",path);
		   
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       
	     if(list.size()==1 && list.contains("HQX-HighQuality.avi")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] :Correct File is Processed ........", 1,"EQ",1,1);
        	 
        }
	     else{
	     this.objBrowser.objTLM
  		.addReport(" [Report::MonitorTask] : Correct File is Processed ........", 1,"EQ",0,1);
	     return;
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
	     Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("HQX-HighQuality.avi");
	     System.out.println("The value under window data  "+windowdata);
	     if(windowdata.isEmpty()){
	    	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] :Verification Report successfully open in a new window .......", 1,"EQ",0,1);
	     return;
	     }
	
	     this.objBrowser.objTLM
  		.addReport(" [Report::MonitorTask] :Verification Report successfully open in a new window .......", 1,"EQ",1,1);
	
	
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_198 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
