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

public class SF_A_305 {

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
						"<Verify that Baton would schedule the new files and existing  when user first suspend the operation and then resume the operation by selecting option 'Pick the files which has been copied in meantime'>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_305");
		attributeMap
				.put("SVN_REVISION",
						"72299");
	}

	public SF_A_305(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_305 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_305";
	    
	    SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
	    
	    String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/LPCMStreams/ME_R_01.wav",path);
	    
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
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		   /**
			   * Now Click on Resume watching 
			   */
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up new files only");
			Browser.getBrowserInstance().delay(80);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/AAC/ConformanceBitStreams/aac_lc/L5_8000.aac",path);
				Browser.getBrowserInstance().delay(20);		
			list.clear();
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.contains("L5_8000.aac")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] :Only new files are scheduled by Smart Folder .........", 1,"EQ",1,1);
	        	 
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] :Only new files are scheduled by Smart Folder .........", 1,"EQ",0,1);
	        	 
	        }
	        
	        /**  Delete Task. */
			AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
			try{
				AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
				}catch(Exception e){
					e.printStackTrace();
					}

				
			 list.clear();
		        list.add(path);
				SmartFolder.accessSmartFolder().smartFolderSuspendWatching(list);
				SuiteUtility.accessSuiteUtility().filecopy(filePath+"/AAC/ConformanceBitStreams/aac_lc/L5_11025.aac",path);
				SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
				Browser.getBrowserInstance().delay(30);
				SuiteUtility.accessSuiteUtility().filecopy(filePath+"/AAC/ConformanceBitStreams/aac_lc/L5_12000.aac",path);
				Browser.getBrowserInstance().delay(10);
				
				list.clear();
				list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		        if(list.size()==2 && list.contains("L5_12000.aac")&& list.contains("L5_11025.aac")){
		        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] :Baton would schedule all tasks copied at step 7 and step 9.. .. .........", 1,"EQ",1,1);
		        	 return;
		        	 
		        }
		        else{
		        	 this.objBrowser.objTLM
			     		.addReport(" [Report::MonitorTask] :Baton would schedule all tasks copied at step 7 and step 9.. .. .........", 1,"EQ",0,1);
		        	 
		        }
				
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_305 ..... ",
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
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_305";
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
	
	}

}
