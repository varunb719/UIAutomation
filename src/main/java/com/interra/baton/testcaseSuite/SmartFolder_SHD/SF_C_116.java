package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class SF_C_116 {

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
						"Verify that Smart Folder Schedules Only Elementary ARRIHDE and ARRIRAW Files under MXF in case Video Format criteria is specified in Smart Folder and Post QC Operation are performed on that File if Post QC Filter criteria is specified as Video Format as ARRIHDE and ARRIRAW"+
				"Verify that Now  format Arrihde and ARRIRAW are getting displayed in Smart Folder Pre and Post QC Folder under Video format critieria");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "SF_C_116, SF_C_115");
		attributeMap
				.put("SVN_REVISION",
						"");
	}

	public SF_C_116(Browser browser) {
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
						" [ Testcase | executeTestcase ] : Execution initiated for SF_C_116 ..... ",
		
						1);
		
//		Empty Scan Record Table.
		SmartFolder.accessSmartFolder().deleteAllScanRecords();
//		/** Register Smart Folder**/
		String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_116");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
		String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_116_moveLocation");
		SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
		
		
		Response smartFolder = null;
		JSONObject responseobj;
		String SFId ;
		smartFolder = RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_C_116" , "SmartFolder REST API", null);
		responseobj = new JSONObject(smartFolder.getBody().asString());
		SFId = responseobj.getString("id");
		
		String filePath = SuiteUtility.accessSuiteUtility().get88Location();
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/BatonQA/BatonTestingSetup/BatonQA/JIRA_Issues/Arri/P001C003_220310_4K_16by9_UHD_6400ES_H+V_hde.mxf",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/BatonQA/BatonTestingSetup/BatonQA/JIRA_Issues/Arri/P003C003_220317_V-Flop.mxf",path);
		SuiteUtility.accessSuiteUtility().filecopy(filePath+"/BatonQA/BatonTestingSetup/BatonQA/JIRA_Issues/Arri/B002C006_180327_R1ZA/B002C006_180327_R1ZA.1092548.arx",path);
	    /*Adding the Pre QC condition*/
		  TreeMap<String, TreeMap<String,String[]>> outermap= new TreeMap<String, TreeMap<String,String[]>>();
		  TreeMap<String, String[]> innemap= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap1= new TreeMap<String, String[]>();
		  TreeMap<String, String[]> inneMap2= new TreeMap<String, String[]>();
		  innemap.put("Filter Name", new String[]{"PreQC"});
		  outermap.put("Basic Information", innemap);
		  inneMap1.put("Video", new String[]{"Video Format","is in","ARRIHDE Video", "ARRIRAW Video"});	
		  outermap.put("Criteria selection:", inneMap1);
		  inneMap2.put("QC", new String[]{"QuickTime MP4 Test Plan"});
		  outermap.put("Perform this action", inneMap2);
		  SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Pre QC");
		  
		 /**
		  * Now Add Post QC
		  */
		  outermap= new TreeMap<String, TreeMap<String,String[]>>();
		   innemap= new TreeMap<String, String[]>();
		   inneMap1= new TreeMap<String, String[]>();
		   inneMap2= new TreeMap<String, String[]>();
		   innemap.put("Filter Name", new String[]{"POSTQC"});
		   outermap.put("Basic Information", innemap);
		   inneMap1.put("Video", new String[]{"Video Format","is in","ARRIHDE Video", "ARRIRAW Video"});	
		   outermap.put("Criteria selection:", inneMap1);
		   inneMap2.put("Move", new String[]{moveLocation});
		   outermap.put("Perform this action", inneMap2);
		   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
		  
		   JSONArray listSF = new JSONArray();
			listSF.put(SFId);
			RestApiCaller.accessRestApiCaller().resumeWatchingSmartFolder(listSF, "Pick up files which have been added in meantime");
			ArrayList<String> list = new ArrayList<String>();
			list.clear();
			list.add("P001C003_220310_4K_16by9_UHD_6400ES_H+V_hde.mxf");
			list.add("P003C003_220317_V-Flop.mxf");
			list.add("B002C006_180327_R1ZA.1092548.arx");
			Boolean expected =  MonitorTask.accessMonitorTask().waitForExpectedFilesUsingAPI_For_SF(list);
			if (!expected) {
				this.objBrowser.objTLM.addReport(
						" [Report::MonitorTask] : The Expected file " + list + " has not come with in timelimit.", 1, "EQ", 0, 1);
				return;
			}
			
	        
	        MonitorTask.accessMonitorTask().waitForTaskFinished();
		     int count = 0;
		     int flag=0;
				while(count<30){
					List<String> originlist2= new ArrayList<String>();
					originlist2=SuiteUtility.accessSuiteUtility().searchFiles(new File(path),"(.*)", "pattern");
					List<String> originlist= new ArrayList<String>();
					originlist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
					if(originlist.size()==3 && originlist2.size()==0){
				    	
				    		flag=1;
				    		break;
				    	}
				    	
					
					else{
			    		count+=1;
			    		Browser.getBrowserInstance().delay(10);
			    	}
				    }
				this.objBrowser.objTLM.addReport(
		  				" [ REPORT | Smart Folder ] :MESS : New Format ARRIRAW Video and ARRIHDE Video is added under Video Format Section of Smart Folder and is runnig fine for Smart Folders."
		  						 + " .. ", 1, "EQ", flag, 1);
	      
		}
		
	
	
	
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for SF_C_033 ..... ",
						1);
		
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
			}
			catch(Exception e){
				
			}
		
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_116"));
		SuiteUtility.accessSuiteUtility().deleteFolder(SmartFolder.accessSmartFolder().getSmartFolderPath("SF_C_116_moveLocation"));
		
	
	}

}
