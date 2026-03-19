package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_A_491 {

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
						"<Verify that option for Core Per Task has been Added in Smart Folder in Pre QC filter in 5.5>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_491");
		attributeMap
				.put("SVN_REVISION",
						"68015");
	}

	public SF_A_491(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_491 ..... ",
		
						1);
		
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().directorycontentcopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/v5.0.1P3/J2C/1testtodelete",path);
		
		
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
		  inneMap1.put("Video", new String[]{"Video Format","is in","J2C Video"});
		  outermap.put("Criteria selection:", inneMap1);
		  String checker = SuiteUtility.accessSuiteUtility().localChecker();
		  HashMap<String, String> checker_data = RestApiCaller.accessRestApiCaller().getCheckerDataOfGivenChecker(checker, null);
		  
		  Object coresObj = checker_data.get("core_per_task");
		  String cores = (coresObj != null) ? coresObj.toString() : "";
		  inneMap2.put("QC", new String[]{"Video Test Plan",cores,"Urgent"});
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
	       
	     if(list.size()!=1){
        	 this.objBrowser.objTLM
     		.addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1,"EQ",0,1);
        	 return;
        }
	        if(list.size()==1 && list.get(0).contains("0000")){
	     this.objBrowser.objTLM
  		.addReport(" [Report::MonitorTask] : The File is  not Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        }
	        
	        int Userflg = MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Cores",1);		
	        TLM.accessTLM().addReport("Cores Column Added Successfully", (Userflg > 0));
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
					if(objTable.getCellInstance(0, FileCol).getText().contains(".j2c") &&objTable.getCellInstance(0, Cores).getText().equals(cores) ){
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_491 ..... ",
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
		
		 int Userflg = MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Cores",0);		
	     TLM.accessTLM().addReport("Cores Column Removed Successfully", (Userflg > 0));
	}
}
