package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_409 {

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
						"<Verify that file is picked and scheduled properly from Smart Folder if Post-QC filter is set. -if Number of Audio tracks is greater than given value.......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_409");
		attributeMap
				.put("SVN_REVISION",
						"67181");
	}

	public SF_A_409(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_409 ..... ",
		
						1);
		
//		Home.accessHome().batonLogin("admin","admin", 1);
		
		ArrayList<String> ext = new ArrayList<>();
		ext.add("jpg");
		Folders.accessFolders().addIgnoredFileExtension(ext);
				
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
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
		  inneMap2.put("QC", new String[]{"Global Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		 
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Audio", new String[]{"Number of Audio tracks","greater than","4"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  
		  ///192.168.4.150\Data1\TestStreams\QTReferenceStreams\SunUp
		  
		  ////192.168.4.85
		  /**
		   * Now Click on Resume watching 
		   */
		  
		   String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
			
			  /**
			   */
			  SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/MPEGDash/BTN-7168/SPE_The_International_Trailer", path);
			  String allfilePath=SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			  SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/GXFStreams/Profile.gxf", path);
			  SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/GXFStreams/testKO.gxf",path);
		      SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/MXFStreams/TIBA/SF/SEND/PR077757.mxf",path);
		     SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/SDtoHDupconversion/betv_sd.mov",path);
			  
		     //Delete Some Files Trailer__ss.mpd is currupted
				SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Trailer__ss.mpd");
		     
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		Browser.getBrowserInstance().delay(120);
		list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.contains("PR077757.mxf")&& list.contains("testKO.gxf")&& list.contains("betv_sd.mov") && list.contains("Trailer_.mpd")
	    		 && list.contains("Profile.gxf")){
       	 this.objBrowser.objTLM
    		.addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);
      
       }
	     else{
	     this.objBrowser.objTLM
 		.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
	     return;
	     }
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
	     int count = 0;
			while(count<30){
				List<String> originlist2= new ArrayList<String>();
				originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				System.out.println("The Original; list is   "+originlist2+"   and the size is   "+originlist2.size());
				List<String> originlist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				
				if( originlist.size()==1 && originlist.contains("PR077757.mxf") && !originlist2.contains("PR077757.mxf")){
			    	
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : Move operation is working fine....."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Move operation is working fine....."
	  						 + " .. ", 1, "EQ", 0, 1);
	    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_409 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		ArrayList<String> ext = new ArrayList<>();
		ext.add("jpg");
		Folders.accessFolders().deleteIgnoredFileExtension(ext);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
}
