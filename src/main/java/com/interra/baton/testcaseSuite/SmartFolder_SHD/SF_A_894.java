package com.interra.baton.testcaseSuite.SmartFolder_SHD;
import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.JSONArray;
import org.json.JSONObject;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.SmartFolderOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Parser;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import io.restassured.response.Response;

public class SF_A_894 {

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
						"<Verify on one content location: Verify that the value entered in the start timecode field should be displayed correctly in filter preview..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "SF_A_894");
		attributeMap
				.put("SVN_REVISION",
						"");
	}

	public SF_A_894(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author : Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | executeTestcase ] : Execution initiated for SF_A_894 ..... ",
		
						1);

	/*
		1. Register one smart folder.
		2. Enable the advanced mode for this smart folder.
		3. Click to edit the Pre-QC filter.
		4. Select Matches any of the criteria.
		Select Content->Start timecode.
		5. Select between option and specify value like:
		09:59:59:000 - 10:00:00:000 and save.
		6. On the filter page, select the filter and check the values in the filter preview below.
		*/
		

	    String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
       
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
			 SF = SmartFolder.accessSmartFolder().registerSFUsingRESTAPI( path, "SF_A_894" , "SmartFolder REST API");
			 responseobj = new JSONObject(SF.getBody().asString());

			 // Smart Folder ID
			 SFId = responseobj.getString("id");
			 
			
			// Create the main parameters
		        TreeMap<String, Object> outerMap = new TreeMap<>();
		        
		        // Create action parameters
		        outerMap.put("action", "add_filter");
		        
		        // Create the filter parameters
		        TreeMap<String, Object> filterMap = new TreeMap<>();
		        filterMap.put("name", "SF_A_894_PREQC");
		        filterMap.put("match", "all");
		        filterMap.put("event", "FileReady");

		        // Create actions array
		        JSONArray actionsArray = new JSONArray();
		        JSONObject action = new JSONObject();
		        action.put("type", "qc");

		        // Create params for actions
		        JSONObject params = new JSONObject();
		        params.put("testplan", "AllFormatTestPlan");
		        params.put("priority", "normal");
		        params.put("version", "");
		        params.put("coresPerTask", "2");
		        action.put("params", params);

		        actionsArray.put(action);  // Add action to the array
		        filterMap.put("actions", actionsArray);  // Add actions array to filter

		        // Create criteria array
		        JSONArray criteriaArray = new JSONArray();
		        JSONObject criterion = new JSONObject();
		        criterion.put("left", "Start_Time_Code");

		        // Create right object with values
		        JSONObject right = new JSONObject();
		        right.put("value", "9:59:59:999");
		        right.put("value1", "10:00:00:000");
		        criterion.put("right", right);
		        criterion.put("operator", "between");

		        criteriaArray.put(criterion);  // Add criterion to the array
		        filterMap.put("criteria", criteriaArray);  // Add criteria array to filter

		        // Create notifications array (empty for now)
		        filterMap.put("notifications", new JSONArray());  // Empty notifications

		        // Add filter to the outer map
		        outerMap.put("filter", filterMap);

		        // Convert to JSON for output
		        JSONObject json =  Parser.buildJsonFromTreeMap(outerMap);
		        System.out.println(json.toString(2)); // Pretty print
		    
//			JSONObject root = new JSONObject();
//	        root.put("action", "add_filter");
//	
//	        // Create the filter JSON object
//	        JSONObject filter = new JSONObject();
//			
//			filter.put("name", "SF_A_894_PREQC");
//	        filter.put("match", "all");
//	        filter.put("event", "FileReady");
//	
//	        // Create actions array
//	        JSONArray actions = new JSONArray();
//	        JSONObject action = new JSONObject();
//	        action.put("type", "qc");
//	
//	        // Create params object
//	        JSONObject params = new JSONObject();
//	        params.put("testplan", "AllFormatTestPlan");
//	        params.put("priority", "normal");
//	        params.put("version", "");
//	        params.put("coresPerTask", "2");
//	        action.put("params", params);
//	
//	        actions.put(action);
//	        filter.put("actions", actions);
//	
//	        // Create criteria array
//	        JSONArray criteria = new JSONArray();
//	        JSONObject criterion = new JSONObject();
//	        criterion.put("left", "Start_Time_Code");
//	
//	        // Create right object
//	        JSONObject right = new JSONObject();
//	        right.put("value", "9:59:59:999");
//	        right.put("value1", "10:00:00:000");
//	        criterion.put("right", right);
//	        criterion.put("operator", "between");
//	
//	        criteria.put(criterion);
//	        filter.put("criteria", criteria);
//	
//	        // Create notifications array
//	        JSONArray notifications = new JSONArray();
//	        filter.put("notifications", notifications);
//	
//	        // Add filter to the root
//	        root.put("filter", filter);
//	
//	        // Convert to JSON string
//	        String jsonString = root.toString(2); 
//	        System.out.println(jsonString);
//			
						 
	        Response pre_filter = SmartFolder.accessSmartFolder().addFilterUsingRESTAPI(SFId, json);
	        
	        if(SuiteUtility.accessSuiteUtility().getMachinePlatform()=="Win"){
				path=path.replaceAll("/", "\\\\");
			System.out.println("The smart Folder Path is    "+path);
			}
			else{
				System.out.println("Code is running in Mac");
			}
	        SmartFolder.accessSmartFolder().selectoptionfromTaskDropDown(
					"Folders/SmartFolders/List");
			Browser.getBrowserInstance().delay(5);
			SmartFolder.accessSmartFolder().openSmartFolder(path);
	        SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Start Timecode");
	        System.out.println(pre_filter.getBody().asString());
	        String ResponseMsg = pre_filter.getBody().asString();
			int flag = 0;
			  
		    List<WebElement> spanElements = SuiteUtility.accessSuiteUtility().getSpanElementsInDiv("prefiltersInfoView");
	
	        // Define the complete sentence to check
	        String sentenceToCheck = "9:59:59:999 and 10:00:00:000";
	        boolean sentenceFound = false;
	
	        // Check each span for the complete sentence
	        for (WebElement span : spanElements) {
	            if (span.getText().contains(sentenceToCheck)) {
	                sentenceFound = true;
	                break;
	            }
	        }
	
	        // Output result
	        if (sentenceFound) {
	        	TLM.accessTLM().addReport("[REPORT | Testcase] : The start timecode values entered in the filter should be displayed correctly here. ",1,"EQ",1, 1);
				        } else {
				        	TLM.accessTLM().addReport("[REPORT | Testcase] :The start timecode values entered in the filter should be displayed correctly here.",1,"EQ",0, 1);       
				       }
				
	        
			  
			  System.out.println(SFId);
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
						" [ Testcase | cleanState ] : Execution initiated for SF_A_894 ..... ",
						1);
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			e.printStackTrace();
		}
		
	
	}
}
