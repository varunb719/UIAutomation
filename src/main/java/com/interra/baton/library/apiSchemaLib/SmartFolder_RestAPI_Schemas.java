package com.interra.baton.library.apiSchemaLib;

import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONObject;


public class SmartFolder_RestAPI_Schemas {

	public static String baseURL = com.interra.baton.DBManager_AutomationSuite.configuration.Configuration
			.accessConfiguration().getBaseURL();
	public static HashMap<String, String> dyn_values = new HashMap<>();
	private static volatile SmartFolder_RestAPI_Schemas objSmartFolder_RestAPI_Schemas = null;

	private SmartFolder_RestAPI_Schemas() {
	}

	public static SmartFolder_RestAPI_Schemas accessSmartFolder_RestAPI_Schemas() {
		if (null == objSmartFolder_RestAPI_Schemas) {
			synchronized (SmartFolder_RestAPI_Schemas.class) {
				if (null == objSmartFolder_RestAPI_Schemas) {
					objSmartFolder_RestAPI_Schemas = new SmartFolder_RestAPI_Schemas();
				}
			}
		}
		return objSmartFolder_RestAPI_Schemas;
	}

	public JSONObject preQCFilterSchema() {
		// Create the outermost JSON object
		JSONObject jsonObject = new JSONObject();

		// Add "action" key-value pair
		jsonObject.put("action", "add_filter");

		// Create the "filter" object
		JSONObject filterObject = new JSONObject();
		filterObject.put("name", "pre1");
		filterObject.put("match", "all");
		filterObject.put("event", "FileReady");

		// Create the "actions" array and add the action object
		JSONArray actionsArray = new JSONArray();
//		JSONObject actionObject = new JSONObject();
//		JSONObject paramsObject = new JSONObject();
//		actionObject.put("params", paramsObject);
//		actionObject.put("type", "");
//		actionsArray.put(actionObject);

		// Add the "actions" array to the filter object
		filterObject.put("actions", actionsArray);

		// Create the "criteria" array and add the criteria object
		JSONArray criteriaArray = new JSONArray();
		JSONObject criteriaObject = new JSONObject();
		criteriaObject.put("operator", "");
		criteriaObject.put("left", "");
		criteriaArray.put(criteriaObject);

		// Add the "criteria" array to the filter object
		filterObject.put("criteria", criteriaArray);

		// Add the empty "notifications" array
		filterObject.put("notifications", new JSONArray());

		// Add the "filter" object to the main JSON object
		jsonObject.put("filter", filterObject);

		// Return the JSON object
		return jsonObject;
	}
	
	
	
	
	public JSONObject postQCFilterSchema() {
		// Create the outermost JSON object
		JSONObject jsonObject = new JSONObject();

		// Add "action" key-value pair
		jsonObject.put("action", "add_filter");

		// Create the "filter" object
		JSONObject filterObject = new JSONObject();
		filterObject.put("name", "post");
		filterObject.put("match", "all");
		filterObject.put("event", "FileVerified");

		// Create the "actions" array and add the action object
		JSONArray actionsArray = new JSONArray();
//		JSONObject actionObject = new JSONObject();
//		JSONObject paramsObject = new JSONObject();
//		actionObject.put("params", paramsObject);
//		actionObject.put("type", "");
//		actionsArray.put(actionObject);

		// Add the "actions" array to the filter object
		filterObject.put("actions", actionsArray);

		// Create the "criteria" array and add the criteria object
		JSONArray criteriaArray = new JSONArray();
		JSONObject criteriaObject = new JSONObject();
		criteriaObject.put("operator", "");
		criteriaObject.put("left", "");
		criteriaArray.put(criteriaObject);

		// Add the "criteria" array to the filter object
		filterObject.put("criteria", criteriaArray);

		// Add the empty "notifications" array
		filterObject.put("notifications", new JSONArray());

		// Add the "filter" object to the main JSON object
		jsonObject.put("filter", filterObject);

		// Return the JSON object
		return jsonObject;
	}
	public JSONObject preQC_default_FilterSchema() {
	    // Create the outermost JSON object
	    JSONObject jsonObject = new JSONObject();

	    // Add empty "action"
	    jsonObject.put("action", "add_default_action");

	    // Add empty "filterType"
	    jsonObject.put("filterType", "pre");


	    // Create the action object with empty type

	    jsonObject.put("actions", new JSONArray());

	    // Add empty "notifications" array
	    jsonObject.put("notifications", new JSONArray());

	    return jsonObject;
}
	public JSONObject postQC_default_FilterSchema() {
		// Create the outermost JSON object
	    JSONObject jsonObject = new JSONObject();

	    // Add empty "action"
	    jsonObject.put("action", "add_default_action");

	    // Add empty "filterType"
	    jsonObject.put("filterType", "post");

	    jsonObject.put("actions", new JSONArray());

	    // Add empty "notifications" array
	    jsonObject.put("notifications", new JSONArray());

	    return jsonObject;
	}
	
	
	
	public JSONObject addDefaultActionSchema() {
		{	
			JSONObject jsonObject = new JSONObject();

			// Add "action" and "filterType" key-value pairs
			jsonObject.put("action", "add_default_action");
			jsonObject.put("filterType", "");

			// Create the "actions" array
			JSONArray actionsArray = new JSONArray();

			// Create the action object with "params" and "type"
			JSONObject actionObject = new JSONObject();
			JSONObject paramsObject = new JSONObject();
			paramsObject.put("priority", "");
			actionObject.put("params", paramsObject);
			actionObject.put("type", "");

			// Add the action object to the actions array
			actionsArray.put(actionObject);

			// Add the "actions" array to the main JSON object
			jsonObject.put("actions", actionsArray);

			// Add an empty "notifications" array
			jsonObject.put("notifications", new JSONArray());
			return jsonObject;
		}

	}
	public JSONObject resumeWatchingSchema() {
		{	
			JSONObject jsonObject_resumeWatching = new JSONObject();
			jsonObject_resumeWatching.put("action", "enable_watching");
			jsonObject_resumeWatching.put("verify_existing_files", true);
//			jsonObject_resumeWatching.put("verify_existing_date", 23456787);
	        // Add an empty "sfids" array
			jsonObject_resumeWatching.put("sfids", new JSONArray());
			return jsonObject_resumeWatching;
		}

	}
	public JSONObject suspendWatchingSchema() {
		{	
			JSONObject jsonObject_resumeWatching = new JSONObject();
			jsonObject_resumeWatching.put("action", "suspend_watching");
			jsonObject_resumeWatching.put("sfids", new JSONArray());
			return jsonObject_resumeWatching;
		}

	}
}