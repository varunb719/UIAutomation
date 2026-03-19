package com.interra.baton.library.apiSchemaLib;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

import org.json.JSONArray;
import org.json.JSONObject;

public class VR_RestAPI_Schema {


	private static volatile VR_RestAPI_Schema objVR_RestAPI_Schemas = null;

	public static VR_RestAPI_Schema accessTestPlan_RestAPI_Schemas() {
		if (null == objVR_RestAPI_Schemas) {
			synchronized (VR_RestAPI_Schema.class) {
				if (null == objVR_RestAPI_Schemas) {
					objVR_RestAPI_Schemas = new VR_RestAPI_Schema();
				}
			}
		}
		return objVR_RestAPI_Schemas;
	}

	public JSONObject addReportCommentSchema() {
		JSONObject actionSchema = new JSONObject();
	    actionSchema.put("comment", "Report Comment "); // Replace with dynamic data as needed
	    actionSchema.put("action", "add");
	    actionSchema.put("rating", "1");
	    actionSchema.put("fromJSON", "true");
	    LocalDateTime now = LocalDateTime.now();
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy, hh:mm:ss a");
	    String formattedTime = now.format(formatter);
	    actionSchema.put("time", formattedTime);
	    
	    return actionSchema;
		
	}
	
	public JSONObject editReportCommentSchema() {
		JSONObject actionSchema = new JSONObject();
	    actionSchema.put("comment", "Edit Report Comment "); // Replace with dynamic data as needed
	    actionSchema.put("action", "editRating");
	    actionSchema.put("rating", "1");
	    actionSchema.put("fromJSON", "true");
	    actionSchema.put("rateId", "rate_admin");
	    LocalDateTime now = LocalDateTime.now();
	    DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yy, hh:mm:ss a");
	    String formattedTime = now.format(formatter);
	    actionSchema.put("time", formattedTime);
	    
	    return actionSchema;
		
	}
	
	public JSONObject configureReportDisplay() {
	    JSONObject actionSchema = new JSONObject();
	    actionSchema.put("action", "edit");
	    JSONObject preferences = new JSONObject();
	    preferences.put("reportTemplate", "00000198c7671fa4a561483300c000a80004000e");

	    actionSchema.put("preferences", preferences);

	    return actionSchema;
	}
	
	
}
