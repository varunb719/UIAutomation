package com.interra.baton.library.apiSchemaLib;

import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONObject;
import org.json.JSONArray;

public class TestPlan_RestAPI_Schema {
	private static volatile TestPlan_RestAPI_Schema objTestplan_RestAPI_Schemas = null;

	public static TestPlan_RestAPI_Schema accessTestPlan_RestAPI_Schemas() {
		if (null == objTestplan_RestAPI_Schemas) {
			synchronized (TestPlan_RestAPI_Schema.class) {
				if (null == objTestplan_RestAPI_Schemas) {
					objTestplan_RestAPI_Schemas = new TestPlan_RestAPI_Schema();
				}
			}
		}
		return objTestplan_RestAPI_Schemas;
	}


	public JSONObject CreateTPScratch() {
		JSONObject schema = new JSONObject();

	    schema.put("source", "scratch");
	   //  As checked with network tab - so view is not required in rest 
	    //schema.put("view", "ui");
	    schema.put("name", "TPCreate");
	    schema.put("summary", "TPCreate");
	    schema.put("level", "3 (Full Decoding)");
	    schema.put("audioLevel", "3 (Full Decoding)");
	    schema.put("overrideAudio", false);
	    schema.put("description", "Test Plan Creation");
	    schema.put("workflowStage", "");
	    schema.put("vqLevel", "");
	    schema.put("aqLevel", "");

	    // Empty formats array
	    schema.put("formats", new JSONArray());

	    // Empty essence_map object - 
	    schema.put("essence_map", new JSONObject());

	    return schema;
		
	}
	
	public JSONObject CreateTPUsingProfile() {
		JSONObject plan = new JSONObject();

        plan.put("source", "profile");

        JSONArray profileIds = new JSONArray();
        
        plan.put("profile_ids", profileIds);

        plan.put("name", "profile test plan");

        return plan;
		
	}
	
	

}
