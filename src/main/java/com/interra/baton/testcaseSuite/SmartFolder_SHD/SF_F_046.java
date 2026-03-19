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

public class SF_F_046 {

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
				.put("SCENARIO","Verify Report naming convention setting should work fine for Virtual Smart Folder");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_046");
		attributeMap
				.put("SVN_REVISION",
						"66598");
	}

	public SF_F_046(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_046 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
	    String copy=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
	    
	    String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
	    
	    TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_46"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	    
		
			TreeMap<String, String> set=new TreeMap<String, String>();
			TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
			set.put("Report naming convention", "%FileName%_%Errors%_%Warnings%_%Resolution%_%FileExt%");
			set.put("VirtualSmartFolder", "Virtual_SF_46");
		    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		    
		    
		    TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
			
			  		innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_46"});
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
					  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_46"});
					  outermap.put("VirtualSmartFolder", innemap4);
					  innemap.put("Filter Name",new String[]{"POSTQC"});
					  outermap.put("Basic Information", innemap);
					  inneMap1.put("Content", new String[]{"Content Type","is in","M3U8"});
					  outermap.put("Criteria selection:", inneMap1);
					  inneMap2.put("Copy Report", new String[]{"PDF",copy,"Detailed Report"});
					  outermap.put("Perform this action", inneMap2);
					  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		    
		    
					  outermap= new TreeMap<String, TreeMap<String,String[]>>();
					   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
						inneMap5.put("XML", new String[]{copy});
						inneMap5.put("XLS", new String[]{copy,"Detailed Report"});
						inneMap5.put("BVR", new String[]{copy});
						outermap.put("Copy Report", inneMap5);
						outermap.put("VirtualSmartFolder", innemap4);
						SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
					  
					  
		    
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
		  inneMap2.put("Process", new String[]{"Virtual_SF_46"});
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
		 Browser.getBrowserInstance().delay(180);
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
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copy),"(.*)", "pattern");
			
			if(originlist.size()==4){
		    		
		    		flag=1;
		    		break;
			}
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
				
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS :Report has been dumped to target folder"
  						 + " .. ", 1, "EQ", flag, 1);
		
		
//		File file =new File(copy+"/CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p.pdf");
		File file =new File(copy+"/CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p_16_0_960x720_m3u8.pdf");
		double size=file.length();
		System.out.println("The Size of the file is    "+size);
		if(file.exists()){
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF...."
								 + " .. ", 1, "EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF...."
							 + " .. ", 1, "EQ", 0, 1);
		}

		file =new File(copy+"/CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p_16_0_960x720_m3u8.bvr");
		size=0;
		size=file.length();
		System.out.println("The Size of the file is bvr   "+size);
		if(file.exists()){
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR...."
								 + " .. ", 1, "EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR...."
							 + " .. ", 1, "EQ", 0, 1);
		}


		file =new File(copy+"/CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p_16_0_960x720_m3u8.xls");
		if(file.exists()){
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS...."
								 + " .. ", 1, "EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS...."
							 + " .. ", 1, "EQ", 0, 1);
		}


		file =new File(copy+"/CUT_TVN_Bahama2_Apple_HLS_h264_SF_MAR_720p_16_0_960x720_m3u8.xml");
		size=0;
		size=file.length();
		System.out.println("The Size of the file is xml   "+size);
		if(size>1400.0  && file.exists()){
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML...."
								 + " .. ", 1, "EQ", 1, 1);
		}
		else{
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML...."
							 + " .. ", 1, "EQ", 0, 1);
		}
	}		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_046 ..... ",
						1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();	
		}
		catch(Exception e){
			
		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_46");
		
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
