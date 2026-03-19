package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.sql.Driver;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class SF_C_008 {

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
						"<Verify that user can choose testplan having versioned in it>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_C_008,SF_A_506");
		attributeMap
				.put("SVN_REVISION",
						"73418");
	}

	public SF_C_008(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_008 ..... ",
		
						1);
		
		/**
		 * Copy a test Plan 
		 * 
		 */
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("QuickTime MP4 Test Plan", "Copy of QuickTime MP4 Test Plan");
		/**
		 * Create a version of Test Plan
		 */
		Testplan.accessTestplan().createTestplanVersion("Copy of QuickTime MP4 Test Plan", "Test Version");	
		
		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
	    SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filepath=SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filepath+"/MP4Streams/Shakira.mp4",path);
		/**
		 * Change the Smart folder to Advance mode
		 */
//	    //SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
		
//		SmartFolder.accessSmartFolder().registerSmartFolderInAdvanceModeUsing_API(path);
	    
	    /**
	     * Adding the Pre QC condition
	     */
	    TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Copy of QuickTime MP4 Test Plan:1"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		   /**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.contains("Shakira.mp4")){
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
		       		if(objTable.getCellInstance(0, FileCol).getText().equals("Shakira.mp4") &&objTable.getCellInstance(0, TestPlan).getText().equals("Copy of QuickTime MP4 Test Plan (version 1)") ){
		       			reportflag=1;
		       					break;
		       		}
		       		}catch(Exception e){}
		       }
		      
		        this.objBrowser.objTLM
		       		.addReport(" [Report::MonitorTask] : Correct testplan is used for MXF stream .......", 1,"EQ",reportflag,1);	 
		        
		        
		        Browser.getBrowserInstance().setAPIStepMark(48);
		        
		        
		        ArrayList<String> array = new ArrayList<String>();
				 array.add("Copy of QuickTime MP4 Test Plan");
				Testplan.accessTestplan().deleteTestplan(array, "OK");
				
				int flag =0;
				String xpath = "//div[text()='Are you sure that you want to delete 1 Test Plan(s) permanently?Associated Smart Folders and Test Plan alerts will be inactivated.']";
				
				if(objBrowser.getDriverInstance().findElement(By.xpath(xpath)).isDisplayed()){
					flag=1;
				}
				
				SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
				
				
				this.objBrowser.objTLM
	       		.addReport(" [Report::MonitorTask] :  if a versioned test plan is associated with any smart folder,then at the time of deleting the original test plan, Baton throws error", 1,"EQ",flag,1);
				
				
		        
		        
		}
	
	
	
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_008 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_3";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		
	}

}
