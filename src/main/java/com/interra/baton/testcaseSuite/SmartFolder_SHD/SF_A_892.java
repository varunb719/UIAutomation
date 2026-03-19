package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import io.restassured.response.Response;

public class SF_A_892 {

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
						"<Verify on one content location: Verify that if multiple start timecode criteria are created, it is working fine in smart folder Pre-QC filter.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_892");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_A_892(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_892 ..... ",
		
						1);

		/*1. Register one smart folder.
		2. Enable the advanced mode for this smart folder.
		3. Click to edit the Pre-QC filter.
		4. Select Matches any of the criteria.
		Select Content->Start timecode and specify criteria as 'between' 09:59:59:000 and 10:00:00:000
		Click on +
		Select Content->Start timecode and specify criteria as 'between' 01:00:00:000 and 02:00:00:000
		5. Save the filter and resume watching.
		6. Copy the files mentioned in the input in this smart folder.
		
		"1. \\192.168.4.66\sas\Baton Regression\Oliver_Data\Data1\TestStreams\MXFStreams\MediaSet\Mediaset Trace DolbyE.mxf
2. \\192.168.4.66\sas\Baton Regression\Oliver_Data\Data1\TestStreams\MXFStreams\MediaSet\testop47SeaChange.mxf
3. \\192.168.4.66\sas\Baton Regression\Oliver_Data\Data1\TestStreams\MXFStreams\MediaSet\MDS_SD_dolbyE on 5678.mxf
4. \\192.168.4.66\sas\Baton Regression\Oliver_Data\Data1\TestStreams\MXFStreams\MediaSet\WSS SOTTOTITOLI.mxf
5. \\192.168.4.66\sas\Baton Regression\Oliver_Data\Data1\TestStreams\MXFStreams\MediaSet\clip-fha_d10.mxf"

"Stream 1, 4 and 5 should not be scheduled.
Stream 2 and 3 should be scheduled."
		*/
		 String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		 String moveLocation= SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/play_1";
			
	       
		    if (SuiteUtility.accessSuiteUtility().getMachinePlatform() == "Win") {
		    	path = path.replaceAll("/", "\\\\");
				System.out.println("The smart Folder Path is    " + path);
			} else {
				System.out.println("Code is running in Mac");
			}
			Response SF ;
			JSONObject responseobj;
			String SFId ;
			try {
				 // Register Smart Folder using REST API 
				SF = SmartFolder.accessSmartFolder().registerSFUsingRESTAPI( path, "SF_A_892" , "SmartFolder REST API");
		
			/**
			 * Adding the Pre QC condition
			 */
			  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
			  TreeMap<String, String[]> inneMap3= new TreeMap<String, String[]>();
			  innemap.put("Filter Name", new String[]{"PreQC"});
			  outermap.put("Basic Information", innemap);
			  inneMap1.put("Content", new String[]{"Start Timecode","between","09:59:59:999" , "10:00:00:000"});	
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
			  outermap.put("Perform this action", inneMap2);		  
			  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
			  
			  outermap= new TreeMap<String, TreeMap<String,String[]>>();
			  inneMap1.put("Content", new String[]{"Start Timecode","between","01:00:00:00","02:00:00:00"});	
			  outermap.put("Criteria selection:", inneMap1);
			  inneMap2.put("QC", new String[]{"AllFormatTestPlan"});
			  outermap.put("Perform this action", inneMap2);
			  
			  inneMap3.put("Match Criteria :", new String[]{"Match any of the following"});
			  outermap.put("Basic Information", inneMap3);		  		  
			  SmartFolder.accessSmartFolder().editSmartFolderAdvancemode(outermap,path,"PreQC");
			  
			    
			String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
			
			
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/MediaSet/Mediaset Tracce DolbyE.mxf", path);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/MediaSet/testop47SeaChange.mxf", path);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/MediaSet/MDS_SD_dolbyE on 5678.mxf", path);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/MediaSet/WSS SOTTOTITOLI.mxf", path);
			SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MXFStreams/MediaSet/clip-fha_d10.mxf", path);
			
			 /**
			   * Now Click on Resume watching 
			   */
			  
			  ArrayList<String> list=new ArrayList<String>();
			  list.add(path);
			SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
		     list.clear();
		     list=(ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
		       if(list.size()==2  && list.contains("testop47SeaChange.mxf")&& list.contains("MDS_SD_dolbyE on 5678.mxf") ){
		        	 this.objBrowser.objTLM
		     		.addReport("MESS :Baton schedule correct files from the Smart Folder. . ..", 1,"EQ",1,1);
		        	 
		        }
		       else{
		       this.objBrowser.objTLM
	    		.addReport("MESS :Baton schedule correct files from the Smart Folder. .." + list, 1,"EQ",0,1);
		       
		       return;
		       }
		         
		}
		catch (UnsupportedEncodingException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
			
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_A_886 ..... ",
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
		String copyLocation= SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/WatchDump/quar_2";
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(copyLocation);
	
	}
}
