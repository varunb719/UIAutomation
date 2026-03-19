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
//TODO:TO validate with Neeraj as issue is existingit is making folder and then copying the file
public class SF_A_735 {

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
						"<Verify that TARGA files are scheduled fine through Shared SF and Post QC Copy operation is happening fine.......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_735");
		attributeMap
				.put("SVN_REVISION",
						"76706");
	}

	public SF_A_735(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_735 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * File Copy
		 */
		 String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/7.0/TARGA/1VN2T-NASCAR-COKE DAYTONA-NEXT SATURDAY 6-30 PM-ET",path);
		List<String> originallist= new ArrayList<String>();
		originallist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		System.out.println("The size of the original list   "+originallist.size());
		
		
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
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Video", new String[]{"Video Format","is in","TARGA Video"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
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
		   inneMap2.put("Copy", new String[]{copyLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		Browser.getBrowserInstance().delay(250);
		list.clear();
		
list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
if(list.contains("Thumbs.db") ){
	list.remove("Thumbs.db");
}
try{
	list.remove(".DS_Store");
}
catch(Exception e){
	
}
if(list.size()==1 && list.get(0).contains("1VN2T-NASCAR-COKE DAYTONA-NEXT SATURDAY 6-30 PM-ET_") ){
  	 this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);

  }
else{
this.objBrowser.objTLM
.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
}
MonitorTask.accessMonitorTask().waitForTaskFinished();

int count = 0;
	while(count<50){
		
		List<String> originlist= new ArrayList<String>();
		List<String> movelist= new ArrayList<String>();
		originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
		movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation),"(.*)", "pattern");
	    	if(originlist.size()== movelist.size() && movelist.size()==originallist.size()){
	    		System.out.println("The value of the list is   "+movelist.size());
	    		this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Copy operation.............."
	      						 + " .. ", 1, "EQ", 1, 1);
	    		return;
	    	}
	    	
		
		else{
 		count+=1;
 		Browser.getBrowserInstance().delay(10);
 	}
	    }
	this.objBrowser.objTLM.addReport(
			" [ REPORT | Smart Folder ] :MESS :Post QC filter is working fine for Copy operation......................"
					 + " .. ", 1, "EQ", 0, 1);


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_735 ..... ",
						1);
		/**  Delete Task. */
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		  SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	}
}
