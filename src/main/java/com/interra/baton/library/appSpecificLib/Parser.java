package com.interra.baton.library.appSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;

import org.codehaus.jackson.JsonNode;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;

public class Parser {

	public static String getKeyValueFromJson(String jsonstring, String key)

	{
		String value = null;
		try {
			JSONObject jo = new JSONObject(jsonstring);
			value = (String) jo.get(key).toString();
		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static JSONArray getTASKidsArrayFromJson(String jsonstring, String key)

	{
		JSONArray value = null;
		try {
			JSONObject jo = new JSONObject(jsonstring);
			value = (JSONArray) jo.get(key);
			return value;

		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static String getKeyValueFromRESPONSE(String jsonstring, String key) {
		String value = null;
		try {

			JSONObject jo = new JSONObject(jsonstring);
			value = (String) jo.get("RESPONSE").toString();

			JSONObject inner = new JSONObject(value);
			value = (String) inner.get(key).toString();

			// JSONObject jsonObject = new JSONObject(jsonstring);
			// JSONObject getSth = jsonObject.getJSONObject("RESPONSE");
			// Object level = getSth.get(key);

		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	public static String getTaskInfo(String jsonstring, String key) {
		String value = null;
		try {
			if (key.equals("taskID")) {
				JSONObject jo = new JSONObject(jsonstring);
				value = (String) jo.get(key).toString();
				return value;
			} else {
				JSONObject jo = new JSONObject(jsonstring);
				value = (String) jo.get("taskInfo").toString();
				JSONObject inner = new JSONObject(value);
				value = (String) inner.get(key).toString();
				return value;
			}

		} catch (Exception e) {
			System.out.println("Exception occured in fetching value from json object" + e.getMessage());
		}

		return value;
	}

	
	/***
	 * Method to get value of particular key  using Rest assured
	 * @param args :  API  Response, Key name
	 * @param type : Response and String
	 * @return ArrayList 
	 * Author : Garima
	 */
//	public static ArrayList<String> getValueFromJSON(Response jsonstring, String key)
//	{	
//		JSONArray j = new JSONArray(jsonstring.asString());	
//		System.out.println("TP === "  + jsonstring.asString());
//		ArrayList keyValue = new ArrayList();
//		
//		for(Object i : j) {
//			JSONObject js = (JSONObject) i;			
//			keyValue.add(js.get(key));			
//					
//		}
//		return keyValue;
//	}
	public static String getResponseCode(String jsonstring)
	{
		String value = null;
		JSONObject jo = new JSONObject(jsonstring);
		try{
		value = (String) jo.get("RETURN CODE").toString();
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in fetching response code!" + e.getMessage(),1 );
		}
		return value;
	}
	
	
	public static String getResponseBody(String jsonstring)
	{	String value = null;
		JSONObject jo = new JSONObject(jsonstring);
		try{
		value = (String) jo.get("RESPONSE").toString();
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception in fetching response body!" + e.getMessage(),1 );
		}
		return value;
	}
	
	public static JSONObject buildJsonFromTreeMap(TreeMap<String, Object> parameters) {
        JSONObject json = new JSONObject();

        // Access action
        if (parameters.get("action") != null) {
            json.put("action", parameters.get("action"));
        }

        // Access filter details
        if (parameters.get("filter") != null) {
            TreeMap<String, Object> filterDetails = (TreeMap<String, Object>) parameters.get("filter");
            JSONObject filter = new JSONObject();
            filter.put("name", filterDetails.get("name"));
            filter.put("match", filterDetails.get("match"));
            filter.put("event", filterDetails.get("event"));

            // Get actions array
            JSONArray actions = (JSONArray) filterDetails.get("actions");
            filter.put("actions", actions);

            // Get criteria array
            JSONArray criteria = (JSONArray) filterDetails.get("criteria");
            filter.put("criteria", criteria);

            // Notifications array
            filter.put("notifications", (JSONArray) filterDetails.get("notifications"));

            json.put("filter", filter);
        }

        return json;
    }
	
	
	


	 
	

}
