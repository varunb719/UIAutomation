package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_F_020 {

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
		attributeMap.put("SCENARIO","Verify that user is not able to set Move action for smart folder already having Process action.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_F_020");
		attributeMap.put("SVN_REVISION","72734");
	}

	public SF_F_020(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_F_020 ..... ",
		
						1);
		
		
			
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		String movelocation=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
		
	
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Name",new String[]{"Virtual_SF_020"});
		map.put("Description",new String[]{ "Virtual Smart Folder"});
	    SmartFolder.accessSmartFolder().CreateVirtualSmartFolder(map);
	
		/**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		 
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
				  inneMap2.put("Process", new String[]{"Virtual_SF_020"});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			
				  
				  
				  outermap= new TreeMap<String, TreeMap<String,String[]>>();
				  innemap= new TreeMap<String, String[]>();
				  inneMap1= new TreeMap<String, String[]>();
				  inneMap2= new TreeMap<String, String[]>();
				  innemap.put("Filter Name",new String[]{"POSTQC"} );
				  outermap.put("Basic Information", innemap);
				  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
				  outermap.put("Criteria selection:", inneMap1);
				  inneMap2.put("Move", new String[]{movelocation});
				  outermap.put("Perform this action", inneMap2);
				  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		    
		 
				  int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Could not create post qc filter. Process can not accompany move/delete/rename");
//				  String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
//				  if(message.equals("Could not create post qc filter. Process can not accompany move/delete/rename.")){
//					  
//					  this.objBrowser.objTLM.addReport(
//				  				" [ REPORT | Smart Folder ] :MESS :Baton throws error message when user Enqueue can not accompany move/delete. "
//				  						 + " .. ", 1, "EQ", 1, 1);
//				  }
//				  else{
					  
					  this.objBrowser.objTLM.addReport(
				  				" [ REPORT | Smart Folder ] :MESS : Baton throws error message when user Enqueue can not accompany move/delete."
				  						 + " .. ", 1, "EQ", flag, 1);
					  
//				  }
				  
				  
				  
				  
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_F_020..... ",
						1);
		/**  Delete Task. */
		
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		}
		catch(Exception e){
			
		}
		SmartFolder.accessSmartFolder().deleteVirtualSmartFolder("Virtual_SF_020");
	}
}
