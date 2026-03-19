package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_219 {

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
						"<Check that option to move/copy files are working properly..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_219");
		attributeMap
				.put("SVN_REVISION",
						"66689");
	}

	public SF_A_219(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_219 ..... ",
		
						1);
		
		
		
//		Home.accessHome().batonLogin("admin","admin", 1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		File f = new File(path+"/Temp");
		if(f.exists()){
		}
		else{
			f.mkdir();
		}
		
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
	    System.out.println("The file Path "+filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/DPX/duizendogen");
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/v5.0.1P3/J2C/1testtodelete",path+"/Temp");
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Video", new String[]{"Video Format","is in","J2C Video"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Video Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  
		  /**
			  * Post QC 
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
		   
			   
			   
			   
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.size()==1  && list.get(0).contains(".j2c")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::SmartFolder] : only one J2C file is getting picked in smart folders..................", 1,"EQ",1,1);
       
        }
	     else{     
	     this.objBrowser.objTLM
  		.addReport(" [Report::SmartFolder] : only one J2C file is getting picked in smart folders .......", 1,"EQ",0,1);
	     
	     return;
	     }
	     
	     
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
	   
	     int count = 0;
			while(count<30){
				
				List<String> originlist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				System.out.println("The value of the originlist   "+originlist  +" and the  size of the    originlist "+originlist.size() );
				System.out.println("The value of the movelist   "+movelist  +" and the  size of the    originlist "+movelist.size() );
				
				
				if(originlist.size()==0){
			    	if(!movelist.isEmpty()){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : only one J2C file is getting picked in smart folders...."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	else{
			    		
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : only one J2C file is getting picked in smart folders...."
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
	  				" [ REPORT | Smart Folder ] :MESS : only one J2C file is getting picked in smart folders...."
	  						 + " .. ", 1, "EQ", 0, 1);
	     
	     
	    
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_219 ..... ",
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
