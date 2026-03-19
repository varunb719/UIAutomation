package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_005 {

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
		attributeMap.put("SCENARIO","If a smart folder is associated with multiple Virtual Smart Folders in different filters ; then all virtual smart folders should work.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_005");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_005(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_005 ..... ",
		
						1);
		
		
		
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
	
	    TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_05"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> innemap4= new TreeMap<String, String[]>();
		  
		  
		  innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_05"});
		  outermap.put("VirtualSmartFolder", innemap4);
		  innemap.put("Filter Name",new String[]{"PREQC"} );
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		
		  
		 
		  
		  
		  
		  	map= new TreeMap<String, String[]>();
			map.put("Name",new String[]{"Virtual_SF_05_1"});
			map.put("Description",new String[]{ "Virtual Smart Folder"});
		    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
		  
		  
		  
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap4 = new TreeMap<String, String[]>();
		   
		   innemap4.put("NameVirtualSF", new String[]{"Virtual_SF_05_1"});
			  outermap.put("VirtualSmartFolder", innemap4);
			  innemap.put("Filter Name",new String[]{"PREQC"} );
			  outermap.put("Basic Information", innemap);
			  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("QC", new String[]{"Global Test Plan With all check enable"});
			  outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		   	map= new TreeMap<String, String[]>();
			map.put("Path",new String[]{path});
			map.put("Name:",new String[]{ "SmartFolderAutomation"});
			
			SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
		 
				   outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   innemap= new TreeMap<String, String[]>();
				   inneMap1= new TreeMap<String, String[]>();
				   inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name",new String[]{"PREQC"} );
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Process", new String[]{"Virtual_SF_05"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
				  
				  
				  outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   TreeMap<String, String[]> inneMap5= new TreeMap<String, String[]>();
				   inneMap5.put("QC", new String[]{"Video Test Plan"});
					outermap.put("Perform these actions", inneMap5);
					
					SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PREQC");
				  
				  
				  outermap= new TreeMap<String, TreeMap<String,String[]>>();
				   innemap= new TreeMap<String, String[]>();
				   inneMap1= new TreeMap<String, String[]>();
				   inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name",new String[]{"POSTQC"} );
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Process", new String[]{"Virtual_SF_05_1"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
			
		    
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		  SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		  list.clear();
		
		  list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

		if(list.size()==3 && list.contains("Shakira.mp4")){
			this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] : Correct files has been scheduled...............", 1,"EQ",1,1);
 
				  }
				else{
				this.objBrowser.objTLM
				.addReport(" [Report::SmartFolder] : Correct files has been scheduled.....   "+ list+".................", 1,"EQ",0,1);
					}
	
	
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
	 
	 
	 
	 
	 AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	 Object AllTask = null;
	 String[] finalids = null;
	 Object taskInfo = null;
	 Vector TaskID = new Vector();
	 Vector<String> list1 = new Vector<String>();
	 ArrayList<String> names = new ArrayList<String>();
	 Map<String, String > info = null;
			try {
				list1 = (Vector<String>) AdminBaton.execute("Tasks.allTasks", new Vector());
			
			} catch (Exception error) {
				System.out.println(error.toString());
			}
			
			finalids = list1.toArray(new String[list.size()]);
			
			
			for (String id : finalids) {
				TaskID.addElement(id);
				try {
					taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
					info = (Map<String, String>)taskInfo;
					System.out.println(info);
					names.add(info.get("testPlan"));
					TaskID.clear();
				} catch (Exception e1) {
					e1.printStackTrace();
				}

			}
				
			if(names.contains("Global Test Plan With all check enable") && names.contains("Video Test Plan") && names.contains("AllFormatTestPlan")){
				
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : FIles has been scheduled through different virtual smart folders"
		  						 + " .. ", 1, "EQ", 1, 1);
				
			}
			else{
				
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : FIles has been scheduled through different virtual smart folders"
		  						 + " .. ", 1, "EQ", 0, 1);
				
			}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_005..... ",
						1);
		/**  Delete Task. */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_05_1");
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_05");
		}
		catch(Exception e){
			
		}
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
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
