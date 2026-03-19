package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.RestAssured;
import io.restassured.parsing.Parser;
import io.restassured.response.Response;

class UserAccountREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public UserAccountREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	/**
	 * @return Add a user in user account
	 */
	public Object addUserAccount(HashMap<String, String> userAccountMap, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling addUserAccount api....", 1);
		JSONObject obj = new JSONObject();
		obj.put("username", userAccountMap.get("Login ID *"));
		obj.put("password", userAccountMap.get("Password *"));
		obj.put("name", userAccountMap.get("Name *"));
		if (userAccountMap.containsKey("Email"))
			obj.put("email", userAccountMap.get("Email"));
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, obj, token);
		Object asc = resp.getBody().as(Object.class);
		int reponse_Code = resp.getStatusCode();
		if (reponse_Code == 201) {
			return "User Registered Successfully";
		}
		ArrayList<Object> messageList = new ArrayList<>();
		ParseObject.getJSONData(asc, "message", messageList);
		return messageList.get(0);
	}

	public Object addGroupAccount(Map<String, String> GroupAccountMap, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling addGroupAccount api....", 1);
		JSONObject obj = new JSONObject();
		obj.put("name", GroupAccountMap.getOrDefault("name", ""));
		obj.put("description", GroupAccountMap.getOrDefault("description", ""));

		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/groups";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, obj, token);
		Object asc = resp.getBody().as(Object.class);
		int reponse_Code = resp.getStatusCode();
		if (reponse_Code == 201) {
			return "Group Registered Successfully";
		}
		ArrayList<Object> messageList = new ArrayList<>();
		ParseObject.getJSONData(asc, "message", messageList);
		return messageList.get(0);
	}

	public List<HashMap<String, Object>> getListOfAllUsers(String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling GetListOfUserAccount method....", 1);

		Response resp = null;

		try {
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users";
			resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
			if (resp.getStatusCode() != 200) {
				System.out.println("Error: Received status code " + resp.getStatusCode());
				throw new IllegalStateException("Error response received. Status code: " + resp.getStatusCode());
			}
			List<HashMap<String, Object>> responseBody = resp.getBody().as(List.class);
			return responseBody;

		} catch (Exception e) {
			System.out.println("Exception occurred while calling the API: " + e.getMessage());
			e.printStackTrace();
			return null;
		}

	}

	public List<HashMap<String, Object>> getListOfAllGroups(String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling getListOfAllGroups method....", 1);

		Response resp = null;

		try {
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/groups";
			resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
			if (resp.getStatusCode() != 200) {
				System.out.println("Error: Received status code " + resp.getStatusCode());
				throw new IllegalStateException("Error response received. Status code: " + resp.getStatusCode());
			}
			List<HashMap<String, Object>> responseBody = resp.getBody().as(List.class);
			return responseBody;

		} catch (Exception e) {
			System.out.println("Exception occurred while calling the API: " + e.getMessage());
			e.printStackTrace();
			return null;
		}

	}

	public String deleteUserGroups(JSONObject entityList, String token, String entityType) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling Delete " + entityType + " method....", 1);
		Response resp = null;
		try {
			String endpoint = "";
			if ("Users".equalsIgnoreCase(entityType)) {
				endpoint = "/api/v1/accounts/users";
			} else if ("Groups".equalsIgnoreCase(entityType)) {
				endpoint = "/api/v1/accounts/groups";
			} else {
				throw new IllegalArgumentException("Invalid entity type: " + entityType);
			}

			this.urlToRead = this.objBrowser.getBrowserURL() + endpoint;
			resp = RestCall.accessRestCall().doDelete(this.urlToRead, entityList, token);

			if (resp.getStatusCode() != 204) {
				System.out.println("Error: Received status code " + resp.getStatusCode());
				throw new IllegalStateException("Error response received. Status code: " + resp.getStatusCode());
			}

			return "Deletion Successful.";

		} catch (Exception e) {
			System.out.println("Exception occurred while calling the API: " + e.getMessage());
			e.printStackTrace();
			return null;
		}
	}

	public List<HashMap<String, Object>> getAccountsRole(String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling GetAccountsRole method....", 1);

		Response resp = null;

		try {
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/roles";
			resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
			if (resp.getStatusCode() != 200) {
				System.out.println("Error: Received status code " + resp.getStatusCode());
				throw new IllegalStateException("Error response received. Status code: " + resp.getStatusCode());
			}
			List<HashMap<String, Object>> responseBody = resp.getBody().as(List.class);
			return responseBody;

		} catch (Exception e) {
			System.out.println("Exception occurred while calling the API: " + e.getMessage());
			e.printStackTrace();
			return null;
		}

	}
	

	public String editSelectedGroup(String groupName, String[] listOfpermissions, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling GetAccountsRole method....", 1);
		List<HashMap<String, Object>> groups = this.getListOfAllGroups(null);
		System.out.println(groups.get(0).get("id").toString());
		Response resp = null;
		JSONObject outer = new JSONObject();
		JSONArray arr1 = new JSONArray();
		JSONArray arr = new JSONArray(listOfpermissions);
		outer.put("usernames", arr);
		outer.put("description", groups.get(0).get("description").toString());
		outer.put("roles", arr1);
		try {
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/groups/"+groups.get(0).get("id").toString();
			resp = RestCall.accessRestCall().doPut(this.urlToRead, outer, token);
			if (resp.getStatusCode() == 200) {
				return "Group is edited successfully.";
			}
		} catch (Exception e) {
			System.out.println("Exception occurred while calling the API: " + e.getMessage());
			e.printStackTrace();
		}
		return null;
	}
	
	
	/**
	 * @return Add LDAP Server
	 */
	public String addLDAPServer(HashMap<String, String> LDAPServerMap, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling addLDAPServer api....", 1);
		JSONObject obj = new JSONObject();
		obj.put("host", LDAPServerMap.get("Host"));
		obj.put("port", Integer.parseInt(LDAPServerMap.get("Port")));
		if(LDAPServerMap.get("Use SSL").equals("OFF")) {
			obj.put("ssl", false);
		}
		else {
			obj.put("ssl", true);
		}
		obj.put("bind_dn", LDAPServerMap.get("Bind DN"));
		obj.put("bind_pwd", LDAPServerMap.get("Bind password"));
		obj.put("login_attr", LDAPServerMap.get("Login Attribute"));
		if(LDAPServerMap.containsKey("Assign Viewer as default role")) {
			if(LDAPServerMap.get("Assign Viewer as default role").equals("ON")) {
				obj.put("default_viewer_role", true);
			}
			else {
				obj.put("default_viewer_role", false);
			}
		}
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/ldap";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, obj, token);
		Object asc = resp.getBody().as(Object.class);
		int reponse_Code = resp.getStatusCode();
		if (reponse_Code == 201) {
			return "LDAP Server registered successfully";
		}
		ArrayList<Object> messageList = new ArrayList<>();
		ParseObject.getJSONData(asc, "message", messageList);
		return messageList.get(0).toString();
	}
	
	/**
	 * @return Add LDAP Server
	 */
	public String activateLDAPServer(String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling activateLDAPServer api....", 1);
		JSONObject obj = new JSONObject();
		obj.put("action", "activate");
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/ldap/actions";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, obj, token);
		Object asc = resp.getBody().as(Object.class);
		int reponse_Code = resp.getStatusCode();
		if (reponse_Code == 201) {
			return "LDAP activated.";
		}
		ArrayList<Object> messageList = new ArrayList<>();
		ParseObject.getJSONData(asc, "message", messageList);
		return messageList.get(0).toString();
	}
	
	
	/**
	 * @return Add a user in user account
	 */
	public HashMap<String, Object> getParticularLDAPUserData(String userName, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling addUserAccount api....", 1);
		JSONObject obj = new JSONObject();
		obj.put("action", "get_user_details");
		obj.put("username", userName);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/ui/accounts/users/actions?ldap";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, obj, token);
		int reponse_Code = resp.getStatusCode();
		HashMap<String, Object> responseBody = resp.getBody().as(HashMap.class);
		return responseBody;
	}
	
	/**
	 * @return Add LDAP Server
	 */
	public String updateLDAPServerRolesOfParticularUser(String userName, String[] LDAPServerRolesList, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling updateLDAPServerRolesOfParticularUser api....", 1);
		JSONObject obj = new JSONObject();
		HashMap<String, Object> userData = RestApiCaller.accessRestApiCaller().getParticularLDAPUserData("auto.u1");
		obj.put("groups", userData.get("groups"));
		obj.put("remove_groups", new String[] {});
		obj.put("add_groups", new String[] {});
		obj.put("name", userName);
		JSONArray roles = new JSONArray(LDAPServerRolesList);
		obj.put("roles", roles);
		obj.put("email", userData.get("email"));
		System.out.println(obj);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/ui/accounts/users/"+userName+"?ldap";
		Response resp = RestCall.accessRestCall().doPut(this.urlToRead, obj, token);
		int reponse_Code = resp.getStatusCode();
		System.out.println(reponse_Code);
		if(reponse_Code == 200) {
			return "updated successfully";
		}
		return "Failed to update";
	}
	
	public String deleteLDAPServer(String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling deleteLDAPServer method....", 1);
		Response resp = null;
		try {
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/ldap";
			resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);

			if (resp.getStatusCode() != 204) {
				System.out.println("Error: Received status code " + resp.getStatusCode());
				throw new IllegalStateException("Error response received. Status code: " + resp.getStatusCode());
			}
			return "Deletion Successful.";

		} catch (Exception e) {
			System.out.println("Exception occurred while calling the API: " + e.getMessage());
			e.printStackTrace();
			return null;
		}
	}
	
	/**
	 * @return Add LDAP Server
	 */
	public String updateLDAPGroupPermissionOfGivenGroup(String userName, String[] LDAPPermissionList, String token) {
		TLM.accessTLM().addReport("[UserAccountREST] Calling updateLDAPServerRolesOfParticularUser api....", 1);
		JSONObject obj = new JSONObject();
		obj.put("usernames", new String[] {});
		obj.put("description", "");
		JSONArray roles = new JSONArray(LDAPPermissionList);
		obj.put("roles", roles);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/ui/accounts/groups/"+userName+"?ldap";
		Response resp = RestCall.accessRestCall().doPut(this.urlToRead, obj, token);
		int reponse_Code = resp.getStatusCode();
		System.out.println(reponse_Code);
		if(reponse_Code == 200) {
			return "updated successfully";
		}
		return "Failed to update";
	}

}