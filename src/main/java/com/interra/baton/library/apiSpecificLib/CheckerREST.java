package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;

import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class CheckerREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public CheckerREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	/**
	 * @return Checker list
	 */
	public HashMap<String, Integer> getListOfCheckers(String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling getListOfCheckers api....", 1);
		HashMap<String, Integer> idsMap = new HashMap<>();
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);;
		System.out.println(resp.getBody().asString());
		HashMap<Object, Object> dataMap = new HashMap<>();
		ParseObject.getJSONMap(responseBody, "address", "id", dataMap);
		for (Object address : dataMap.keySet()) {
			idsMap.put((String) address, (Integer) dataMap.get(address));
		}
		return idsMap;
	}
	
	/**
	 * @return Checker list of given id
	 */
	public Object getCheckerDataOfGivenChecker(String checker, String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling getCheckerDataOfGivenId api....", 1);
		HashMap<String, Integer> idAddressMap = this.getListOfCheckers(token);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/"+idAddressMap.get(checker).toString();
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		return responseBody;
	}
	
	@SuppressWarnings("unchecked")
	public void setCheckerUsesAtDefaultLimit(String token) {
		HashMap<String, Integer> idAddressMap = this.getListOfCheckers(token);
		for (String address : idAddressMap.keySet()) {
			Object responseBody = getCheckerDataOfGivenChecker(address, token);
			ArrayList<Object> dataList = new ArrayList<>();
			dataList = (ArrayList<Object>) ParseObject.getJSONData(responseBody, "total_cores", dataList);
			Integer totalCore = (Integer)dataList.get(0);
			Integer allocated_cores = totalCore -2;
			Integer core_per_task = allocated_cores/2;
			updateCoresofGivenID(idAddressMap.get(address), allocated_cores, core_per_task, token);
		}
	}
	
	/**
	 * @return register Checker 
	 */
	public String registerChecker(String ipAddress, int port, String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling registerChecker api....", 1);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers";
		JSONObject checkerJson = new org.json.JSONObject();
		checkerJson.put("ip_address", ipAddress);
		checkerJson.put("port", port);
		resp = RestCall.accessRestCall().doPost(this.urlToRead, checkerJson, token);
		System.out.println(resp.getStatusCode());
		System.out.println(resp.getBody().asString());
		if(resp.getStatusCode() == 201){
			returnMsg = "Checker registered.";
		}
		else {
			returnMsg = resp.getBody().asString();
		}
		return returnMsg;
	}
	
	public Integer getIdOfChecker(String checker, String token) {
		TLM.accessTLM().addReport("[ CheckerREST ] calling getIdOfChecker api...", 1);
		Object resp = this.getCheckerDataOfGivenChecker(checker, token);
		HashMap<Object, Object> DataMap = new HashMap<>();
		ParseObject.getJSONMap(resp, "address", "id", DataMap);
		return (Integer) DataMap.get(checker);
	}
	
	/**
	 * @return delete Checker list
	 */
	public String deleteAllChecker(String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling deleteAllChecker api....", 1);
		HashMap<String, Integer> checkersMap = this.getListOfCheckers(token);
		String checkerList = null;
		String returnMsg = null;
		Response resp = null;
		if(checkersMap.keySet().size() > 1){
			checkerList = checkersMap.values().toString();
		}
		else{
			checkerList = checkersMap.values().iterator().next().toString();
		}
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/"+checkerList;
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if(resp.getStatusCode() == 204){
			returnMsg = "Checker deleted successfully.";
		}
		return returnMsg;
	}
	
	/**
	 * @return delete particular Checker 
	 */
	public String deleteParticularChecker(String id, String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling deleteAllChecker api....", 1);
		HashMap<String, Integer> checkersMap = this.getListOfCheckers(token);
		String checkerList = null;
		String returnMsg = null;
		Response resp = null;
		if(checkersMap.keySet().size() > 1){
			checkerList = checkersMap.values().toString();
		}
		else{
			checkerList = checkersMap.values().iterator().next().toString();
		}
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/"+checkerList;
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if(resp.getStatusCode() == 204){
			returnMsg = "Checker deleted successfully.";
		}
		return returnMsg;
	}
	
	/**
	 * @return update Checker 
	 */
	public String updateCoresofGivenID(Integer id, Integer allocated_cores, Integer core_per_task, String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling updateCoresofGivenID api....", 1);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/"+id.toString();;
		JSONObject checkerJson = new org.json.JSONObject();
		checkerJson.put("allocated_cores", allocated_cores);
		checkerJson.put("core_per_task", core_per_task);
		resp = RestCall.accessRestCall().doPatch(this.urlToRead, checkerJson, token);
		if(resp.getStatusCode() == 200){
			returnMsg = "Checker updated.";
		}
		return returnMsg;
	}
	
	/**
	 * @return is Alive Checker
	 */
	public Boolean checkProvidedCheckerIsAlive(Integer id, String token){
		TLM.accessTLM().addReport("[CheckerREST] Calling checkProvidedCheckerIsAlive api....", 1);
		Response resp = null;
		ArrayList<String> value11 = new ArrayList<>();
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/"+id.toString()+"/is_alive";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		ArrayList<Object> value1 = new ArrayList<>();
		ParseObject.getJSONData(responseBody, "alive", value1);
		for (Object data : value1) {
			value11.add(data.toString());
		}
		return Boolean.valueOf(value11.get(0));
	}
	
	public String make_Checker_Primary_Secondary(JSONArray checkersID, String state, String token) {
		TLM.accessTLM().addReport("[CheckerREST] Calling api to make checkers Primary or Secondary ....", 1);
		String returnMsg = null;
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/actions";
		JSONObject checkerJson = new org.json.JSONObject();
		if (state.equals("primary") || state.equals("Primary") || state.equalsIgnoreCase("primary")) {
			checkerJson.put("action", "set_as_primary");
		} else {
			checkerJson.put("action", "set_as_secondary");
		}
		checkerJson.put("ids", checkersID);
		resp = RestCall.accessRestCall().doPost(this.urlToRead, checkerJson, token);
		System.out.println(resp.getBody().asString());
		if (resp.getStatusCode() == 200) {
			if (state.equals("primary") || state.equals("Primary") || state.equalsIgnoreCase("primary")) {
				returnMsg = "Checkers Set as Primary.";
			} else {
				returnMsg = "Checkers Set as Secondary.";
			}
		}
		return returnMsg;
	}
	
	/**
	 * @return is action on Checker
	 */
	public String actionsOnChecker(Integer id, String action, String path, String token) {
		TLM.accessTLM().addReport("[CheckerREST] Calling actionsOnChecker api....", 1);
		Response resp = null;
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/" + id.toString() + "/actions";
		JSONObject checkerJson = new org.json.JSONObject();
		if (action.equals("Add")) {
			checkerJson.put("action", "add_project_folder");
			checkerJson.put("dir", path);
		} else if (action.equals("Delete")) {
			checkerJson.put("action", "delete_project_folder");
			JSONArray dirArray = new JSONArray();
			dirArray.put(path);
			checkerJson.put("dir", dirArray);
		} else if (action.equals("Set As Current")) {
			checkerJson.put("action", "set_as_current");
			checkerJson.put("dir", path);
		}
		
		resp = RestCall.accessRestCall().doPost(this.urlToRead, checkerJson, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = "";
		}
		return returnMsg;
	}

	public String enable_disable_setting_copysharedFilesForVerification(Integer iD, boolean param, JSONArray contentLocationIDs, String token) {
		TLM.accessTLM().addReport("[CheckerREST] Calling enable_disable_setting_copysharedFilesForVerification api....", 1);
		Response resp = null;
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/checkers/" + iD.toString() + "/actions";
		JSONObject requestJson = new JSONObject();

	    requestJson.put("action", "updateCopyFileAlwaysValue");
	    requestJson.put("checker_id", iD.toString());
	    requestJson.put("copy_file_always_shared", param);

	    // declared internally as requested
	    requestJson.put("copy_file_always_cloud", false);
	    requestJson.put("content_locations", contentLocationIDs);
	    requestJson.put("cloud_cls", new JSONArray());
		
		resp = RestCall.accessRestCall().doPost(this.urlToRead, requestJson, token);
		if (resp.getStatusCode() == 200) {
			returnMsg = "";
		}
		return returnMsg;
	}
	
}