package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;

import io.restassured.response.Response;

class SettingsREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public SettingsREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	public Object getSMTPSettings(String token) {
		TLM.accessTLM().addReport("[SettingsREST] Calling getSMTPSettings api...", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/smtp";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		return responseBody;
	}

	public String updateSMTPSettings(HashMap<String, Object> SMTPSettings, String token) {
		TLM.accessTLM().addReport("[SettingsREST] Calling updateSMTPSettings api...", 1);
		this.getSMTPSettings(token);
		String url = this.objBrowser.getBrowserURL() + "/api/v1/settings/smtp";
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("email_id", SMTPSettings.get("Baton Email Id *"));
		mediaMap.put("port", SMTPSettings.get("Port *"));
		mediaMap.put("security", SMTPSettings.get("Security *"));
		mediaMap.put("host", SMTPSettings.get("SMTP Server *"));
		mediaMap.put("setting_enabled", true);
		if(SMTPSettings.containsKey("SMTP Account"))
			mediaMap.put("username", SMTPSettings.get("SMTP Account"));
		if(SMTPSettings.containsKey("Password"))
			mediaMap.put("password", SMTPSettings.get("Password"));
		
		Response response = RestCall.accessRestCall().doPatch(url, mediaMap, token);
		System.out.println(response.getBody().asString());
		if(response.getStatusCode() == 200)
			return "SMTP setting updated successfully.";
		else
			return "settings with this name already exists.";
	}

	public String EnableOrDisableSMTPServer(String action, String token) {
		TLM.accessTLM().addReport("[SettingsREST] Calling EnableOrDisableSMTPServer api...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("action", action);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/smtp/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = action + " SMTP server.";
		}
		return returnMsg;
	}
	
	
	
	public String clear_queueOfSMTPServer(String token) {
		TLM.accessTLM().addReport("[SettingsREST] Calling clear_queue Of SMTPServer api...", 1);
//		return EnableOrDisableSMTPServer("clear_queue", token);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("action", "clear_queue");
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/smtp/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, token);
		if (resp.getStatusCode() == 200){
			returnMsg = "Email Queue is cleared";
		}
			
		if (resp.getStatusCode() == 400) {
			returnMsg = resp.getBody().asString();
		}
			
		
		return resp.getBody().asString();
	}
	
	public String CheckSMTPTestServer(HashMap<String, Object> actionMap, String token) {
		TLM.accessTLM().addReport("[SettingsREST] Calling CheckSMTPTestServer api...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject(actionMap);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/smtp/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = "SMTP server test.";
		}
		return returnMsg;
	}
	
	public String SendTestMailOnSMTPServer(HashMap<String, Object> actionMap, String token) {
		TLM.accessTLM().addReport("[SettingsREST] Calling SendTestMailOnSMTPServer api...", 1);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject(actionMap);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/smtp/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = "Send mail on SMTP server.";
		}
		return returnMsg;
	}
	

	
	public String updateBatonSystemSetting(List<HashMap<String, Object>> settingsList, String token) {
	    TLM.accessTLM().addReport("[SettingsREST] Calling update system settings API...", 1);

	    // Define the URL for the API request
	    String url = this.objBrowser.getBrowserURL() + "/api/v1/settings/system_setting";
	    JSONArray settingsArray = new JSONArray();
	    for (HashMap<String, Object> settings : settingsList) {
	        // Create the settingsMap as a JSONObject to send to the API
	        JSONObject settingsMap = new JSONObject();
	        
	        // Get the "name" and "value" from the settings HashMap
	        String settingName = (String) settings.get("name");
	        Object settingValue = settings.get("value");

	       
	        // Put "name" and "value" into settingsMap
	        settingsMap.put("name", settingName);
	        
	        // Handle if the value is a nested object (i.e., a HashMap)
	        if (settingValue instanceof HashMap) {
	            settingsMap.put("value", new JSONObject((Map) settingValue));
	        } else {
	            settingsMap.put("value", settingValue);
	        }

	        settingsArray.put(settingsMap); 
	        
	        Response response = RestCall.accessRestCall().doPatch(url, settingsArray, token);
	        
	        
	        System.out.println(response.getBody().asString());
	        
	        
	        if (response.getStatusCode() != 200) {
	            return "Error updating setting: " + settingName;
	        }
	    }

	    return "Settings updated successfully.";
	}
	
	public Object getHiddenSettings(String ParamExtractor, String token) {
	    String url = this.objBrowser.getBrowserURL() + "/Baton/hidden_settings";
	    Response resp = RestCall.accessRestCall().doGet(url, token);
	    String html = resp.getBody().asString();

	    if (ParamExtractor == null || ParamExtractor.trim().isEmpty()) {
	        return html;
	    }
	    org.jsoup.nodes.Document doc = org.jsoup.Jsoup.parse(html);
	    org.jsoup.select.Elements labels =
	            doc.select("label:containsOwn(" + ParamExtractor + ")");
	    return !labels.isEmpty();
	}
	
	
	// Can merge this method later with hidden setting with all option check like text box and other as well.
	public Object getCheckboxValueFromHtml(String html, String settingText) {
	    org.jsoup.nodes.Document doc = org.jsoup.Jsoup.parse(html);
	    org.jsoup.select.Elements labels = doc.select("label:containsOwn(" + settingText + ")");
	    if (labels.isEmpty()) {
	        return "NOT_FOUND";
	    }
	    org.jsoup.nodes.Element label = labels.first();
	    String forId = label.attr("for");

	    if (forId == null || forId.isEmpty()) {
	        return "NOT_CHECKBOX";
	    }
	    org.jsoup.nodes.Element input = doc.getElementById(forId);
	    if (input == null) {
	        return "NOT_CHECKBOX";
	    }

	    if (!"checkbox".equalsIgnoreCase(input.attr("type"))) {
	        return "NOT_CHECKBOX";
	    }
	    return input.hasAttr("checked");
	}



}