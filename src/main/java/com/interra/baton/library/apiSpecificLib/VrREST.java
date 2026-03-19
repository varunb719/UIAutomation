package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSchemaLib.TestPlan_RestAPI_Schema;
import com.interra.baton.library.apiSchemaLib.VR_RestAPI_Schema;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

public class VrREST {

	
	private String urlToRead = null;
	private Browser objBrowser = null;

	public VrREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}
	
	public String ignoreActions(String action, String taskID) {
		TLM.accessTLM().addReport("[vrapi] Calling  api ignore action...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("action", action);
		
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/report_review_actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, null);

		System.out.println(resp.getStatusCode());
		if (resp.getStatusCode() == 200) {
			System.out.println("Ignore action  ");
			returnMsg = action + " ignore ";
		}
		return returnMsg;
	}
	
	
	public String reviewButtonAction(String action, String taskID) {
		TLM.accessTLM().addReport("[vrapi] Calling  api  action...", 1);
		String returnMsg = null;
		Response resp = null;
		if(action == "Start Review") {
			action  = "startreview";
		}else if (action == "Finish Review") {
			action  = "finishreview";
		}
		else if ( action.equals("Abort Review")) {
			action = "";
		}
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("reviewState", action);
				
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/update_report_review";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, null);
		System.out.println(resp.getStatusCode());
		WebUtility.accessWebUtility().refreshBrowser();
		if(action == "Finish Review") {
			TLM.taskID_REST = null;
		}
		if (resp.getStatusCode() == 200) {
			returnMsg = action + " Status code == " + resp.getStatusCode();
		}
		
		return returnMsg;
	}
	
	public String addReportComment(String taskID, String comment, String star) {
		TLM.accessTLM().addReport("[vrapi] Calling  api Add Report  action...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject VR_ReportCommentActualSchema = VR_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().editReportCommentSchema();

		VR_ReportCommentActualSchema.put("comment", comment);
		 
		VR_ReportCommentActualSchema.put("rating", star);
		
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/ratings";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, VR_ReportCommentActualSchema, null);
		if (resp.getStatusCode() == 200) {
			returnMsg = comment + " with ratings added, Status code == " + resp.getStatusCode();
		}
		else {
			System.out.println(resp.getStatusCode() );
		}
		return returnMsg;
	}
	
	public String editReportComment(String taskID, String comment, String star) {
		TLM.accessTLM().addReport("[vrapi] Calling  api Edit Report  action...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject VR_ReportCommentActualSchema = VR_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().editReportCommentSchema();

		VR_ReportCommentActualSchema.put("comment", comment);
		 
		VR_ReportCommentActualSchema.put("rating", star);
		
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/ratings";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, VR_ReportCommentActualSchema, null);
		if (resp.getStatusCode() == 200) {
			returnMsg = comment + " with ratings added, Status code == " + resp.getStatusCode();
		}
		return returnMsg;
	}

	public String addReportCommentWithoutRating(String taskID, String comment) {
		TLM.accessTLM().addReport("[vrapi] Calling  api Add Report without rating action...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject VR_ReportCommentActualSchema = VR_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().addReportCommentSchema();

		VR_ReportCommentActualSchema.remove("rating");

		VR_ReportCommentActualSchema.remove("fromJSON");
		
		VR_ReportCommentActualSchema.put("description", comment);		 
		
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/annotations";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, VR_ReportCommentActualSchema, null);
		System.out.println(resp.getStatusCode());
		System.out.println(resp.getBody().asString());
		if (resp.getStatusCode() == 200) {
			returnMsg = comment + " without  ratings added, Status code == " + resp.getStatusCode();
		}
		return returnMsg;
	}
	
	public String editReportCommentWithoutRating(String taskID, String comment) {
		TLM.accessTLM().addReport("[vrapi] Calling  api Add Report without rating action...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject VR_ReportCommentActualSchema = VR_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().editReportCommentSchema();

		VR_ReportCommentActualSchema.remove("rating");
		VR_ReportCommentActualSchema.put("description", comment);		 
		
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/annotations";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, VR_ReportCommentActualSchema, null);
		if (resp.getStatusCode() == 200) {
			returnMsg = comment + " without  ratings added, Status code == " + resp.getStatusCode();
		}
		return returnMsg;
	}
	
	public String getVRSummaryData1(String taskID) {
		TLM.accessTLM().addReport("[vrapi] Calling  api get summary of VR  action...", 1);
		String returnMsg = null;
		Response resp = null;
		
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/summary";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, null);
		if (resp.getStatusCode() == 200) {
			returnMsg = " GET API " +  resp.getStatusCode();
		}
		return returnMsg;
	}

	
//	public Map<String, TreeMap<String, ArrayList<String>>> getVRSummaryData(String taskID) {
//	    TLM.accessTLM().addReport("[vrapi] Calling API to get summary of VR action...", 1);
//	    Map<String, TreeMap<String, ArrayList<String>>> headerMap = new HashMap<>();
//	    
//	    try {
//	        String urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/" + taskID + "/summary";
//	        Response resp = RestCall.accessRestCall().doGet(urlToRead, null);
//	        
//	        if (resp.getStatusCode() == 200) {
//	            String jsonResponse = resp.getBody().asString();
//	            
//	            JSONObject obj = new JSONObject(jsonResponse);
//	            JSONArray contentArray = obj.getJSONArray("content");
//
//	            TreeMap<String, ArrayList<String>> sectionMap = new TreeMap<>();
//	            ArrayList<String> fieldList = new ArrayList<>();
//	            ArrayList<String> valueList = new ArrayList<>();
//
//	            for (int i = 0; i < contentArray.length(); i++) {
//	                JSONObject contentItem = contentArray.getJSONObject(i);
//	                String key = contentItem.optString("item", "").trim();
//	                String value = contentItem.optString("value", "").trim();
//
//	                // Strip HTML if needed (optional depending on your use case)
//	                value = value.replaceAll("<[^>]*>", ""); // Removes any HTML tags
//
//	                fieldList.add(key);
//	                valueList.add(value);
//	            }
//
//	            sectionMap.put("Field", fieldList);
//	            sectionMap.put("Value", valueList);
//
//	            // The title field can be used as the main key for the outer map
//	            String title = obj.optString("title", "VR Summary");
//	            headerMap.put(title, sectionMap);
//	        } else {
//	            TLM.accessTLM().addReport("[vrapi] Error in response: " + resp.getStatusCode(), 0);
//	        }
//	    } catch (Exception e) {
//	        e.printStackTrace();
//	        TLM.accessTLM().addReport("[vrapi] Exception occurred while parsing summary: " + e.getMessage(), 0);
//	    }
//
//	    return headerMap;
//	}
	
	
	 
	
	

	 
	 public TreeMap<String, String> getVRSummaryData(String fileName) {
		    TreeMap<String, String> summaryMap = new TreeMap<>();
		    TLM.accessTLM().addReport("[vrapi] Calling API to get summary of VR for file: " + fileName, 1);

		    try {
		        //  Ensure taskID is available
		      //  String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(fileName, null);  
		        String url = this.objBrowser.getBrowserURL() + "/api/v1/reports/" + TLM.taskID_REST + "/summary";

		        Response resp = RestCall.accessRestCall().doGet(url, null);

		        if (resp.getStatusCode() == 200) {
		            String jsonResponse = resp.getBody().asString();
		            JSONObject obj = new JSONObject(jsonResponse);
		            JSONArray contentArray = obj.getJSONArray("content");

		            for (int i = 0; i < contentArray.length(); i++) {
		                JSONObject itemObj = contentArray.getJSONObject(i);
		                String key = itemObj.optString("item", "").trim();
		                String value = itemObj.optString("value", "").trim();

		              
		                value = value.replaceAll("<[^>]*>", "").trim();

		                summaryMap.put(key, value);
		            }

		            TLM.accessTLM().addReport("[vrapi] Summary data fetched successfully for file: " + fileName, 1);
		        } else {
		            TLM.accessTLM().addReport("[vrapi] Error in REST response: " + resp.getStatusCode(), 0);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		        TLM.accessTLM().addReport("[vrapi] Exception while fetching summary: " + e.getMessage(), 0);
		    }

		    return summaryMap;
		}


	 
	 public JSONObject getVRSumarryData(String fileName) {
		    JSONObject obj = null;
		    TLM.accessTLM().addReport("[vrapi] Calling API to get summary of VR for file: " + fileName, 1);
		    String taskID = RestApiCaller.accessRestApiCaller().getIdOftask(fileName, null);
		    if(taskID == null) {
		    	taskID =  RestApiCaller.accessRestApiCaller().getIDOfProfile(fileName, null);
		    }
		    try {
		        String url = this.objBrowser.getBrowserURL() + "/api/v1/reports/" + taskID + "/summary";

		        Response resp = RestCall.accessRestCall().doGet(url, null);

		        if (resp.getStatusCode() == 200) {
		            String jsonResponse = resp.getBody().asString();
		            obj = new JSONObject(jsonResponse);
		            TLM.accessTLM().addReport("[vrapi] Summary Data fetched successfully for file: " + fileName, 1);
		        } else {
		            TLM.accessTLM().addReport("[vrapi] Error in REST response: " + resp.getStatusCode(), 0);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		        TLM.accessTLM().addReport("[vrapi] Exception while fetching summary: " + e.getMessage(), 0);
		    }

		    return obj;
		}
		public void configureReportDisplay(String NewReportTemplate) {
			TLM.accessTLM().addReport("[vrapi] Calling  api..", 1);
			String returnMsg = null;
			Response resp = null;
			JSONObject VR_ReportTemplateActualSchema = VR_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().configureReportDisplay();
			String ActualReportTemplateId = RestApiCaller.accessRestApiCaller().getGivenReportTemplateId(NewReportTemplate,null);
			
			
			 JSONObject preferences = VR_ReportTemplateActualSchema.getJSONObject("preferences");
			 preferences.put("reportTemplate", ActualReportTemplateId);	 
			
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users/preferences/actions";
			resp = RestCall.accessRestCall().doPost(this.urlToRead, VR_ReportTemplateActualSchema, null);
			if (resp.getStatusCode() == 200) {
				returnMsg = NewReportTemplate+ " Report Tempalate addedin VR, Status code == " + resp.getStatusCode();
			}
			
		}
		

		public JSONArray getVRInfoData() {
		    JSONArray arr = null;
		    TLM.accessTLM().addReport("[vrapi] Calling API to get INFO of VR for task id : " + TLM.taskID_REST, 1);

		    try {
		        String url = this.objBrowser.getBrowserURL() + "/api/v1/reports/" + TLM.taskID_REST + "/info";
		        Response resp = RestCall.accessRestCall().doGet(url, null);
		        String jsonResponse = resp.getBody().asString();

		        System.out.println("[DEBUG] VR Info API Response: " + jsonResponse);

		        if (resp.getStatusCode() == 200) {
		            if (jsonResponse.trim().startsWith("[")) {
		                arr = new JSONArray(jsonResponse);
		                TLM.accessTLM().addReport("[vrapi] Info Data fetched successfully for file: " + TLM.taskID_REST, 1);
		            } else {
		                TLM.accessTLM().addReport("[vrapi] Unexpected JSON format in response: " + jsonResponse, 0);
		            }
		        } else {
		            TLM.accessTLM().addReport("[vrapi] Error in REST response: " + resp.getStatusCode(), 0);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		        TLM.accessTLM().addReport("[vrapi] Exception while fetching VR INFO Data: " + e.getMessage(), 0);
		    }

		    return arr;
		}
		
		
		
		public JSONObject getInfoSchema() {
		    JSONObject obj = null;
		    TLM.accessTLM().addReport("[vrapi] Related to VR Info data api- sycn with UI and Rest Calling API to get INFOSchema of VR for task id : " +  TLM.taskID_REST, 1);

		    try {
		        String url = this.objBrowser.getBrowserURL() + "/api/v1/reports/info_schema";

		        Response resp = RestCall.accessRestCall().doGet(url, null);

		        if (resp.getStatusCode() == 200) {
		            String jsonResponse = resp.getBody().asString();
		            obj = new JSONObject(jsonResponse);
		            TLM.accessTLM().addReport("[vrapi] Info schema fetched successfully: " + TLM.taskID_REST, 1);
		        } else {
		            TLM.accessTLM().addReport("[vrapi] Error in REST response: " + resp.getStatusCode(), 0);
		        }

		    } catch (Exception e) {
		        e.printStackTrace();
		        TLM.accessTLM().addReport("[vrapi] Exception while fetching INFO Schema " + e.getMessage(), 0);
		    }

		    return obj;
		}
		
		public JSONObject getVR_content_hierarchy(String taskID) {
		    JSONObject obj = null;
		    TLM.accessTLM().addReport("[vrapi] Related to getVR_content_hierarchy for task id : " +  TLM.taskID_REST, 1);
		    try {
		        String url = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/content_hierarchy";
		        Response resp = RestCall.accessRestCall().doGet(url, TRM.BatonToken);
		        if (resp.getStatusCode() == 200) {
		            String jsonResponse = resp.getBody().asString();
		            obj = new JSONObject(jsonResponse);
		            TLM.accessTLM().addReport("[vrapi] content hierarchy fetched successfully: " + TLM.taskID_REST, 1);
		        } else {
		            TLM.accessTLM().addReport("[vrapi] content_hierarchy in REST response: " + resp.getStatusCode(), 0);
		        }
		    } catch (Exception e) {
		        e.printStackTrace();
		        TLM.accessTLM().addReport("[vrapi] Exception while fetching content hierarchy Schema " + e.getMessage(), 0);
		    }
		    return obj;
		}
}
