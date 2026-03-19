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

public class SF_C_048 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	int HTTP ;
	int TCP ;
	int UDP ;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify that the Pre-QC filter settings in Advanced mode are copied fine and it is working fine in copied smart folder.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_048");
		attributeMap
				.put("SVN_REVISION",
						"71780");
	}

	public SF_C_048(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_048 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
	    String path1=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/Baton Regression/BatonQA/StreamsforPriorityRegression/v6.0/HEVC_MP4/BTN-11475/Generated_HEVC.mp4",path1);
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
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Video", new String[]{"Video Format","is in","HEVC Video"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  
		  /**
		   * Clone the Smart Folder
		   */
		  	TreeMap<String,String> map1= new TreeMap<String,String>();
			map1.put("Description:","This is the Clone Smart Folder ");
			map1.put("Select folder:",path1);
			map1.put("Name:","watch_1");
			SmartFolder.accessSmartFolder().cloneSmartFolder(map1, path);
		  
			Browser.getBrowserInstance().delay(1);
			ArrayList<String> list=new ArrayList<String>();
			list.add(path1);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("Generated_HEVC.mp4")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        	 return;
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
		       		if(objTable.getCellInstance(0, FileCol).getText().equals("Generated_HEVC.mp4") &&objTable.getCellInstance(0, TestPlan).getText().equals("QuickTime MP4 Test Plan") ){
		       			System.out.println("The test plan text is     "+objTable.getCellInstance(0, TestPlan).getText());
		       			reportflag=1;
		       					break;
		       		}
		       		}catch(Exception e){}
		       }
	        this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS :After Clone Smart Folder is Working fine ..."
		  						 + " .. ", 1, "EQ", reportflag, 1);
	      
		  
		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_048 ..... ",
						1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolder();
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
	
	}

}
