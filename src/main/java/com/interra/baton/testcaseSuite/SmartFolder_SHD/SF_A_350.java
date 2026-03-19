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

public class SF_A_350 {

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
						"<Verify that the file is deleted if it is present in sub-folders of the registered root folder.'.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_350");
		attributeMap
				.put("SVN_REVISION",
						"72734");
	}

	public SF_A_350(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_350 ..... ",
		
						1);
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		File f= new File(path + "/Test1");
		if(!f.exists()){
			f.mkdir();
		}
		
		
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
	     * No need to Ignore sub-folder as by default the parameter is OFF 
	     */
	    
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PREQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"Audio Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		  String filePath = SuiteUtility.accessSuiteUtility().getLocalTestStreamPath();
		    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/smallStream/asdf.mp3",  path);
		    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/smallStream/small.mp3",  path+"/Test1");
		    
			  outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  innemap= new TreeMap<String, String[]>();
			   inneMap1= new TreeMap<String, String[]>();
			   inneMap2= new TreeMap<String, String[]>();
			  innemap.put("Filter Name", new String[]{"POSTQC"});
			  outermap.put("Basic Information", innemap);
			  inneMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("Delete", new String[]{});
			  outermap.put("Perform this action", inneMap2);
			  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");	    
		    
		  /**
		   * Now Click on Resume watching 
		   */
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list.add(path);
		SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		
		list.clear();
		
list= (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();

if(list.size()==2 && list.contains("small.mp3")&& list.contains("asdf.mp3") ){
  	 this.objBrowser.objTLM
		.addReport(" [Report::SmartFolder] : Baton would QC the stream placed inside the smart folder................", 1,"EQ",1,1);
 
  }
else{
this.objBrowser.objTLM
.addReport(" [Report::SmartFolder] : Baton would QC the stream placed inside the smart folder   "+ list+".................", 1,"EQ",0,1);
	}
	MonitorTask.accessMonitorTask().waitForTaskFinished();
	 int count = 0;
     int flag=0;
		while(count<30){
			List<String> originlist2= new ArrayList<String>();
			originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
			List<String> originlist= new ArrayList<String>();
			originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path+"/Test1"),"(.*)", "pattern");
			if(originlist.size()==0 ){
		    	if(originlist2.size()==0  ){
		    		flag=1;
		    		break;
		    	}
			}
			
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		this.objBrowser.objTLM.addReport(
  				" [ REPORT | Smart Folder ] :MESS : Delete operation is working fine....."
  						 + " .. ", 1, "EQ", flag, 1);
	
	
	
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_350 ..... ",
						1);
		/**  Delete Task. */
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		
		
		try{
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}
