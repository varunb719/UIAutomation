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

public class SF_A_789 {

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
						"Verify that  remaining actions happens , if Correct operation fails. -with Delete operation.>");
		attributeMap.put("JIRA_ID", "BTN-35377");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_789");
		attributeMap
				.put("SVN_REVISION",
						"71438");
		
	}

	public SF_A_789(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_789 ..... ",
		
						1);
		
		/**
		 * Register Smart Folder
		 *
		 */
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_789";
	    String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_789_Move";
	    SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
	    SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
	    
		
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
//		SmartFolder.accessSmartFolder().registerSmartFolder(map);
		String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Err_Omkara.mp3",path);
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
		  
		 
		  
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"PostName"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Correct", new String[]{"Interra",moveLocation});
		   outermap.put("Perform this action", inneMap2);
		  
		 
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  /**
		   * After   adDding Post QC Edit The Filter
		   */
		   outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   TreeMap<String, String[]> inneMap6= new TreeMap<String, String[]>();
		   inneMap6.put("Delete", new String[]{});
			
			outermap.put("Perform these actions", inneMap6);
			SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PostName");
		  
			 TreeMap<String, String> set=new TreeMap<String, String>();
				TreeMap<String,TreeMap<Integer,TreeMap<String,String>>> outermap1=new TreeMap<String, TreeMap<Integer,TreeMap<String,String>>>();
				set.put("Perform remaining actions, if any action fails","ON");
			    SmartFolder.accessSmartFolder().editSmartFolderSettings(path, set, outermap1);
		   /**
			   * Now Click on Resume watching 
			   */
			
			
			ArrayList<String> list=new ArrayList<String>();
			list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	
						
			list.clear();
//			Browser.getBrowserInstance().delay(30);
			list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	        if(list.size()==1 && list.get(0).equals("Err_Omkara.mp3")){
	        	 this.objBrowser.objTLM
	     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder .......", 1,"EQ",1,1);
	        	 
	        }
	        else{
	        	 this.objBrowser.objTLM
		     		.addReport(" [Report::MonitorTask] : The File is Scheduled by Smart Folder ...."+list, 1,"EQ",0,1);
	        
	        }
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
	        Browser.getBrowserInstance().delay(90);
		     int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					
					if(originlist.size()==0){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS :Correct to Corrected folder is not heppening (correct behaviour) -Delete should happen ....."
		  						 + " .. ", 1, "EQ", flag, 1);
	      
			

		  
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_789 ..... ",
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
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_789";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/SF_A_789_Move";
		 
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(path);
		SmartFolder.accessSmartFolder().deleteCreatedDirectory(moveLocation);
	
	}

}
