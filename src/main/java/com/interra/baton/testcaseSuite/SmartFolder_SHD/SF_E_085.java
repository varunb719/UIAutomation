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

public class SF_E_085 {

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
						"Verify Don't overwrite the files at destination during file transfer setting  working correctly for stream having multiple dots in its name.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_085");
		attributeMap
				.put("SVN_REVISION",
						"72734");
	}

	public SF_E_085(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_085 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(movelocation);
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		
		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/2232.mxf";
	  
		
	    
	    
		SuiteUtility.accessSuiteUtility().filecopy(filePath, movelocation);
		SuiteUtility.accessSuiteUtility().filecopy(filePath, path);
		
		File oldFile=new File(path+"/2232.mxf");
		File newFile=new File(path+"/Power Rangers F637-H.264 for Apple TV.mxf");
		if(oldFile.renameTo(newFile)){
			 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File name is changed   .......", 1,"EQ",1,1);
		}
		else{
			 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File name is changed  .......", 1,"EQ",0,1);
		}
		
		oldFile=new File(movelocation+"/2232.mxf");
		newFile=new File(movelocation+"/Power Rangers F637-H.264 for Apple TV.mxf");
		if(oldFile.renameTo(newFile)){
			 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File name is changed  .......", 1,"EQ",1,1);
		}
		else{
			 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File name is changed .......", 1,"EQ",0,1);
		}
	
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
//		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		  
		  
//		  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_1"});
//		  outermap.put("VirtualSmartFolder", innemap4);
		  
		  innemap.put("Filter Name",new String[]{"PREQC"} );
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Copy", new String[]{movelocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  
		   	TreeMap<String, String> set=new TreeMap<String, String>();
			TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
			set.put("Don't overwrite the files at destination during file transfer","ON");
			SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		 
		    /**
			   * Clone the Smart Folder
			   */
		    
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		  SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		list.clear();
		
		list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if(list.size()==1 && list.contains("Power Rangers F637-H.264 for Apple TV.mxf")){
			this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] : Correct files has been scheduled...............", 1,"EQ",1,1);
 
				  }
				else{
				this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] : Correct files has been scheduled.....   "+ list+".................", 1,"EQ",0,1);
					}
	
	
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
//	 Browser.getBrowserInstance().delay(20);
	     int count = 0;
	     int flag=0;
			while(count<30){
				List<String> originlist2= new ArrayList<String>();
				originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				List<String> originlist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(movelocation),"(.*)", "pattern");
				if(originlist.size()==2 && originlist2.size()==1){
			    	
			    		flag=1;
			    		break;
			    	}
			    	
				
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : Copy Operation is working fine....."
	  						 + " .. ", 1, "EQ", flag, 1);
   
	   //Now check for the size of report
			
			
				File file =new File(movelocation);
				
//				double sizefile=file.listFiles()[0].length();
				
				this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Size of file "+file.listFiles()[0].getName()+" is  ...."+ file.listFiles()[0].length()+"..."
								 , 1);
				
				 file =new File(movelocation);
//				double sizefile1=file.listFiles()[1].length();
				
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : Size of file "+file.listFiles()[1].getName()+" is  ...."+ file.listFiles()[1].length()+"..."
								 , 1);
			
			if(file.listFiles()[1].getName().contains("Power Rangers F637-H.264 for Apple TV") && file.listFiles()[1].length()== 38051306){
			this.objBrowser.objTLM.addReport(
						" [ REPORT | Smart Folder ] :MESS : S/F Setting Dont OverWrite File is working fine for files with name having dot in it" , 1, "EQ", 1, 1);
			}
			else{
				this.objBrowser.objTLM.addReport(
			
						" [ REPORT | Smart Folder ] :MESS :S/F Setting Dont OverWrite File is working fine for files with name having dot in it ", 1, "EQ", 0, 1);
			}
			
			
			}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_E_085..... ",
						1);
		/**  Delete Task. */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_3";
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(movelocation);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
