package com.interra.baton.library.apiSchemaLib;

import org.json.JSONArray;
import org.json.JSONObject;

public class Alerts_RestAPI_Schemas {
	private static volatile Alerts_RestAPI_Schemas objAlerts_RestAPI_Schemas = null;

	public static Alerts_RestAPI_Schemas accessAlert_RestAPI_Schemas() {
		if (null == objAlerts_RestAPI_Schemas) {
			synchronized (TestPlan_RestAPI_Schema.class) {
				if (null == objAlerts_RestAPI_Schemas) {
					objAlerts_RestAPI_Schemas = new Alerts_RestAPI_Schemas();
				}
			}
		}
		return objAlerts_RestAPI_Schemas;
	}

	
	public JSONObject performActionOnMultipleAlert() {
		JSONObject alertAction = new JSONObject();

        JSONArray alertsArray = new JSONArray();
        alertAction.put("alerts", alertsArray);

        alertAction.put("action", "");
        

        return alertAction;
		
	}
	
	public JSONObject performActionOnSingleAlert() {
		JSONObject alertAction = new JSONObject();        
        alertAction.put("action", "");
        alertAction.put("new_alert", "");
        
        return alertAction;
		
	}

	public JSONObject deleteOnMultipleAlert() {
		JSONObject alertAction = new JSONObject();
        JSONArray alertsArray = new JSONArray();
        alertAction.put("alerts", alertsArray);
        return alertAction;
		
	}

	public JSONObject createAlertSchema() {
	    JSONObject alert = new JSONObject();

	    alert.put("testplan_name", "");
	    alert.put("name", "Alert 2");
	    alert.put("type", "task");

	    // Empty array for apply_for_users
	    alert.put("apply_for_users", new JSONArray());

	    // Events
	    JSONArray events = new JSONArray();
	    alert.put("events", events);

	    // Email action
	    JSONObject emailAction = new JSONObject();

	    JSONObject toList = new JSONObject();
	    toList.put("emails", new JSONArray().put("btnreg15@nda.interrasystems.com"));
	    toList.put("groups", new JSONArray());
	    toList.put("ldapgroups", new JSONArray());

	    JSONObject ccList = new JSONObject();
	    ccList.put("emails", new JSONArray());
	    ccList.put("groups", new JSONArray());
	    ccList.put("ldapgroups", new JSONArray());

	    emailAction.put("to_list", toList);
	    emailAction.put("cc_list", ccList);
	    emailAction.put("email_template", "Detailed Alert E-mail");

	    alert.put("email_action", emailAction);

	    // isGlobal flag
	    alert.put("isGlobal", false);

	    // Current user
	    alert.put("current_user", "admin");

	    // TCP Action
	    JSONObject tcpAction = new JSONObject();
	    tcpAction.put("ip_address", "");
	    tcpAction.put("port", 1234);
	    alert.put("tcp_action", tcpAction);

	    // UDP Action
	    JSONObject udpAction = new JSONObject();
	    udpAction.put("ip_address", "");
	    udpAction.put("port", 212);
	    alert.put("udp_action", udpAction);

	    // HTTP Action
	    JSONObject httpAction = new JSONObject();
	    httpAction.put("url", "");
	    alert.put("http_action", httpAction);

	    return alert;
	}


	public JSONObject editAlertSchema() {
	    JSONObject alert = new JSONObject();

	    // 1. Events
	    JSONArray events = new JSONArray();
	    alert.put("events", events);

	    // 2. TCP Action
	    JSONObject tcpAction = new JSONObject();
	    tcpAction.put("enabled", false);  // false = disabled
	    tcpAction.put("ip_address", "");
	    tcpAction.put("port", "");
	    alert.put("tcp_action", tcpAction);

	    // 3. Email Action
	    JSONObject emailAction = new JSONObject();

	    JSONObject toList = new JSONObject();
	    toList.put("emails", new JSONArray());
	    toList.put("groups", new JSONArray());
	    toList.put("ldapgroups", new JSONArray());

	    JSONObject ccList = new JSONObject();
	    ccList.put("emails", new JSONArray());
	    ccList.put("groups", new JSONArray());
	    ccList.put("ldapgroups", new JSONArray());

	    emailAction.put("to_list", toList);
	    emailAction.put("cc_list", ccList);
	    emailAction.put("email_template", "Detailed Alert E-mail");

	    alert.put("email_action", emailAction);

	    // 4. HTTP Action
	    JSONObject httpAction = new JSONObject();
	    httpAction.put("url", "");
	    alert.put("http_action", httpAction);

	    // 5. UDP Action
	    JSONObject udpAction = new JSONObject();
	    udpAction.put("ip_address", "");
	    udpAction.put("port", "");
	    alert.put("udp_action", udpAction);

	   
	    return alert;
	}

	
	public JSONObject createEmailAddressBookSchema() {
	    JSONObject emailAddressBook = new JSONObject();
	    emailAddressBook.put("e_type", "maillist");
	    emailAddressBook.put("name", "TestMailing1");
	    emailAddressBook.put("desc", "TestMailing description");
	    JSONArray contactList = new JSONArray();
	    emailAddressBook.put("contact_list", contactList);

	    return emailAddressBook;
	}
	
	public JSONObject createContactListSchema() {
	    JSONObject ContactList = new JSONObject();
	    ContactList.put("e_type", "contact");
	    ContactList.put("name", "TestMailing1");
	    ContactList.put("email", "test@abc.com");
	    JSONArray mailList = new JSONArray();
	    ContactList.put("member_list", mailList);

	    return ContactList;
	}
	
	public JSONObject exportEmailAddressBookSchema() {
	    JSONObject exportSchema = new JSONObject();
	    exportSchema.put("action", "export");
	    exportSchema.put("uids", new JSONArray()); // initially empty
	    return exportSchema;
	}

	
}
