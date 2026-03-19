package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

public class SF_C_022 {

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
						"<Verify the functionality of button Default Actions for QC in pre-QC filter>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_022");
		attributeMap
				.put("SVN_REVISION",
						"72962");
	}

	public SF_C_022(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_022 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP4Streams/Shakira.mp4", path);
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/2232.mxf",path);
	    
	    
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
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Content", new String[]{"Content Type","is in","MP4 File"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  /**
		   * Now Adding the Default Pre QC
		   */
		  
		   outermap=new TreeMap<String, TreeMap<String,String[]>>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap1.put("QC", new String[]{"Material eXchange Format (MXF) Test Plan"});
		   outermap.put("Perform these actions:", inneMap1);
		   SmartFolder.accessSmartFolder().addPrePostDefaultAction(outermap,path,"Pre QC");
		  
		  
		  
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	     list.clear();
	     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==2  && list.contains("Shakira.mp4") && list.contains("2232.mxf")){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS :Only MP4 file has been scheduled.. ..", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS :Only MP4 file has been scheduled...", 1,"EQ",0,1);
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	       int TestPlan = -1;
	       int FileCol=-1;
	       int reportflag=0;
	       for (WebElement elem : ElementParser.accessParser().getListOfElements("table",
	       		ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
	       	Table objTable = new Table(elem);
	       	FileCol = objTable.getColIdxOfHeader("File");
	       	TestPlan = objTable.getColIdxOfHeader("Test Plan");
	       	if (TestPlan > 0)
	       		break;
	       }

	       for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
	       		ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
	       	Table objTable = new Table(elemObj);
	       	try {
	       		if(objTable.getCellInstance(0, FileCol).getText().equals("Shakira.mp4") &&objTable.getCellInstance(0, TestPlan).getText().equals("QuickTime MP4 Test Plan") ){
	       			System.out.println("The test plan text is     "+objTable.getCellInstance(0, TestPlan).getText());
	       			reportflag=1;
	       					break;
	       		}
	       		}catch(Exception e){}
	       }
	       for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",
	       		ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
	       	Table objTable = new Table(elemObj);
	       	try {
	       		if(objTable.getCellInstance(0, FileCol).getText().equals("2232.mxf") &&objTable.getCellInstance(0, TestPlan).getText().equals("Material eXchange Format (MXF) Test Plan") ){
	       			System.out.println("The test plan text is     "+objTable.getCellInstance(0, TestPlan).getText());
	       			reportflag=2;
	       					break;
	       		}
	       		}catch(Exception e){}
	       }
	        this.objBrowser.objTLM
	       		.addReport(" [Report::MonitorTask] : Correct testplan is used for MXF stream .......", 1,"EQ",reportflag,2);	       
	       
	       
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_022 ..... ",
						1);
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		
		}
		catch(Exception e){
			
		}
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
	
	}

}
