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

public class SF_A_411 {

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
						"<Verify that file is picked and scheduled properly from Smart Folder if multiple Pre-QC filters are set.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_411");
		attributeMap
				.put("SVN_REVISION",
						"67224");
	}

	public SF_A_411(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_411 ..... ",
		
						1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		
		  String allfilePath=SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		  SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/GXFStreams/testKO.gxf",path);
		  SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/GXFStreams/trailer.gxf",path);
	     SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/SDtoHDupconversion/betv_sd.mov",path);
	     SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/AVIStreams/20Nov2007/omkara_ac3.avi",path);
	     SuiteUtility.accessSuiteUtility().filecopy(allfilePath+"/MP4Streams/audioVideo.mp4", path);
				
		
		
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
		  inneMap1.put("Video", new String[]{"Number of Video tracks","greater than","6"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Move", new String[]{moveLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  /**
		   * Adding another Pre QC
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC1"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Audio", new String[]{"Number of Audio tracks","less than","4"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Copy", new String[]{copyLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  /**
		   * Add Another Pre QC
		   */
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC2"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Audio", new String[]{"Number of Audio tracks","is","4"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Do Nothing", new String[]{});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  
		  
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		list.clear();
		
		int count = 0;
		while(count<40){
			List<String> originlist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			System.out.println("The Original; list is   "+originlist+"   and the size is   "+originlist.size());
			List<String> movelist= new ArrayList<String>();
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
			List<String> copylist= new ArrayList<String>();
			copylist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
			//betv_sd.mov', 'omkara_ac3.avi', 'testKO.gxf', 'trailer.gxf'
			if( originlist.size()==4 && originlist.contains("betv_sd.mov") && originlist.contains("omkara_ac3.avi")
					&& originlist.contains("testKO.gxf") && originlist.contains("trailer.gxf")){
		    	if(movelist.size()==1 && movelist.contains("audioVideo.mp4")){
		    		if(copylist.size()==3 && copylist.contains("betv_sd.mov")&& copylist.contains("trailer.gxf")&& copylist.contains("omkara_ac3.avi"))
		    		this.objBrowser.objTLM.addReport(
		      				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is working fine for copy/mpve operation......."
		      						 + " .. ", 1, "EQ", 1, 1);
		    		return;
		    	}
			}
		    	
			
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS : Pre QC filter is working fine for copy/mpve operation......"
  						 + " .. ", 1, "EQ", 0, 1);
		
		
	    
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_411 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		String copyLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	}
}
