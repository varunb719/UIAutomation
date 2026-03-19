package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_E_051 {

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
						"<Verify that Core per task setting is working fine when SF is copied.'.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_E_051");
		attributeMap
				.put("SVN_REVISION",
						"72996");
	}

	public SF_E_051(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_E_051 ..... ",
		
						1);
		
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String clonepath=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",clonepath);
	    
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
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan","Normal"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 
		  TreeMap<String, String> set=new TreeMap<String, String>();
			TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
			set.put("Cores per task","2");
		    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		  
		    /**
			   * Clone the Smart Folder
			   */
			  	TreeMap<String,String> map1= new TreeMap<String,String>();
				map1.put("Description:","This is the Clone Smart Folder ");
				map1.put("Select folder:",clonepath);
				map1.put("Name:","watch_2");
				SmartFolder.accessSmartFolder().cloneSmartFolder(map1, path);
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(clonepath);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1 && list.contains("2232.mxf") ){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Correct file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Correct file has been scheduled...", 1,"EQ",0,1);
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
TreeMap<String, ArrayList<String>> AddRemove = new TreeMap<String, ArrayList<String>>();
ArrayList<String> ColumnsToAdd = new ArrayList<String>();
ColumnsToAdd.add("Cores");
AddRemove.put("ADD", ColumnsToAdd);
MonitorTask.accessMonitorTask().AddRemoveColumns(AddRemove, "apply");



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
		System.out.println("The value of the core is   "+objTable.getCellInstance(0, Cores).getText());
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
						" [ Testcase | cleanState ] : Execution initiated for SF_E_051 ..... ",
						1);
		/**  Delete Task. */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 
		String clonepath=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(clonepath);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	
	
	}
}
