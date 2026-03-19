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

public class SF_F_052 {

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
				.put("SCENARIO","Verify setting Retain Smart Folder structure for Virtual Smart Folder.-if this setting is disabled.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_052");
		attributeMap
				.put("SVN_REVISION",
						"66598");
	}

	public SF_F_052(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_052 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
	    String dest_virtual = SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
	    
	    String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
	    
	    TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_52"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	    
		
		    
		    TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
			
			  		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_52"});
					outermap.put("VirtualSmartFolder", innemap4);
					innemap.put("Filter Name",new String[]{"PREQC"} );
					outermap.put("Basic Information", innemap);
					 inneMap1.put("Content", new String[]{"Content Type","is in","M3U8"});
					outermap.put("Criteria selection:", inneMap1);
					inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
					outermap.put("Perform this action", inneMap2);
				    SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		    
				    outermap= new TreeMap<String, TreeMap<String,String[]>>();
					  innemap= new TreeMap<String, String[]>();
					  inneMap1= new TreeMap<String, String[]>();
					  inneMap2= new TreeMap<String, String[]>();
					  innemap4= new TreeMap<String, String[]>();
					  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_52"});
					  outermap.put("VirtualSmartFolder", innemap4);
					  innemap.put("Filter Name",new String[]{"POSTQC"});
					  outermap.put("Basic Information", innemap);
					  inneMap1.put("Content", new String[]{"Content Type","is in","M3U8"});
					  outermap.put("Criteria selection:", inneMap1);
					  inneMap2.put("Copy", new String[]{dest_virtual});
					  outermap.put("Perform this action", inneMap2);
					  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		    
		    
					  map= new TreeMap<String, String[]>();
					  map.put("Path",new String[]{path});
					  map.put("Name:",new String[]{ "SmartFolderAutomation"});
						
	
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		
		
	    
	    /**
	     * Adding the Pre QC condition
	     */
		 outermap= new TreeMap<String, TreeMap<String,String[]>>();
		 innemap= new TreeMap<String, String[]>();
		 inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Process", new String[]{"Virtual_SF_52"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  /**
		   * No need to Check Retain smart Folder as it is disable state by default
		   */
		  SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+File.separator+"Baton Regression"+File.separator+"BatonQA"+File.separator+"StreamsforPriorityRegression"+File.separator+"PackageFormat"+File.separator+"v5.0.2_streams"+File.separator+"Nested_HLS"+File.separator+"CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p", path );
		   File oldFile=new File(path+File.separator+"stream-6-3000000"+File.separator+"frag-31___test.ts");
			File newFile=new File(path+File.separator+"stream-6-3000000"+File.separator+"frag-31.ts");
			if(oldFile.renameTo(newFile)){
				 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File name is changed   .......", 1,"EQ",1,1);
			}
			else{
				 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File name is changed  .......", 1,"EQ",0,1);
			}
		   
		   
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		  SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.size()==1 && list.get(0).equals("CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p.m3u8")){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1,"EQ",1,1);
        	 
        }
        else{
        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Virtual Smart Folder .......", 1,"EQ",0,1);
        	 return;
        }
	  MonitorTask.accessMonitorTask().waitForTaskFinished();
	  
	  
	  
	  int count = 0;
	  int flag =0;
		while(count<30){
			
			List<String> originlist= new ArrayList<String>();
			List<String> originlist_copyreport= new ArrayList<String>();
			List<String> originlist1= new ArrayList<String>();
			List<String> originlist2= new ArrayList<String>();
			List<String> originlist3= new ArrayList<String>();
			List<String> originlist4= new ArrayList<String>();
			List<String> originlist5= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(dest_virtual+File.separator+"stream-1-109952"),"(.*)", "pattern");
			originlist1=SuiteUtility.accessSuiteUtility().searchFiles(new File(dest_virtual+File.separator+"stream-2-229952"),"(.*)", "pattern");
			originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(dest_virtual+File.separator+"stream-3-480000"),"(.*)", "pattern");
			originlist3=SuiteUtility.accessSuiteUtility().searchFiles(new File(dest_virtual+File.separator+"stream-4-990000"),"(.*)", "pattern");
			originlist4=SuiteUtility.accessSuiteUtility().searchFiles(new File(dest_virtual+File.separator+"stream-5-1800000"),"(.*)", "pattern");
			originlist5=SuiteUtility.accessSuiteUtility().searchFiles(new File(dest_virtual+File.separator+"stream-6-3000000"),"(.*)", "pattern");
			
			
			if( originlist5.size()==32  && originlist.size()==32 && originlist1.size()==32 && originlist2.size()==32 && originlist3.size()==32 && originlist4.size()==32 && originlist.size()==32 ){
		    		
		    		flag=1;
		    		break;
			}
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
				
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :setting Retain Smart Folder structure for Virtual Smart Folder should work fine for package stream"
  						 + " .. ", 1, "EQ", flag, 1);
	}		
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_052 ..... ",
						1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();	
		}
		catch(Exception e){
			
		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_52");
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		  String move=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		  SuiteUtility.accessSuiteUtility().deleteFileAndFolder(move);
	}

}
