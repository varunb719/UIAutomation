package com.interra.baton.testcaseSuite.SmartFolder_SHD;

import java.io.UnsupportedEncodingException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import org.json.JSONArray;

import org.json.JSONObject;
import org.json.simple.JSONValue;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.apiSpecificLib.SmartFolder_RestAPIs;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.http.ContentType;
import io.restassured.response.Response;


public class SF_A_888 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<Verify on one content location: Verify that  error should be reported on Entering an invalid path in Field “path” of execute script action in Pre and Post QC filter when registered through API>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "SF_A_888");
		attributeMap.put("SVN_REVISION","");
	}

	public SF_A_888(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws UnsupportedEncodingException {
		try{
			SmartFolder.accessSmartFolder().deleteSmartFolderAPI();
		}
		catch(Exception e){
			
		}
		String path=SuiteUtility.accessSuiteUtility().getSharedLocationPath()+"/BatonDump/WatchDump/watch_1";
		System.out.println(path);
		Response SF ;
		JSONObject responseobj;
		String SFId = "";;
		// Register Smart Folder using REST API 
		 SF = SmartFolder_RestAPIs.accessSmartFolder_RestAPIs().registerSFUsingRESTAPI( path, "SF_A_888" , "SmartFolder REST API", token);
		 responseobj = new JSONObject(SF.getBody().asString());
		
		 // Smart Folder ID
		 SFId = responseobj.getString("id");
			 // Register Smart Folder using REST API 
			 Response response = null; 
			 
			 //pre-qc filter for executal
		     JSONObject json = new JSONObject();
		        
			    json.put("action", "pre_filter");

	            JSONObject filter = new JSONObject();
	            filter.put("name", "SF_A_888");
	            filter.put("match", "all");
	            filter.put("event", "FileVerified");

	            // Construct actions array
	            JSONArray actions = new JSONArray();
	            JSONObject action = new JSONObject();
	            action.put("type", "executescript");

	            JSONObject params = new JSONObject();
	            params.put("variables", "D:\\BATON & BMP setups\\BATON latest\\new build\\9.0M1\\Lic script\\File_schedule.py");
	            params.put("scripttype", "Asynchronous");
	            params.put("timeout", "");
	            params.put("executable", "\\192.168.4.76\\test\\SF_script\\SF_EXECUTABLE.py");

	            action.put("params", params);
	            actions.put(action);
	            filter.put("actions", actions);

	            // Construct criteria array
	            JSONArray criteria = new JSONArray();
	            JSONObject criterion = new JSONObject();
	            criterion.put("operator", "matches");
	            criterion.put("left", "file_name");
	            criterion.put("right", "*");
	            criteria.put(criterion);

	            filter.put("criteria", criteria);
	            filter.put("notifications", new JSONArray()); // Empty notifications array

	            json.put("filter", filter);
	            
	            Response pre_filter = null;
				try {
					pre_filter = SmartFolder.accessSmartFolder().addFilterUsingRESTAPI(SFId, json);
				} catch (UnsupportedEncodingException e) {
					// TODO Auto-generated catch block
					e.printStackTrace();
				}
	            System.out.println(pre_filter.getBody().asString());
	            String ResponseMsg = pre_filter.getBody().asString();
	            
	            if(ResponseMsg.contains("Invalid action")) {
	            
	            	TLM.accessTLM().addReport(
	      				" [ REPORT | Smart Folder | SF_A_888 ] :MESS :error should be reported on Entering a invalid path in Field ï¿½pathï¿½ of execute script action"
	      				+ " in Pre and Post QC filter using REST API.. ......"
	      						 + " .. ", 1, "EQ", 1, 1);
	            }
	            else {
	            	System.out.println("Msg = " + ResponseMsg);
	            	TLM.accessTLM().addReport(
		      				" [ REPORT | Smart Folder | SF_A_888 ] :MESS :error should be reported on Entering a invalid path in Field ï¿½pathï¿½ of execute script action"
		      				+ " in Pre and Post QC filter using REST API.. ......"
		      						 + " .. ", 1, "EQ", 0, 1);
		            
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
	
	}

}
