package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_353 {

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
						"<Verify that the deletion of files works fine for Mpeg DASH files..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_353");
		attributeMap
				.put("SVN_REVISION",
						"67044");
	}

	public SF_A_353(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_353 ..... ",	1);
		
//		Home.accessHome().batonLogin("admin","admin", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Folders.accessFolders().addPatternExtension("jpg", "Extension");
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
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
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"MPEG-2 Transport Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Delete", new String[]{});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  ///192.168.4.150\Data1\TestStreams\QTReferenceStreams\SunUp
		  
		  ////192.168.4.85
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  
		  String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		    System.out.println("The file Path "+filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete");
			SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash/BTN-10395/DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete", path);
		  SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/DASH_vod_ss.mpd");
			
			ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		list.clear();
		Browser.getBrowserInstance().delay(60);
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.size()==1 && list.contains("DASH_vod.mpd")){
       	 this.objBrowser.objTLM
    		.addReport(" [Report::SmartFolder] : Files are not getting Schedule..................", 1,"EQ",1,1);
      
       }
	     else{
	     this.objBrowser.objTLM
 		.addReport(" [Report::SmartFolder] : Files are not getting Schedule..................", 1,"EQ",0,1);
	     return;
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
		 int count = 0;
			while(count<30){
				
				List<String> originlist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
			    	if(originlist.size()==7  && !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vod.mpd")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodaudio_Track7.m4a")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodaudio_Track8.m4a")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodvideo_Track1.m4v")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodvideo_Track2.m4v")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodvideo_Track3.m4v")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodvideo_Track4.m4v")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodvideo_Track5.m4v")
			    			&& !originlist.contains("DASH_HD_SPE_international_the_trailer_US_07_59_49_Incomplete/DASH_vodvideo_Track6.m4v")){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Delete operation.............."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Delete operation......................"
	  						 + " .. ", 1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_353 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		ArrayList<String> list1= new ArrayList<String>();
		list1.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list1);
	}
}
