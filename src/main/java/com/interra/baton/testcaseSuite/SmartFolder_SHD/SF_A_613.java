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

public class SF_A_613 {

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
						"<Verify that Extra Infomation is displayed in Same Case in  PDF/XML/XLS/BVR report, as specified by user in Settings for Report Naming Convention. .....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_613");
		attributeMap
				.put("SVN_REVISION",
						"72604");
	}

	public SF_A_613(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_613 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
		
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
	    
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3", path);
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Erroneous/Err_Omkara.mp3", path);
		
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
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  //Adding POst QC
		  
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"PostName"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy Report", new String[]{"PDF",moveLocation,"Detailed Report"});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		   
		   Browser.getBrowserInstance().delay(9);	   
		  
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
			inneMap5.put("XML", new String[]{moveLocation});
			inneMap5.put("XLS", new String[]{moveLocation,"Detailed Report"});
			inneMap5.put("BVR", new String[]{moveLocation});
			outermap.put("Copy Report", inneMap5);
		  
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");
			   
			   
			   
			  
			TreeMap<String, String> set=new TreeMap<String, String>();
			TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> map1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
			  
			set.put("Report naming convention", "%FileName%_Interra");
			SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, map1);
			
			
			/**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF(100);
	       if(list.size()==2  && list.contains("Main Hoon Don.mp3")&& list.contains("Err_Omkara.mp3")){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Baton schedule correct files from the Smart Folder. . ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Baton schedule correct files from the Smart Folder. .." + list, 1,"EQ",0,1);
	       
	       return;
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       int count = 0;
	       int flag=0;
			while(count<70){
				
				List<String> movelist= new ArrayList<String>();
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
			    	if(movelist.size()==8 
			    			){
			    		
			    		flag=1;
			    		break;
			    	}
			    	
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
      				" [ REPORT | Smart Folder ] :MESS : Copy Report is working fine....."
      						 + " .. ", 1, "EQ", flag, 1);
	       //Now Validate the Size of the file 
	       
			
			File file =new File(moveLocation+"/Main Hoon Don_Interra.pdf");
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

			file =new File(moveLocation+"/Main Hoon Don_Interra.bvr");
			size=0;
			size=file.length();
			System.out.println("The Size of the file is bvr   "+size);
			if(size>1600.0 && file.exists()){
				this.objBrowser.objTLM.addReport(
							" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  " +size+"   ...."
									 + " .. ", 1, "EQ", 1, 1);
			}
			else{
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Check that option to copy report is working properly for BVR  " +size+"   ...."
								 + " .. ", 1, "EQ", 0, 1);
			}


			file =new File(moveLocation+"/Main Hoon Don_Interra.xls");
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


			file =new File(moveLocation+"/Main Hoon Don_Interra.xml");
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
			
			 file =new File(moveLocation+"/Err_Omkara_Interra.pdf");
			size=file.length();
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

			file =new File(moveLocation+"/Err_Omkara_Interra.bvr");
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


			file =new File(moveLocation+"/Err_Omkara_Interra.xls");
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


			file =new File(moveLocation+"/Err_Omkara_Interra.xml");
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_613 ..... ",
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
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}

}
