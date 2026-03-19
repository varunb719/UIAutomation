package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_C_046 {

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
						"<Verify the functionality of the Delete action in Pre-QC filter in Smart folders for DCP format files..>");
		attributeMap.put("JIRA_ID", "BTN-24525");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_046");
		attributeMap
				.put("SVN_REVISION",
						"67460");
	}

	public SF_C_046(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_046 ..... ",
		
						1);
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation(); 
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/CPL/BedtimeStories",path);
		 ArrayList<String> list1= new ArrayList<String>();
			list1.add("xml");
			Folders.accessFolders().deleteIgnoredFiles(list1);
		 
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
		  inneMap1.put("File Properties", new String[]{"External Essence","is","true"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("Delete", new String[]{});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");

		  
	
		  /**
		   * Now Click on Resume watching 
		   */
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");

		int count = 0;
		while(count<40){
		List<String> originlist= new ArrayList<String>();
		originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
		
		if( originlist.size()==0){
		    
	    		this.objBrowser.objTLM.addReport(
	      				" [ REPORT | Smart Folder ] :MESS :All file removed from Smart Folder..."
	      						 + " .. ", 1, "EQ", 1, 1);
	    		return;
	    	}
		else{
   		count+=1;
   		Browser.getBrowserInstance().delay(10);
   	}
	    }
	this.objBrowser.objTLM.addReport(
				" [ REPORT | Smart Folder ] :MESS :All file removed from Smart Folder..."
						 + " .. ", 1, "EQ", 0, 1);

	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_046 ..... ",
						1);
		/**  Delete Task. */
		
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		Folders.accessFolders().addPatternExtension("xml", "Extension");
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}
