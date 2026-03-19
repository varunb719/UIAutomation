package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class SearchTaskREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public SearchTaskREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	/**
	 * @return Save search task 
	 */
	public String saveSearchTasks(String text, JSONObject searchCrietarea, String token) {
		TLM.accessTLM().addReport("[SearchTaskREST] Calling saveSearchTasks api....", 1);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/saved_search";
		JSONObject checkerJson = new org.json.JSONObject();
		checkerJson.put("name", text);
		checkerJson.put("query", searchCrietarea);
		resp = RestCall.accessRestCall().doPost(this.urlToRead, checkerJson, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = "Search saved successfully";
		}
		return returnMsg;
	}

	
	/**
	 * @return delete given saved search using name
	 */
	public String deleteSavedSearch(String searchName, String token) {
		TLM.accessTLM().addReport("[SearchTaskREST] Calling deleteSavedSearch api....", 1);
		Response resp = null;
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/saved_search/"+searchName;
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Saved search deleted successfully.";
		}
		return returnMsg;
	}

	
	/**
	 * @return get saved search list
	 */
	public Object getSavedSearchList(String token) {
		TLM.accessTLM().addReport("[SearchTaskREST] Calling getSavedSearchList API...", 1);
	    // Prepare request body
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/saved_search";
	    Response resp = RestCall.accessRestCall().doGet(this.urlToRead, TRM.BatonToken);
	    int responseCode = resp.getStatusCode();
	    if (responseCode == 200) {
	    	Object responseBody = resp.getBody().as(Object.class);
	        return responseBody;
	    }
	    return "Failed to get Data : " + responseCode;
	}
	
	
	public String configureCurrentCloumn(JSONArray list1, String token) {
		TLM.accessTLM().addReport("[SearchTaskREST] Calling configureCurrentCloumn api....", 1);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/ui/tasks/config_cols?pagename=Search";
		JSONObject checkerJson = new org.json.JSONObject();
		checkerJson.put("currentColumns", list1);
		checkerJson.put("freezeFirstColumns", 0);
		resp = RestCall.accessRestCall().doPatch(this.urlToRead, checkerJson, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = "current Columns configured successfully";
		}
		return returnMsg;
	}
	
	
}