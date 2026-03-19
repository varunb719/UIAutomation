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

public class SF_C_036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify the Smart folder functionality for package format files, if the action specified for Pre QC is QCand that for Post QC is  Copy Report and Delete'>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_036");
		attributeMap
				.put("SVN_REVISION",
						"71438");
	}

	public SF_C_036(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_036 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/AAF/BTN-1795",path);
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
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy Report", new String[]{"PDF",moveLocation,"Detailed Report"});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		 
		  
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
		   inneMap4.put("Delete", new String[]{});
		   outermap.put("Perform these actions", inneMap4);
		   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
			inneMap5.put("XML", new String[]{moveLocation});
			inneMap5.put("XLS", new String[]{moveLocation,"Detailed Report"});
			inneMap5.put("BVR", new String[]{moveLocation});
			outermap.put("Copy Report", inneMap5);
		  
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
		   /**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("6393d9b1-b622-46ba-9c8c-4690c70c8db0.aaf")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        	 return;
	        }
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
		     int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist2= new ArrayList<String>();
					originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
					if(originlist.size()==4 && originlist2.size()==0){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : Delete operation is working fine....."
		  						 + " .. ", 1, "EQ", flag, 1);
	      
		   //Now check for the size of report
				
				
				File file =new File(moveLocation+"/6393d9b1-b622-46ba-9c8c-4690c70c8db0.pdf");
				double size=file.length();
				System.out.println("The Size of the file is  pdf  "+size);
				if(size>20000.0 && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  " +size+"   ...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF  " +size+"   ...."
									 + " .. ", 1, "EQ", 0, 1);
				}

				file =new File(moveLocation+"/6393d9b1-b622-46ba-9c8c-4690c70c8db0.bvr");
				size=0;
				size=file.length();
				System.out.println("The Size of the file is bvr   "+size);
				if(size>2000.0 && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  " +size+"   ...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  " +size+"   ...."
									 + " .. ", 1, "EQ", 0, 1);
				}


				file =new File(moveLocation+"/6393d9b1-b622-46ba-9c8c-4690c70c8db0.xls");
				size=0;
				size=file.length();
				System.out.println("The Size of the file is xls   "+size);
				if(size>5000.0  && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  " +size+"   ...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XLS  " +size+"   ...."
									 + " .. ", 1, "EQ", 0, 1);
				}


				file =new File(moveLocation+"/6393d9b1-b622-46ba-9c8c-4690c70c8db0.xml");
				size=0;
				size=file.length();
				System.out.println("The Size of the file is xml   "+size);
				if(size>400.0  && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  " +size+"   ...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for XML  " +size+"   ...."
									 + " .. ", 1, "EQ", 0, 1);
				}
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_036 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	
	}

}
