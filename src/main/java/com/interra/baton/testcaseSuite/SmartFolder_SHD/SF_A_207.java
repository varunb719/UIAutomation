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

public class SF_A_207 {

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
						"<Check that while setting Post-QC of smart folder PDF/XLs are dumped properly.'>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_207");
		attributeMap
				.put("SVN_REVISION",
						"71477");
	}

	public SF_A_207(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_207 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String copyLoaction= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		String copyreportLoaction= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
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
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Global Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  
		  
		  
		  /**
			  * Now Add Post QC 1
			  */
			  outermap= new TreeMap<String, TreeMap<String,String[]>>();
			   innemap= new TreeMap<String, String[]>();
			   inneMap1= new TreeMap<String, String[]>();
			   inneMap2= new TreeMap<String, String[]>();
			   innemap.put("Filter Name", new String[]{"Test1"});
			   outermap.put("Basic Information", innemap);
			   inneMap1.put("Video", new String[]{"Number of Video tracks","greater than","6"});	
			   outermap.put("Criteria selection:", inneMap1);
			   inneMap2.put("Move", new String[]{moveLocation});
			   outermap.put("Perform this action", inneMap2);
			   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		 
			   /**
			    * Adding second Post qc 
			    */
			   
			   outermap= new TreeMap<String, TreeMap<String,String[]>>();
			   innemap= new TreeMap<String, String[]>();
			   inneMap1= new TreeMap<String, String[]>();
			   inneMap2= new TreeMap<String, String[]>();
			   innemap.put("Filter Name", new String[]{"Test2"});
			   outermap.put("Basic Information", innemap);
			  
			   inneMap1.put("Video", new String[]{"Number of Video tracks","greater than","0"});	
			   outermap.put("Criteria selection:", inneMap1);
			   inneMap2.put("Copy", new String[]{copyLoaction});
			   outermap.put("Perform this action", inneMap2);
			   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
			   /**
			    * Edit Smart foler
			    * 
			    * 
			    */
			   outermap= new TreeMap<String, TreeMap<String,String[]>>();
			   inneMap1= new TreeMap<String, String[]>();
			   inneMap1.put("Audio", new String[]{"Number of Audio tracks","less than","4"});
				  outermap.put("Criteria selection:", inneMap1);
			  
				SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"Test2");
			   
			   
			   
			   
			   /**
				  * Now Add Post QC
				  */
				  outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   innemap= new TreeMap<String, String[]>();
				   inneMap1= new TreeMap<String, String[]>();
				   inneMap2= new TreeMap<String, String[]>();
				   innemap.put("Filter Name", new String[]{"POSTQC"});
				   outermap.put("Basic Information", innemap);
				   inneMap1.put("Video", new String[]{"Number of Video tracks","is","0"});	
				   outermap.put("Criteria selection:", inneMap1);
				   inneMap2.put("Copy Report", new String[]{"PDF",copyreportLoaction,"Detailed Report"});
				   outermap.put("Perform this action", inneMap2);
				   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
				   
//				   inneMap2.put("Delete", new String[]{});
//				   outermap.put("Perform this action", inneMap2);
//				   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
				  
				  /**
				   * After   adDding Post QC Edit The Filter
				   */
				   outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   TreeMap<String, String[]> inneMap4= new TreeMap<String, String[]>();
//				   inneMap4.put("Delete", new String[]{});
//				    outermap.put("Perform these actions", inneMap4);
				   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
					inneMap5.put("XML", new String[]{copyreportLoaction});
					inneMap5.put("XLS", new String[]{copyreportLoaction,"Summarized View Report"});
					inneMap5.put("BVR", new String[]{copyreportLoaction});
					outermap.put("Copy Report", inneMap5);
				  
					SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"POSTQC");
			   
			   
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  String allfilePath=SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		  SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/MP4Streams/audioVideo.mp4", path);
		  
		  SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/GXFStreams/Profile.gxf",path);
	     SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/AVIStreams/20Nov2007/omkara_ac3.avi",path);
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
//		Browser.getBrowserInstance().delay(30);
		list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.size()==3 && list.contains("Profile.gxf")&& list.contains("omkara_ac3.avi")&& list.contains("audioVideo.mp4")){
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
	     int flag=0;
			while(count<30){
				List<String> locationlist= new ArrayList<String>();
				locationlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				List<String> movelist= new ArrayList<String>();
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				List<String> copylist= new ArrayList<String>();
				copylist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLoaction),"(.*)", "pattern");
				List<String> copyreList= new ArrayList<String>();
				copyreList=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyreportLoaction),"(.*)", "pattern");
				if(copyreList.size()==4 && copylist.size()==1 && copylist.contains("Profile.gxf") && movelist.size()==1 && movelist.contains("audioVideo.mp4")
					&&	locationlist.size()==2 && locationlist.contains("Profile.gxf")&& locationlist.contains("omkara_ac3.avi")){
			    	
			    		flag=1;
			    		break;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : All file removed in Smart folder ......."
	  						 + " .. ", 1, "EQ", flag, 1);
			
			//Now check for the size of report
			
			
			File file =new File(copyreportLoaction+"/omkara_ac3.pdf");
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

			file =new File(copyreportLoaction+"/omkara_ac3.bvr");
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


			file =new File(copyreportLoaction+"/omkara_ac3.xls");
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


			file =new File(copyreportLoaction+"/omkara_ac3.xml");
			size=0;
			size=file.length();
			System.out.println("The Size of the file is xml   "+size);
			if(size>1000.0  && file.exists()){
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_207 ..... ",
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
		String copyLoaction= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		String copyreportLoaction= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLoaction);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyreportLoaction);
	}
}
