package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_016 {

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
						"<Verify that user can specify two or more folders for copy operation in pre-QC filter..>"+
				"Verify on one content location: Verify that user can choose folder name having alphanumeic character from “....” option in case of copy.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_016, SF_C_20");
		attributeMap
				.put("SVN_REVISION",
						"72017");
	}

	public SF_C_016(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_016 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";   
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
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
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Copy", new String[]{moveLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		 inneMap2= new TreeMap<String, String[]>();
		 inneMap2.put("Copy", new String[]{copyLocation});
		  outermap.put("Perform these actions", inneMap2);
		  
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"CopyPREQC");
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		  String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/test2.mp4",path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		int count = 0;
		while(count<50){
			List<String> originlist= new ArrayList<String>();
			List<String> movelist= new ArrayList<String>();
			List<String> copylist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)","pattern");
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)","pattern");
			copylist=SuiteUtility.accessSuiteUtility().searchFiles(new File(copyLocation),"(.*)","pattern");
			if(originlist.size()==1 && movelist.size()==1&& copylist.size()==1){
		    	if(movelist.contains("test2.mp4") && copylist.contains("test2.mp4") && originlist.contains("test2.mp4") ){
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is working fine for Move operation ......"
		      						 + " .. ", 1, "EQ", 1, 1);
		    		return;
		    	}
		    	else{
		    		
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is working fine for Move operation ......"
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
  				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is working fine for Move operation ......"
  						 + " .. ", 1, "EQ", 0, 1);
		
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_016 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";  
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/quar_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	}

}
