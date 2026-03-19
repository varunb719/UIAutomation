package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_496 {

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
						"<Verify that Streams Will be Scheduled as per Core per Task Set in Filter if Core Per Task Setting is Different in Smart Folder Setting");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_496");
		attributeMap
				.put("SVN_REVISION",
						"73483");
	}

	public SF_A_496(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_496 ..... ",
		
						1);
		
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "4");
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(Localchecker,checkerCore1 );
	//	Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		Checkers.accessCheckers().editCheckerCoreUsingAPI(checkerCoreMap);
		
		
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		
		/**
		 * Change the Smart folder to Advance mode
		 */
	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	    TreeMap<String, String> set=new TreeMap<String, String>();
		TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
		set.put("Cores per task","1");
	    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"CopyPREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","Material eXchange Format"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan","2","Normal"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		 
		  
		  /**
		   * Now Click on Resume watching 
		   */
		   
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
	   Browser.getBrowserInstance().delay(30);
		list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       
	     if(list.size()==1 && list.contains("2232.mxf") ){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : Baton schedule correct files from the Smart Folder. .........", 1,"EQ",1,1);
        	 
        }
	        else{
	     this.objBrowser.objTLM
  		.addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1,"EQ",0,1);
	     return;
	        }
	     TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
	     ArrayList<String> ColumnsToAdd = new ArrayList<String>();
	     ColumnsToAdd.add("Cores");
	     AddRemove.put("ADD", ColumnsToAdd);
	     MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");
	     MonitorTask.accessMonitorTask().waitForTaskFinished();
	     
	    //For checking the core per task is 3
	        int Cores = -1;
	        int FileCol=-1;
	        int reportflag=0;
			for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elem);
				FileCol = objTable.getColIdxOfHeader("File");
				Cores = objTable.getColIdxOfHeader("Cores");
				if (Cores > 0)
					break;
			}
			
			for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
					ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
				Table objTable = new Table(elemObj);
				try {
					if(objTable.getCellInstance(0, FileCol).getText().equals("2232.mxf") &&objTable.getCellInstance(0, Cores).getText().equals("2") ){
						reportflag=1;
								break;
					}
					}catch(Exception e){}
			
			}
			 this.objBrowser.objTLM
		  		.addReport(" [Report::MonitorTask] : The File is   Scheduled by Smart Folder with proper core per task .......", 1,"EQ",reportflag,1);
			
			
			
		}
	
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_496 ..... ",
						1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}catch(Exception e){
			
		}
		try{
		RestApiCaller.accessRestApiCaller().setCheckerUsesAtDefaultLimit(null);
			}catch(Exception e){
			
		}
	}
}
