package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONObject;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import io.restassured.response.Response;

public class POS_GUI_J414 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that Default Report Template is displayed in Registered Smart Folder Post Qc action");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J414");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J414(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J414",1);
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for SF_A_714 ..... ",

				1);
		
		
		String reportID = RestApiCaller.accessRestApiCaller().getGivenReportTemplateId("Baton Compact Report", null);
		
		JSONObject objSettings = new JSONObject();
		objSettings.put("reportTemplate", reportID);
		String res = RestApiCaller.accessRestApiCaller().updateMyPreferences(objSettings);
		
		if (!res.equals("My Preferences are updated successfully.")) {
			this.objBrowser.objTLM.addReport(" [ REPORT | Monitor ] : Issue while UPdating My preference. Hence Exiting the Test Case.", 1, "EQ", 0, 1);
			return;
		}
		
		
	/**
	 * Register Smart Folder
	 *
	 */
	
	String path = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_714");
	SmartFolder.accessSmartFolder().createNewDirectorywithPath(path);
	String moveLocation = SmartFolder.accessSmartFolder().getSmartFolderPath("SF_A_714_moveLocation");
	SmartFolder.accessSmartFolder().createNewDirectorywithPath(moveLocation);
	
	String SFId = new JSONObject(RestApiCaller.accessRestApiCaller().registerSmartFolder(path, "SF_A_714", "SmartFolder REST API", null).getBody().asString()).optString("id", null);
	
	if (SFId == null) {
		TLM.accessTLM().addReport("Exiting the Test Case as Smart Folder is Not Registered.", 1);
		return;
	}
	
	String filePath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
	
	SuiteUtility.accessSuiteUtility().filecopy(filePath+"/MP3/Main Hoon Don.mp3", path);
	
	/**
	 * Change the Smart folder to Advance mode
	 */
	//SmartFolder.accessSmartFolder().changeSmartFoldertoAdvanceMode(path);
	
	Response response_Filters = null;

	TreeMap<String, TreeMap<String, String[]>> outermap = new TreeMap<String, TreeMap<String, String[]>>();
	TreeMap<String, String[]> innermap = new TreeMap<String, String[]>();
	TreeMap<String, String[]> innerMap1 = new TreeMap<String, String[]>();
	TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
	innermap.put("Filter Name", new String[] { "Test" });
	outermap.put("Basic Information", innermap);
	innerMap1.put("File Properties", new String[] { "file_name", "matches", "*.*" });
	outermap.put("Criteria selection:", innerMap1);
	innerMap2.put("qc", new String[] { "Global Test Plan", "normal", "", "" });
	outermap.put("Perform this action", innerMap2);
	response_Filters = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().addPrePostFilters_RESTAPI(outermap, SFId,
			"Pre QC", null);
	if (response_Filters.getStatusCode() != 200) {
		TLM.accessTLM().addReport(
				"[ SmartFolder REST ] Unable To Add Filter in Smart Folder. Hence Exiting The Test Case. >> Response Is >> "
						+ response_Filters.getBody().asString(),
				1, "EQ", 0, 1);
		return;
	}
	  
	  //Adding POst QC
	  
	   outermap= new TreeMap<String, TreeMap<String,String[]>>();
	   innermap= new TreeMap<String, String[]>();
	   innerMap1= new TreeMap<String, String[]>();
	   innerMap2= new TreeMap<String, String[]>();
	   innermap.put("Filter Name", new String[]{"PostName"});
	   outermap.put("Basic Information", innermap);
	   innerMap1.put("File Properties", new String[]{"File Name","matches","*.*"});
	   outermap.put("Criteria selection:", innerMap1);
	   innerMap2.put("Copy Report", new String[]{"PDF",moveLocation,"Detailed Report"});
	   outermap.put("Perform this action", innerMap2);
	   SmartFolder.accessSmartFolder().addPrePostQC(outermap,path,"Post QC");
	   
	  
		
		/**
	   * Now Click on Resume watching 
	   */
	  
		
		TreeMap<String,String> map1= new TreeMap<String,String>();
		map1.put("Description:","This is the Clone Smart Folder ");
		map1.put("Select folder:",clonePath);
		map1.put("Name:","watch_1");
		SmartFolder.accessSmartFolder().cloneSmartFolder(map1, path);
		
	  ArrayList<String> list=new ArrayList<String>();
	  list.add(clonePath);
	  SmartFolder.accessSmartFolder().smartFolderResumeWatching(list, "Pick up files which have been added in meantime");
	  list.clear();
	  list = (ArrayList<String>) MonitorTask.accessMonitorTask().getAllTaskWithIncreasedTimeLimit_UsingAPI_For_SF();
	   if(list.size()==1  && list.contains("Main Hoon Don.mp3")){
	    	 this.objBrowser.objTLM
	 		.addReport("MESS :Baton schedule correct files from the Smart Folder. . ..", 1,"EQ",1,1);
	    	 
	    }
	   else{
	   this.objBrowser.objTLM
		.addReport("MESS :Baton schedule correct files from the Smart Folder. .." + list, 1,"EQ",0,1);
	   
	   return;
	   }
	   MonitorTask.accessMonitorTask().waitForTaskFinished();
	   String taskID = SmartFolder.accessSmartFolder().checkForFilesOnTaskPage();
	   int count = 0;
	   int flag=0;
		while(count<10){
			
			List<String> movelist= new ArrayList<String>();
			movelist=SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
		    	if(movelist.size()==1 
		    			){
		    		
		    		flag=1;
		    		break;
		    	}
		    	
			else{
	    		count+=1;
	    		Browser.getBrowserInstance().delay(10);
	    	}
		    }
		this.objBrowser.objTLM.addReport(
					" [ REPORT | Smart Folder ] :MESS : Copy Report is working fine....."
							 + " .. ", 1, "EQ", flag, 1);
		
		List<String> files= new ArrayList<String>();
		files = SuiteUtility.accessSuiteUtility().searchFiles(new File(moveLocation),"(.*)", "pattern");
		String fileToBe = files.get(0);
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Smart Folder ] :MESS : File is Getting Renamed, if done via Clone Smart Folder .. ", 1, "EQ", fileToBe.equals("0_"+taskID+"_"+"Main Hoon Don.pdf")?1:0, 1);
			      
		  
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J414", 1);
		/**
		 * Delete the created Smart Folder.
		 */
		SmartFolder.accessSmartFolder().deleteSmartFolder();
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}
