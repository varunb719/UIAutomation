package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_421 {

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
						"<check that if only  DCP is selected in the content type and files are scheduled then proper file is picked.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_421");
		attributeMap
				.put("SVN_REVISION",
						"67224");
	}

	public SF_A_421(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_421 ..... ",
		
						1);
	
		ArrayList<String> list1= new ArrayList<String>();
		list1.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(list1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
		
		
		
		 String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
			
		  SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/PackageFormat/DCP/Black_Power_TRL_F_Ef", path); 			
		
		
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
		  inneMap1.put("Content", new String[]{"Content Type","is in","Digital Cinema Package"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  

		  
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  
		  
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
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
if(list.size()==1 && list.get(0).equals("BLACK-POWER_TLR-1_F_EN-FR_CH-SWITZERLAND: J14 (J14)_20_2K_HJB_20120316__OV") ){
  	 this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] : Correct Files are Processed..................", 1,"EQ",1,1);
 return;
  }

this.objBrowser.objTLM
.addReport(" [Report::SmartFolder] : Correct Files are Processed   "+ list+".................", 1,"EQ",0,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_421 ..... ",
						1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}catch(Exception e){}
		Folders.accessFolders().addPatternExtension("xml", "Extension");
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	}
}
