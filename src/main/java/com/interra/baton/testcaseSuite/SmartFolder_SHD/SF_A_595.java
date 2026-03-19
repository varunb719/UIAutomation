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
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_595 {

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
						"<Verify that if we register smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_595, SF_A_517, SF_A_518");
		attributeMap
				.put("SVN_REVISION",
						"71928");
	}

	public SF_A_595(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_595 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String CopyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);
	    
	    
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
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","MP4 File"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  /*SF_A_517 - Start*/
		  		  
		  int result = SuiteUtility.accessSuiteUtility().verifyToastContent("Pre-QC Filter added successfully");
		  this.objBrowser.objTLM.addReport("MESS :Correct message appears when PREQC Filter is created ", 1,"EQ",result,1);
		  
		  /*SF_A_517 - End*/
		  
		  
		  
		  /**
		   * Now Disable Pre QC
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Disable Pre"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  SmartFolder.accessSmartFolder().enableDisableFilter(path, "Disable Pre", "Off","Pre QC");
		  
		  /**
		   * Now Post QC filter which is Disabled
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test Post"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{CopyLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /*SF_A_518 - Start*/
  		  
		  result = SuiteUtility.accessSuiteUtility().verifyToastContent("Post-QC Filter added successfully");
		  this.objBrowser.objTLM.addReport("MESS :Correct message appears when POST QC Filter is created ", 1,"EQ",result,1);
		  
		  /*SF_A_518 - End*/
		  
		  SmartFolder.accessSmartFolder().enableDisableFilter(path, "Test Post", "Off","Post QC");
		  /**
		   * Now Add the Post QC filter
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Post"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","MP4 File"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{CopyLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()!=1  && !list.get(0).equals("Shakira.mp4") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Only MP4 file has been scheduled.. ..", 1,"EQ",0,1);
	        	 return;
	        }
	       this.objBrowser.objTLM
    		.addReport("MESS :Only MP4 file has been scheduled...", 1,"EQ",1,1);
	        
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	       
	       int count = 0;
			while(count<30){
				
				List<String> originlist= new ArrayList<String>();
				List<String> defaultlist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				defaultlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(CopyLocation),"(.*)", "pattern");
				System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
				System.out.println("The value of the defaultlist list is   "+defaultlist  + "The size of the defaultlist list is   "+defaultlist.size());
				
				if(defaultlist.size()==1 && defaultlist.contains("Shakira.mp4")){
			    	if(originlist.size()==1   && originlist.contains("2232.mxf")){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same..............."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	else{
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same............."
			      						 + " .. ", 1, "EQ", 0, 1);
			    		return;
			    	}
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same......................"
	  						 + " .. ", 1, "EQ", 0, 1);
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_595 ..... ",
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
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	
	}

}
