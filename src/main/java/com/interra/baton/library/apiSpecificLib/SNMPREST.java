package com.interra.baton.library.apiSpecificLib;

import java.util.HashMap;

import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class SNMPREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public SNMPREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	/**
	 * @return register SNMP using Non-Exposed API
	 */
	public String registerSNMP(String ipAddress, String community, int port, String token) {
		TLM.accessTLM().addReport("[SNMPREST] Calling registerSNMP (Non-Exposed) api....", 1);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/snmp";
		JSONObject checkerJson = new org.json.JSONObject();
		checkerJson.put("host_ip", ipAddress);
		checkerJson.put("community", community);
		checkerJson.put("port", port);
		resp = RestCall.accessRestCall().doPost(this.urlToRead, checkerJson, token);
		if (resp.getStatusCode() == 201) {
			returnMsg = "SNMP registered.";
		}
		return returnMsg;
	}

	/**
	 * @return SNMP list using Non-Exposed API
	 */
	public HashMap<String, Integer> getListOfSNMP(String token) {
		TLM.accessTLM().addReport("[CheckerREST] Calling getListOfSNMP (Non-Exposed) api....", 1);
		HashMap<String, Integer> idsMap = new HashMap<>();
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/snmp";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		;
		HashMap<Object, Object> dataMap = new HashMap<>();
		ParseObject.getJSONMap(responseBody, "host_ip", "id", dataMap);
		for (Object address : dataMap.keySet()) {
			idsMap.put((String) address, (Integer) dataMap.get(address));
		}
		return idsMap;
	}

	/**
	 * @return id of SNMP using Non-Exposed API
	 */
	public Integer getIdOfSNMP(String ipAdddress, String token) {
		TLM.accessTLM().addReport("[ SNMPREST ] calling getIdOfSNMP (Non-Exposed) api...", 1);
		HashMap<String, Integer> DataMap = this.getListOfSNMP(token);
		return (Integer) DataMap.get(ipAdddress);
	}

	/**
	 * @return delete All SNMP using Non-Exposed API
	 */
	public String deleteAllSNMP(String ipAddress, String token) {
		TLM.accessTLM().addReport("[CheckerREST] Calling deleteAllChecker (Non-Exposed) api....", 1);
		Response resp = null;
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/snmp";
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "SNMP deleted successfully.";
		}
		return returnMsg;
	}

}