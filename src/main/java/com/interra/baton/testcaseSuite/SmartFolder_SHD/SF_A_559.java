package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class SF_A_559 {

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
		attributeMap.put("SCENARIO","Check that manual file schedule is working properly if OP-59 is selected in the filter");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_A_559");
		attributeMap
				.put("SVN_REVISION",
						"68489");
	}

	public SF_A_559(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * @throws IOException 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException, IOException {
		
		
		
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_559 ..... ",
		
						1);
		/**
		 * Register Smart Folder
		 *
		 */
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "SF_A_559");
		Testplan.accessTestplan().openTestplan("SF_A_559");
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map1.put("Loudness(OP-59)", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		
	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+File.separator+"BatonDump"+File.separator+"WatchDump"+File.separator+"watch_1";
	    String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2"; 
	    
	    String filePath = SuiteUtility.accessSuiteUtility().get88Location();
	    
	    
	    SuiteUtility.accessSuiteUtility().filecopy(filePath+"/BatonQA/BatonTestingSetup/BatonQA/IBC-2019/Baton/streams/BCC/Streams/Loudness/itu_loudness.mov", path);
	    
	    
		TreeMap<String, String[]> map= new TreeMap<String, String[]>();
		map.put("Path",new String[]{path});
		map.put("Name:",new String[]{ "SmartFolderAutomation"});
	
		
		String SF_ID = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_A_559" , "SmartFolder REST API", null).getBody().asString()).optString("id", null);
		if (SF_ID == null) {
			TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
			return;
		}
	    
	    /**
	     * Adding the Pre QC condition
	     */
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("File Properties", new String[]{"file_name","matches","*.*"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("qc", new String[]{"SF_A_559","normal", "", ""});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SF_ID, "Pre QC", null);
		  
		  
		  
		  /**
		   * Now Post QC
		   */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  innemap= new TreeMap<String, String[]>();
		  inneMap1= new TreeMap<String, String[]>();
		  inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"Test Post"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("qc", new String[]{"error_types","is_in","Loudness(OP-59)"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("move", new String[]{moveLocation});
		  outermap.put("Perform this action", inneMap2);
		  
		  SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap,SF_ID,"Post QC", null);
		  
		  Browser.getBrowserInstance().setAPIStepMark(1);
		  Folders.accessFolders().scheduleTask(path + "\\itu_loudness.mov", "SF_A_559", "null");
		  
		  String xpathButton = "//input[@data-dojo-attach-point='existingFilterBtn']";
			WebElement buttonElem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpathButton));
			this.objBrowser.objTLM.addReport(
					" [Report::MonitorTask] : Clicked on the Apply Esisting button on popup .......", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(buttonElem), 1);
			
			Browser.getBrowserInstance().delay(5);
			
		  
		  ArrayList<String> list=new ArrayList<String>();
		  list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	       if(list.size()==1 && list.contains("itu_loudness.mov")){
	        	 this.objBrowser.objTLM
	     		.addReport("MESS : Manually File Scheduled From Smart Folder.", 1,"EQ",1,1);
	        	 
	        }
	       else{
	       this.objBrowser.objTLM
    		.addReport("MESS : Manually File Scheduled From Smart Folder." + list, 1,"EQ",0,1);
	       
	       return;
	       }
	       MonitorTask.accessMonitorTask().waitForTaskFinished();
	       
	       int count = 0;
			while(count<20){
				
				List<String> originlist= new ArrayList<String>();
				List<String> movelist= new ArrayList<String>();
				originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
				movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
				if(originlist.size()==0){
			    	if(movelist.size()==1 && movelist.contains("itu_loudness.mov") ){
			    		this.objBrowser.objTLM.addReport(
			      				" [ REPORT | Smart Folder ] :MESS : OP 59 filter is working fine"
			      						 + " .. ", 1, "EQ", 1, 1);
			    		return;
			    	}
			    	
				}
				else{
		    		count+=1;
		    		Browser.getBrowserInstance().delay(10);
		    	}
			    }
			this.objBrowser.objTLM.addReport(
	  				" [ REPORT | Smart Folder ] :MESS : OP 59 filter is working fine"
	  						 + " .. ", 1, "EQ", 0, 1);   
	}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_559 ..... ",
						1);
		SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("SF_A_559");
		
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_2"; 
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(path);
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(moveLocation);
		
	}

}
