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

public class SF_E_037 {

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
						"<Verify that a new setting 'Retain Smart Folder structure' has been added in settings tab of smart folder while registering it and on enabling/ disabliing it desired behaviour is shown on fresh installation.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_E_037");
		attributeMap
				.put("SVN_REVISION",
						"66598");
	}

	public SF_E_037(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_037 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
	    
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	 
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
		  innemap.put("Filter Name", new String[]{"MovePREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","MPEG Dash File"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"MovePREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("QC Options", new String[] { "Verification Result", "is in", "Success","Failure" });
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{move});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
       
		  File f= new File(path+"/Temp1");
		  if(!f.exists()){
			  f.mkdir();
		  }
		  f= new File(path+"/Temp1/Temp2");
		  if(!f.exists()){
			  f.mkdir();
		  }
		  /**
		   * No need to Check Retain smart Folder as it is disable state by default
		   */
		   SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/MPEG-Dash/SPE_The_International_Trailer",path+"/Temp1");
		   SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/MPEG-Dash/TEST_CASE_2A",path+"/Temp1/Temp2");
		   
		   
		   //Delete Some Files Trailer__ss.mpd is currupted
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer__ss.mpd");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer_0.jpg");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer_15.jpg");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer_30.jpg");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer_45.jpg");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer_60.jpg");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Trailer_75.jpg");
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Temp2/SNE_DASH_CASE_2A_SD_REVISED_NONSony.mpd");
		  
		  
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		Browser.getBrowserInstance().delay(90);
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       
	  MonitorTask.accessMonitorTask().waitForTaskFinished();
	  
	  
	  int count = 0;
		while(count<30){
			
			List<String> originlist= new ArrayList<String>();
			List<String> defaultlist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			defaultlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(move),"(.*)", "pattern");
			System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
			System.out.println("The value of the defaultlist list is   "+defaultlist  + "The size of the defaultlist list is   "+defaultlist.size());
			
			if(defaultlist.size()!=0  && defaultlist.contains("SNE_DASH_CASE_2A_SD_REVISED_SONY.mpd") && defaultlist.contains("Trailer_video_Track 6.m4v") ){
		    	if(!originlist.contains("Trailer_video_Track 3.m4v")){
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same................."
		      						 + " .. ", 1, "EQ", 1, 1);
		    		break;
		    	}
		    	else{
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same..............."
		      						 + " .. ", 1, "EQ", 0, 1);
		    	}
			}
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1/Temp2");
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path+"/Temp1");
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
		 f= new File(path+"/Temp1");
		  if(!f.exists()){
			  f.mkdir();
		  }
		  f= new File(path+"/Temp1/Temp2");
		  if(!f.exists()){
			  f.mkdir();
		  }
		  
		  TreeMap<String, String> set=new TreeMap<String, String>();
			TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> map1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
			set.put("Retain Smart Folder structure","ON");
		  
			SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, map1);
			 SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/MPEG-Dash/TEST_CASE_3B",path+"/Temp1/Temp2");
				Browser.getBrowserInstance().delay(90);
			     list.clear();
			     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
			       
			  MonitorTask.accessMonitorTask().waitForTaskFinished();
			  
			 count = 0;
				while(count<30){
					
					List<String> originlist= new ArrayList<String>();
					List<String> defaultlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					defaultlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(move+"/Temp1/Temp2"),"(.*)", "pattern");
					System.out.println("The value of the original list is   in second loop"+originlist  + "The size of the original list is   "+originlist.size());
					System.out.println("The value of the defaultlist list is in second loop  "+defaultlist  + "The size of the defaultlist list is   "+defaultlist.size());
					
					if(defaultlist.size()!=0 ){
				    	if(  originlist.size()==0 ){
				    		this.objBrowser.objTLM.addReport(
				      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same................."
				      						 + " .. ", 1, "EQ", 1, 1);
				    		break;
				    	}
				    	else{
				    		this.objBrowser.objTLM.addReport(
				      				" [ REPORT | Smart Folder ] :MESS :smart folder for the pre qc and postqc filters and disable check for the same then filter restriction not executed for the same..............."
				      						 + " .. ", 1, "EQ", 0, 1);
				    		count+=1;
				    		Browser.getBrowserInstance().delay(10);
				    	}
					}
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
			  
				
			f=new File(move+"/Temp1/Temp2");
			if(f.exists()){
				this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS :Same Structure is formed as in smart folder................"
	      						 + " .. ", 1, "EQ", 1, 1);
				return;
			}
			else{
				this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS :Same Structure is formed as in smart folder................"
	      						 + " .. ", 1, "EQ", 0, 1);
			}
				
				
	}		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_037 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		  String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		  SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
	}

}
