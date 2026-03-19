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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_287 {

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
						"<Verify that Baton schedule HDV8 stream from smart folder seamlessly with Q/P=Move.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_287");
		attributeMap
				.put("SVN_REVISION",
						"66902");
	}

	public SF_A_287(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_287 ..... ",
		
						1);
		
//		Home.accessHome().batonLogin("admin","admin", 1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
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
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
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
		   inneMap1.put("Video", new String[]{"Video Format","is in","MPEG-2 Video"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		  
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		   
		  String filePath_H264 = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		  String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		  System.out.println("The file Path "+filePath_H264+"/H264Bitstreams/SVA_CL1_A.264");
		    
		    
		    
		  SuiteUtility.accessSuiteUtility().filecopy(SuiteUtility.accessSuiteUtility().get_SATA_StorageLocation()+File.separator+"Baton"+File.separator+"Baton Customer"+File.separator+"JIRA"+File.separator+"DaiAi"+File.separator+"BTN-11418"+File.separator+"HDV 1080p30.mov",path);
		  SuiteUtility.accessSuiteUtility().filecopy(filePath_H264+"/H264Bitstreams/SVA_CL1_A.264", path);
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	     if(list.size()!=2  ){
       	 this.objBrowser.objTLM
    		.addReport(" [Report::SmartFolder] : Correct Files are getting Schedule..................", 1,"EQ",0,1);
      return;
       }
	     this.objBrowser.objTLM
 		.addReport(" [Report::SmartFolder] : Correct Files are getting Schedule..................", 1,"EQ",1,1);
	     
	     
	     
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		
		
		 int count = 0;
			while(count<30){
				
				List<String> originlist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				System.out.println("The value of the original list is   "+originlist  + "The size of the original list is   "+originlist.size());
				System.out.println("The value of the moveLocation list is   "+movelist  + "The size of the original list is   "+movelist.size());
				
				if(originlist.size()==1){
			    	if(movelist.size()==1){
			    		if(movelist.get(0).equals("HDV 1080p30.mov")){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :HDV8 stream from smart folder get scheduled successfully............."
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}}
			    	else{
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS :iHDV8 stream from smart folder get scheduled successfully............"
			      						 + " .. ", 1, "EQ", 0, 1);
			    		return;
			    	}
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS :HDV8 stream from smart folder get scheduled successfully......................."
	  						 + " .. ", 1, "EQ", 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_287 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	}
}
