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

public class SF_A_788 {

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
						"<Verify that  remaining actions happens , if Execute Script operation fails. -with Copy Report operation.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_788");
		attributeMap
				.put("SVN_REVISION",
						"71438");
		
	}

	public SF_A_788(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_788 ..... ",
		
						1);
		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String copyReport= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3",path);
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
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  String executablePath=null;
			 String scriptPath=null;
			  if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				  executablePath = SuiteUtility.accessSuiteUtility().getPythonPath().trim()+".exe";
				 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"\\Script\\ABCD.py";
			 }
			 else{
				 executablePath="/Applications/Baton/python/Python"; 
				 scriptPath=SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/Script/ABCD.py";
			 }
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"PostName"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		  
		 
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
		   TreeMap<String, String[]> inneMap6= new TreeMap<String, String[]>();
		   inneMap5.put("PDF", new String[]{copyReport,"Detailed Report"});
			inneMap5.put("XML", new String[]{copyReport});
			inneMap5.put("XLS", new String[]{copyReport,"Detailed Report"});
			inneMap5.put("BVR", new String[]{copyReport});
			outermap.put("Copy Report", inneMap5);
			inneMap6.put("Execute Script", new String[]{"Asynchronous",executablePath,scriptPath});
			outermap.put("Perform these actions", inneMap6);
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");
		  
			 TreeMap<String, String> set=new TreeMap<String, String>();
				TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
				set.put("Perform remaining actions, if any action fails","ON");
			    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		   /**
			   * Now Click on Resume watching 
			   */
			
			
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("Main Hoon Don.mp3")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        
	        }
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
	      
		     int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					List<String> originlist1= new ArrayList<String>();
					originlist1=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
					List<String> originlist2= new ArrayList<String>();
					originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyReport),"(.*)", "pattern");
					
					
					if(originlist.size()==0 && originlist1.size()==1 && originlist2.size()==4 ){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS :Copy Report Optipn  is working fine ....."
		  						 + " .. ", 1, "EQ", flag, 1);
	      
				File file =new File(copyReport+"/Main Hoon Don.pdf");
				double size=file.length();
				System.out.println("The Size of the file is    "+size);
				if(size>100000.0  && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for PDF...."
									 + " .. ", 1, "EQ", 0, 1);
				}

				file =new File(copyReport+"/Main Hoon Don.bvr");
				size=0;
				size=file.length();
				System.out.println("The Size of the file is bvr   "+size);
				if(size>3000.0  && file.exists()){
					this.objBrowser.objTLM.addReport(
								" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR...."
										 + " .. ", 1, "EQ", 1, 1);
				}
				else{
					this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR...."
									 + " .. ", 1, "EQ", 0, 1);
				}


				file =new File(copyReport+"/Main Hoon Don.xls");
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


				file =new File(copyReport+"/Main Hoon Don.xml");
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_788 ..... ",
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
		String copyReport= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		
		 
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyReport);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	
	}

}
