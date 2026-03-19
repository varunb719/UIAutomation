package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSchemaLib.Alerts_RestAPI_Schemas;
import com.interra.baton.library.apiSchemaLib.TestPlan_RestAPI_Schema;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class AlertsREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public AlertsREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}
		
	public String getIdOfGivenAlert(String AlertName){
		TLM.accessTLM().addReport("[ TestplanREST ] calling getIdOfGivenAlert api....", 1);
		HashMap<Object, Object> dataMap = new HashMap<>();
		Object responseBody = this.getListofAllAlerts("");
		ParseObject.getJSONMap(responseBody, "name", "id", dataMap);
		System.out.println("Aletrt id -  " + (String)dataMap.get(AlertName));
		return (String)dataMap.get(AlertName);
		
	
	}
	
	public Object getListofAllAlerts (String ParamExtractor) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling getListOfAllAlert api....", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, null);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, ParamExtractor, idList);
		return idList;
	
	}
	
	public JSONArray getAllAlertEventsCombined() {
	    TLM.accessTLM().addReport("[ TestplanREST ] Calling getAllAlertEventsCombined API...", 1);

	    // List of event_type query values
	    String[] eventTypes = { "profile_events", "general_events", "system_events", "license_expired_events" , "expansion_events" };
	    JSONArray combinedEvents = new JSONArray();

	    for (String eventType : eventTypes) {
	        try {
	            String fullURL = this.objBrowser.getBrowserURL() + "/api/v1/alerts?event_type=" + eventType;
	            Response resp = RestCall.accessRestCall().doGet(fullURL, null);

	            if (resp.getStatusCode() == 200) {
	                JSONArray eventArray = new JSONArray(resp.getBody().asString());

	                for (int i = 0; i < eventArray.length(); i++) {
	                    combinedEvents.put(eventArray.getJSONObject(i));
	                }

	                TLM.accessTLM().addReport("Fetched " + eventArray.length() + " events from: " + eventType, 1);
	            } else {
	                TLM.accessTLM().addReport("Failed to fetch events for type: " + eventType + 
	                    " | Status Code: " + resp.getStatusCode(), 2);
	            }

	        } catch (Exception e) {
	            TLM.accessTLM().addReport("Exception while processing event type: " + eventType + 
	                " | " + e.getMessage(), 3);
	            e.printStackTrace();
	        }
	    }

	    return combinedEvents;
	}
	
	
	public List<String> getAlertEventNamesByLabels(List<String> labelList) {
	    JSONArray allEvents = getAllAlertEventsCombined(); // From earlier method
	    List<String> matchingNames = new ArrayList<>();

	    for (int i = 0; i < allEvents.length(); i++) {
	        JSONObject event = allEvents.getJSONObject(i);
	        String label = event.optString("label");
	        String name = event.optString("name");

	        if (labelList.contains(label)) {
	            matchingNames.add(name);
	        }
	    }

	    return matchingNames;
	}

	public Object getDetailofAlert (String alertName) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling getDetailofAlert api....", 1);
		Response resp = null;
		String id  = null;
		id = this.getIdOfGivenAlert(alertName);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts"+id;
		resp = RestCall.accessRestCall().doGet(this.urlToRead, null);
		Object responseBody = resp.getBody().as(Object.class);
		return responseBody;
	
	}
	
	
	public String createAlert(String Page , HashMap<String,String> alertInfo){
		 

		    // Type is derived from the page string, e.g., "Test Plan Alerts" -> "testplan"
			String type = Page.toLowerCase().contains("test plan alerts") ? "testplan"
	             : Page.toLowerCase().contains("task alerts") ? "task"
	             : Page.toLowerCase().contains("system alerts") ? "system"
	             : Page.toLowerCase().contains("profile alerts") ? "profile"
	             : Page.toLowerCase().contains("expansion alerts") ? "expansion"
	             : "";
		  

		    JSONObject CreateAlertActualSchema = null;
		    CreateAlertActualSchema = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().createAlertSchema();
		    CreateAlertActualSchema.put("name", alertInfo.get("Name"));
		    CreateAlertActualSchema.put("type", type);
		    CreateAlertActualSchema.put("testplan_name", alertInfo.get("Test Plan"));
		    String current_users = "";

		    String scheduledBy = alertInfo.get("Send this alert for tasks scheduled by");

		    if (type.equals("system")) {
		        CreateAlertActualSchema.remove("current_user");
		    } else {
		        if (scheduledBy != null) {
		            scheduledBy = scheduledBy.toLowerCase();
		            if (scheduledBy.contains("all users")) {
		                current_users = "";
		            } else if (scheduledBy.contains("current users")) {
		                current_users = "admin";
		            }
		        } else {
		            current_users = "admin"; 
		        }
		        CreateAlertActualSchema.put("current_user", current_users);
		    }
		    // Need to check  - Garima -pending
		    CreateAlertActualSchema.put("isGlobal", false);
		    JSONArray eventsJsonArray = new JSONArray();
		    
		    if(alertInfo.get("When") != null)
		    {
		    	String[] eventItems = alertInfo.get("When").split(",");			    
			    List<String> labelList = new ArrayList<>();
			    for (String event : eventItems) {
			        if (!event.trim().isEmpty()) {
			            labelList.add(event.trim());
			        }
			    }
			    // Get matching event names by labels
			    List<String> eventNames = this.getAlertEventNamesByLabels(labelList);
	
			    for (String eventName : eventNames) {
			        eventsJsonArray.put(eventName);
			    }
		    }
		    
		    CreateAlertActualSchema.put("events", eventsJsonArray);
		    // Apply for users
		    JSONArray applyForUsers = new JSONArray();
		    String applyFor = alertInfo.get("Send this alert for tasks scheduled by");
//		    if (applyFor.equalsIgnoreCase("All Users")) {
//		        // Need to check - pending 
//		    }
		    CreateAlertActualSchema.put("apply_for_users", applyForUsers);
		    
		    JSONObject emailAction = new JSONObject();
		    JSONObject toList = new JSONObject();
		    JSONObject ccList = new JSONObject();
		 // Parse "Send an E-mail alert" field
		    String emailSettings = alertInfo.get("Send an E-mail alert");
		    JSONArray toEmails = new JSONArray();

		    
		      
		     // fallback: parse any email addresses present in the string (if any)
	        if (emailSettings != null) {	        	
	        	 if (!emailSettings.contains("@")) {
//	        	        // Entire string is UID
//	        		 	toEmails.put(emailSettings.trim());
	        		  	String[] uidParts = emailSettings.split(",");

	        	        for (String uid : uidParts) {
	        	            if (!uid.trim().isEmpty()) {
	        	            	toEmails.put(uid.trim());
	        	            }
	        	        }
	        	    } 
	        	    else {
	        	    	  String[] parts = emailSettings.split(",");
	      	            for (String part : parts) {
	      	                if (part.contains("@")) {
	      	                    toEmails.put(part.trim());
	      	                }
	      	            }
	        	    }
	          
	        }		    
   

		    toList.put("emails", toEmails);
		   // Pending
		    toList.put("groups", new JSONArray());
		    toList.put("ldapgroups", new JSONArray());

		    ccList.put("emails", new JSONArray());
		    ccList.put("groups", new JSONArray());
		    ccList.put("ldapgroups", new JSONArray());

		    emailAction.put("to_list", toList);
		    emailAction.put("cc_list", ccList);
		    
		    //**
		    
		 // Get template from alertInfo
		    Object usingTemplate = alertInfo.get("Using Template");

		    // Determine and assign default template if missing
		    if (usingTemplate == null || usingTemplate.toString().trim().isEmpty()) {
		        String defaultTemplate = "";
		        switch (type) {
		            case "system":
		                defaultTemplate = "System Alert E-mail";
		                break;
		            case "profile":
		                defaultTemplate = "Detailed Profile Alert E-mail";
		                break;
		            case "task":
		            case "testplan":
		                defaultTemplate = "Detailed Alert E-mail";
		                break;
		        }
		        if (!defaultTemplate.isEmpty()) {
		            emailAction.put("email_template", defaultTemplate);
		        }
		    } else {
		        emailAction.put("email_template", usingTemplate.toString());
		    }
		    CreateAlertActualSchema.put("email_action", emailAction);
		    
		    JSONObject tcpAction = new JSONObject();
		    String tcpValue = alertInfo.get("Send a TCP Message");
		    if(tcpValue != null) {
			    if (tcpValue.startsWith("ON,")) {
			        String[] tcpParts = tcpValue.split(",");
			        tcpAction.put("ip_address", tcpParts.length > 1 ? tcpParts[1] : "");
			        tcpAction.put("port", tcpParts.length > 2 ? Integer.parseInt(tcpParts[2]) : 0);
			        CreateAlertActualSchema.put("tcp_action", tcpAction);
	
			    }
		    }
		    else {
		    	 CreateAlertActualSchema.remove("tcp_action");

		    }
			
		   
		    // UDP Action
		    JSONObject udpAction = new JSONObject();
		    String udpValue = alertInfo.get("Send a UDP Message");
		    if(udpValue != null ) {
			    if (udpValue.startsWith("ON,")) {
			        String[] udpParts = udpValue.split(",");
			        udpAction.put("ip_address", udpParts.length > 1 ? udpParts[1] : "");
			        udpAction.put("port", udpParts.length > 2 ? Integer.parseInt(udpParts[2]) : 0);
	
				    CreateAlertActualSchema.put("udp_action", udpAction);
			    } 

		    }else {
		    	 CreateAlertActualSchema.remove("udp_action");

		    }

		    // HTTP Action
		    JSONObject httpAction = new JSONObject();
		    String httpValue = alertInfo.get("Send an HTTP Message");
		    if(httpValue != null) {
			    if (httpValue.startsWith("ON,")) {
			        String[] httpParts = httpValue.split(",", 2);
			        httpAction.put("url", httpParts.length > 1 ? httpParts[1] : "");
	
				    CreateAlertActualSchema.put("http_action", httpAction);
			    } 
		    }
		    else {
		    	 CreateAlertActualSchema.remove("http_action");

		    }
		    
		    if (emailSettings == null) {
		    	CreateAlertActualSchema.remove("email_action");
		    }
		    
		    
		    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts";
		    Response resp = RestCall.accessRestCall().doPost(this.urlToRead, CreateAlertActualSchema, null);
		    String returnMsg = "Alert creation " + (resp.getStatusCode() == 201 ? "successful" : "failed");
		    return returnMsg;
		
		
	}
	
	public String editAlert(String Alert , HashMap<String,String> alertInfo){
		
		TLM.accessTLM().addReport("[AlertREST] Calling EDitAlert api....", 1);
		String returnMsg = null;
		Response resp = null;
		String id = this.getIdOfGivenAlert(Alert);
		
		
		JSONObject EditAlertActualSchema = null;
		EditAlertActualSchema = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().editAlertSchema();
		
		System.out.println(alertInfo.get("Send an E-mail alert"));

		System.out.println("Contain == " + alertInfo.containsKey("Send an E-mail alert"));
		if(alertInfo.containsKey("Send an E-mail alertdd")){
			
		}
		else if (alertInfo.containsKey("Send an E-mail alert")) {
			
			 JSONObject emailAction = new JSONObject();
			    JSONObject toList = new JSONObject();
			    JSONObject ccList = new JSONObject();
			 // Parse "Send an E-mail alert" field
			    String emailSettings = alertInfo.get("Send an E-mail alert");
			    JSONArray toEmails = new JSONArray();

			
		        if (emailSettings != null) {
		            String[] parts = emailSettings.split(",");
		            for (String part : parts) {
		                if (part.contains("@")) {
		                    toEmails.put(part.trim());
		                }
		            }
		        }		    

			    toList.put("emails", toEmails);
			   // Pending
			    toList.put("groups", new JSONArray());
			    toList.put("ldapgroups", new JSONArray());

			    ccList.put("emails", new JSONArray());
			    ccList.put("groups", new JSONArray());
			    ccList.put("ldapgroups", new JSONArray());

			    emailAction.put("to_list", toList);
			    emailAction.put("cc_list", ccList);
			    EditAlertActualSchema.put("email_action", emailAction);

		}
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts/"+id;
		
		resp = RestCall.accessRestCall().doPatch(this.urlToRead, EditAlertActualSchema, null);
		System.out.println(resp.getStatusCode());
		if(resp.getStatusCode() == 200){
			returnMsg = "Alert updated.";
		}
		else {
			System.out.println(resp.getStatusCode());
		}
	    return returnMsg;
	}
	
	public void performActionOnMultipleAlert(List<String> alertList , String function) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling performActiononMultipleAlert api....", 1);
		
		JSONObject AlertActionActualSchema = null;
		AlertActionActualSchema = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().performActionOnMultipleAlert();
		AlertActionActualSchema.put("action", function.toLowerCase());
		ArrayList<String> AlertNames = new ArrayList();
		for (String alertName : alertList) {
			AlertNames.add(alertName);
		}
		AlertActionActualSchema.put("alerts", AlertNames);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, AlertActionActualSchema, null);

	    if(resp.getStatusCode() == 200) {
	    	TLM.accessTLM().addReport("Perform action  "+ function +  "Working fine " , 1);	    	
	    }
	    else {
	    	TLM.accessTLM().addReport("Perform action  "+ function +  "Working fine " , 0);
	    	
	    }
	}

		
	
	public void performActionOnSingleAlert(String AlertPage,String OldAlert ,String NewAlert ,String option) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling performActiononMultipleAlert api....", 1);
		
		JSONObject AlertActionActualSchema = null;
		AlertActionActualSchema = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().performActionOnSingleAlert();
		AlertActionActualSchema.put("action", "copy");
		AlertActionActualSchema.put("new_alert", NewAlert);		
		String id = this.getIdOfGivenAlert(OldAlert);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts/"+ id +"/actions";
		resp = RestCall.accessRestCall().doPost(this.urlToRead, AlertActionActualSchema, null);
		System.out.println(resp.getBody().asString());
	    if(resp.getStatusCode() == 201) {
	    	TLM.accessTLM().addReport("Perform action on Single Alert "+ option +  "Working fine " , 1);	    	
	    }
	    else {
	    	TLM.accessTLM().addReport("Perform action on single Alert   "+ option +  "Working fine " , 0);
	    	
	    }
	}

	
	public String deleteSingleAlert(String alertname , String option) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling deletePerticularAlert api....", 1);
		String returnMsg = null;		
		String alertName = alertname;
		if(option.toLowerCase().equals("ok")) {
			String id = this.getIdOfGivenAlert(alertName);
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts/" + id;
			Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, null);
			if (resp.getStatusCode() == 204) {
				returnMsg = "Alert deleted successfully.";
			}			
		}
		else if(option == "Cancel") {
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Cancel option.", 1, "EQ",1, 1);

		}else{
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ",0, 1);
		}
		return returnMsg;		
	}
	
	public String deleteMultipleAlerts(List<String> value , String option) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling deleteMultipleAlert api....", 1);
		JSONObject AlertDeleteActualSchema = null;
		AlertDeleteActualSchema = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().deleteOnMultipleAlert();
		
		String returnMsg = null;	
		ArrayList<String> ids = new ArrayList<>();
		if(option.toLowerCase().equals("ok")) {
			for (String name : value) {
				String id = this.getIdOfGivenAlert(name);
				System.out.println("AAAA"  + id);
				ids.add(id);
			}
			AlertDeleteActualSchema = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().deleteOnMultipleAlert();
			AlertDeleteActualSchema.put("alerts",ids);
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/alerts";
			Response resp = RestCall.accessRestCall().doDelete(this.urlToRead,AlertDeleteActualSchema, null);
			if (resp.getStatusCode() == 204) {
				returnMsg = "Alerts deleted successfully.";
			}			
		}
		else if(option == "Cancel") {
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Cancel option.", 1, "EQ",1, 1);

		}else{
			TLM.accessTLM().addReport(" [ REPORT | deleteAlert ] : Wrong Argument is passed.", 1, "EQ",0, 1);
		}
		return returnMsg;		
	}
	public JSONObject CreateMailingList(HashMap<String, String> mailingListInfo) {
	    TLM.accessTLM().addReport("[ Alert EMAIL ADDRESS Book REST | Mailing List ] Calling CreateMailingList API....", 1);

	    JSONObject responseJson = new JSONObject();

	    try {	        
	        // ✅ Step 1: Get default schema
	        JSONObject mailingList = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().createEmailAddressBookSchema();

	        // ✅ Step 2: Override name and description if provided
	        if (mailingListInfo.containsKey("name") && mailingListInfo.get("name") != null) {
	            mailingList.put("name", mailingListInfo.get("name"));
	        }
	        if (mailingListInfo.containsKey("desc") && mailingListInfo.get("desc") != null) {
	            mailingList.put("desc", mailingListInfo.get("desc"));
	        }

	        // ✅ Step 3: Handle contact list
	        JSONArray contactList = new JSONArray();
	        if (mailingListInfo.containsKey("contact_list")) {
	            String contactIds = mailingListInfo.get("contact_list");
	            if (contactIds != null && !contactIds.trim().isEmpty()) {
	                for (String id : contactIds.split(",")) {
	                    if (!id.trim().isEmpty()) {
	                        contactList.put(id.trim());
	                    }
	                }
	            }
	        }
	        mailingList.put("contact_list", contactList);

	        // ✅ Step 4: REST call
	        this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book";
	        Response resp = RestCall.accessRestCall().doPost(this.urlToRead, mailingList, null);

	        // ✅ Step 5: Parse and return response
	        int statusCode = resp.getStatusCode();
	        String body = resp.asString();

	        responseJson = new JSONObject(body); // Convert response to JSON
	        responseJson.put("status_code", statusCode);

	        // ✅ Step 6: Log result using one-liner ternary
	        TLM.accessTLM().addReport(
	            "[TEST] Mailing list creation " +
	            (statusCode == 200 ? "successful" : "failed") + ": " + mailingList.getString("name"),
	            statusCode == 200 ? 1 : 0
	        );

	        return responseJson;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception during mailing list creation: " + e.getMessage(), 3);
	        e.printStackTrace();

	        responseJson.put("message", "Exception during mailing list creation: " + e.getMessage());
	        responseJson.put("status_code", 500);
	        return responseJson;
	    }
	}

	
	public JSONObject CreateContactList(HashMap<String, String> contactListInfo) {
	    TLM.accessTLM().addReport("[ Alert EMAIL ADDRESS Book REST | Contact List ] Calling CreateContactList API....", 1);

	    JSONObject responseJson = new JSONObject();

	    try {
	        // ✅ Step 1: Get default contact schema
	        JSONObject contactList = Alerts_RestAPI_Schemas.accessAlert_RestAPI_Schemas().createContactListSchema();

	        // ✅ Step 2: Override fields if provided
	        if (contactListInfo.containsKey("name") && contactListInfo.get("name") != null) {
	            contactList.put("name", contactListInfo.get("name"));
	        }

	        if (contactListInfo.containsKey("email") && contactListInfo.get("email") != null) {
	            contactList.put("email", contactListInfo.get("email"));
	        }

	        // ✅ Step 3: Handle member list (list of mailing list UIDs or similar)
	        JSONArray memberList = new JSONArray();
	        if (contactListInfo.containsKey("member_list")) {
	            String members = contactListInfo.get("member_list");
	            if (members != null && !members.trim().isEmpty()) {
	                for (String id : members.split(",")) {
	                    if (!id.trim().isEmpty()) {
	                        memberList.put(id.trim());
	                    }
	                }
	            }
	        }
	        contactList.put("member_list", memberList);

	        // ✅ Step 4: Define URL
	        this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book";

	        // ✅ Step 5: Send POST request
	        Response resp = RestCall.accessRestCall().doPost(this.urlToRead, contactList, null);

	        // ✅ Step 6: Parse and return response
	        int statusCode = resp.getStatusCode();
	        String body = resp.asString();
	        responseJson = new JSONObject(body);
	        responseJson.put("status_code", statusCode);

	        // ✅ Step 7: Log result
	        TLM.accessTLM().addReport(
	            "[TEST] Contact list creation " + (statusCode == 200 ? "successful: " : "failed: ")
	            + contactList.getString("name") + " | Message: " + responseJson.optString("message", ""),
	            statusCode == 200 ? 1 : 0
	        );

	        return responseJson;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception during contact list creation: " + e.getMessage(), 3);
	        e.printStackTrace();
	        responseJson.put("message", "Exception during contact list creation: " + e.getMessage());
	        responseJson.put("status_code", 500);
	        return responseJson;
	    }
	}

	
	public JSONArray getEmailAddressBook() {
	    TLM.accessTLM().addReport("[ Alert EMAIL ADDRESS Book REST ] Calling getEmailAddressBook API....", 1);
	    JSONArray responseArray = new JSONArray();

	    try {
	        // ✅ Step 1: Define endpoint URL
	        this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book";

	        // ✅ Step 2: Perform GET request
	        Response resp = RestCall.accessRestCall().doGet(this.urlToRead, null);

	        int statusCode = resp.getStatusCode();
	        String body = resp.asString();

	        // ✅ Step 3: Parse JSON response
	        if (statusCode == 200) {
	            responseArray = new JSONArray(body);

	            TLM.accessTLM().addReport(
	                "[TEST] Successfully fetched email address book. Total entries: " + responseArray.length(),
	                1
	            );
	        } else {
	            TLM.accessTLM().addReport(
	                "[TEST] Failed to fetch email address book. HTTP " + statusCode + " | Response: " + body,
	                0
	            );
	        }

	        return responseArray;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception during fetching email address book: " + e.getMessage(), 3);
	        e.printStackTrace();
	        return responseArray;
	    }
	}

	
	public String deleteEmailAddressBook(List<String> idsList) {
	    TLM.accessTLM().addReport("[ EmailAddressBookREST ] Calling deleteEmailAddressBookEntries API....", 1);
	    String returnMsg = null;

	    try {
	        // Step 1️⃣: Validate input
	        if (idsList == null || idsList.isEmpty()) {
	            TLM.accessTLM().addReport("[ EmailAddressBookREST ] No IDs provided for deletion.", 0);
	            return "No IDs provided for deletion.";
	        }

	        // Step 2️⃣: Prepare request body
	        JSONObject deleteBody = new JSONObject();
	        JSONArray idsArray = new JSONArray();

	        for (String id : idsList) {
	            if (id != null && !id.trim().isEmpty()) {
	                idsArray.put(id.trim());
	            }
	        }

	        deleteBody.put("ids", idsArray);

	        // Step 3️⃣: Construct API URL
	        this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book";
	        TLM.accessTLM().addReport("[ EmailAddressBookREST ] DELETE URL: " + this.urlToRead, 1);
	        TLM.accessTLM().addReport("[ EmailAddressBookREST ] Request Body: " + deleteBody.toString(), 1);

	        // Step 4️⃣: Execute DELETE call
	        Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, deleteBody, null);
	        int statusCode = resp.getStatusCode();

	        // Step 5️⃣: Evaluate response
	        if (statusCode == 204 || statusCode == 200) {
	            returnMsg = "Entries deleted successfully. IDs: " + idsList;
	            TLM.accessTLM().addReport("[ EmailAddressBookREST ] " + returnMsg, 1);
	        } else {
	            returnMsg = "Failed to delete entries. HTTP Status: " + statusCode + " | Response: " + resp.asString();
	            TLM.accessTLM().addReport("[ EmailAddressBookREST ] " + returnMsg, 0);
	        }

	    } catch (Exception e) {
	        TLM.accessTLM().addReport(
	            "[ EmailAddressBookREST ] Exception occurred while deleting entries: " + e.getMessage(), 3
	        );
	        e.printStackTrace();
	        returnMsg = "Exception during deletion: " + e.getMessage();
	    }

	    return returnMsg;
	}
	

	public JSONObject updateMailingList_AddContact(String mailingListUid, String newContactUid) {

	    TLM.accessTLM().addReport("[ ALERT EMAIL ADDRESS BOOK | ADD CONTACT ] Starting update...", 1);

	    JSONObject responseJson = new JSONObject();

	    try {
	        // 1️⃣ GET the existing mailing list details
	        String getUrl = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book/" + mailingListUid;
	        Response getResp = RestCall.accessRestCall().doGet(getUrl, null);

	        if (getResp.getStatusCode() != 200) {
	            TLM.accessTLM().addReport("[ERROR] Unable to fetch mailing list before update!", 0);
	            responseJson.put("status_code", getResp.getStatusCode());
	            return responseJson;
	        }

	        JSONObject existingList = new JSONObject(getResp.asString());

	        // 2️⃣ Extract CURRENT contact_list
	        JSONArray contactArray = existingList.optJSONArray("contact_list");
	        if (contactArray == null) {
	            contactArray = new JSONArray();
	        }

	        // 3️⃣ Add new UID ONLY if not already present
	        boolean exists = false;

	        for (int i = 0; i < contactArray.length(); i++) {
	            if (contactArray.getString(i).equalsIgnoreCase(newContactUid)) {
	                exists = true;
	                break;
	            }
	        }

	        if (!exists) {
	            contactArray.put(newContactUid);
	        }

	        // 4️⃣ Build final update payload EXACTLY like UI PUT
	        JSONObject updatePayload = new JSONObject();
	        updatePayload.put("name", existingList.optString("name"));
	        updatePayload.put("e_type", "maillist");
	        updatePayload.put("desc", existingList.optString("desc", ""));
	        updatePayload.put("contact_list", contactArray);

	        // 5️⃣ PUT updated list
	        String putUrl = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book/" + mailingListUid;
	        Response putResp = RestCall.accessRestCall().doPut(putUrl, updatePayload, null);

	        int statusCode = putResp.getStatusCode();
	        responseJson = new JSONObject(putResp.asString());
	        responseJson.put("status_code", statusCode);

	        TLM.accessTLM().addReport(
	            "[INFO] Mailing list updated successfully. Added UID: " + newContactUid,
	            statusCode == 200 ? 1 : 0
	        );

	        return responseJson;

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception while updating mailing list: " + e.getMessage(), 3);
	        responseJson.put("status_code", 500);
	        responseJson.put("error", e.getMessage());
	        return responseJson;
	    }
	}
	public String ExportEmailAddressBook(JSONArray uidList) {

	    TLM.accessTLM().addReport("[ ALERT ADDRESS BOOK REST | EXPORT ] Calling export API...", 1);

	    String savedFilePath = null;

	    try {
	        // 1️⃣ Same payload as Browser request
	        JSONObject exportSchema = new JSONObject();
	        exportSchema.put("action", "export");
	        exportSchema.put("uids", uidList);

	        // 2️⃣ URL
	        String url = this.objBrowser.getBrowserURL() + "/api/v1/email_address_book/action";

	        // 3️⃣ POST
	        Response resp = RestCall.accessRestCall().doPost(url, exportSchema, null);

	        int statusCode = resp.getStatusCode();
	        String contentType = resp.getHeader("Content-Type");
	        String contentDisp = resp.getHeader("Content-Disposition");

	        // 4️⃣ Detect CSV
	      //  boolean isCSV = (contentType != null && contentType.contains("text/csv"));

	        if (statusCode == 200 ) {

	            // Extract file name
	            String fileName = "EmailContacts.csv";
	            if (contentDisp != null && contentDisp.contains("filename=")) {
	                fileName = contentDisp.split("filename=")[1].replace("\"", "");
	            }

	            // Prepare local save folder
	            String basePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()
	                    + File.separator + "exportMailing_ContactList";

	            File exportDir = new File(basePath);
	            if (!exportDir.exists()) exportDir.mkdirs();

	            savedFilePath = basePath + File.separator + fileName;

	            // Save file
	            byte[] fileBytes = resp.getBody().asByteArray();
	            java.nio.file.Files.write(java.nio.file.Paths.get(savedFilePath), fileBytes);

	            // Log success (one-liner)
	            TLM.accessTLM().addReport(
	                "[EXPORT] CSV exported successfully → " + savedFilePath,
	                1, "EQ", 1, 1
	            );
	        }
	        else {
	            // Log failure in one-liner
	            TLM.accessTLM().addReport(
	                "[EXPORT] FAILED → API returned non-CSV response (contentType=" + contentType + ")",
	                0, "EQ", 0, 1
	            );
	        }

	        return savedFilePath;

	    } catch (Exception e) {

	        // Log exception (one-liner)
	        TLM.accessTLM().addReport(
	            "[EXPORT] EXCEPTION → " + e.getMessage(),
	            0, "EQ", 0, 1
	        );

	        e.printStackTrace();
	        return null;
	    }
	}




	
}