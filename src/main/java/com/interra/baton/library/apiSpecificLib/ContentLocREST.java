package com.interra.baton.library.apiSpecificLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;

import com.google.gson.JsonObject;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSchemaLib.ContentLocation_Schema;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class ContentLocREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public ContentLocREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}
	
	
	/**
	 * @return all contentLocation list
	 */
	public HashMap<String, String> getListOfContentLocation(String token){
		TLM.accessTLM().addReport("[ContentLocREST] Calling GetListOfContentLocation method....", 1);
		HashMap<String, String> idsMap = new HashMap<>();
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/locations";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);;
		HashMap<Object, Object> dataMap = new HashMap<>();
		ParseObject.getJSONMap(responseBody, "path", "id", dataMap);
		for (Object address : dataMap.keySet()) {
			idsMap.put((String) address, (String) dataMap.get(address));
		}
		return idsMap;
	}
	
	public String getContentLocationIdOfGivenPath(String path, String token) {
		TLM.accessTLM().addReport("[ContentLocREST] Calling GetContentLocationIdOfGivenPath method....", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/locations";
		Response response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		String id = null;
		String responsebody = response.getBody().asString();
		if(response.getStatusCode() == 200) {
			JSONArray array = new JSONArray(responsebody);  
			for(int i=0; i < array.length(); i++)   
			{  
				org.json.JSONObject object = array.getJSONObject(i);
				if(object.get("path").toString().toLowerCase().contains(path.toLowerCase())) {
					return object.get("id").toString();
				}
			}
		}
		else {
			TLM.accessTLM().addReport("Can't get list of registered content location....", 1);
		}
		return id;  
	}
	
	
	
	public String deleteSpecificContentLocation(String LocPath, String token) {
		TLM.accessTLM().addReport("[ContentLocREST] Calling DeleteSpecificContentLocation method....", 1);
		String id = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(LocPath, token);
		Response response = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/locations/" + id;
		response = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		String str = null;
		if(response.getStatusCode() == 204){
			str = "Deletion Successful.";
		}
		return str;
	}
	
	
	public String  getContentLocationDetailofGivenId(String LocId, String token) {
		TLM.accessTLM().addReport("[ContentLocREST] Calling  getContentLocationDetailofGivenId method....", 1);
		
		Response response = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/locations/" + LocId;
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		
		return response.asString();
		
	}
	public Object RegisterContentLocation(String locationType, TreeMap<String, String> contentLoc, String token){
		TLM.accessTLM().addReport("[ContentLocREST] Calling RegisterContentLocation method....", 1);
		String url = this.objBrowser.getBrowserURL() + "/api/v1/locations";
		JSONObject location = new JSONObject();
        Response response = null;
		if(locationType.equals("UNC")){
			
			ArrayList<String> domainIPs = SuiteUtility.accessSuiteUtility().getListOfDomainMachines();
			int flag = 0 ;
			for(String ip : domainIPs) {
				if(contentLoc.get("Location *").contains(ip)) {
					flag=1;
					break;
				}
			}
			
			if(contentLoc.get("Login")=="media" && flag==1){
				contentLoc.put("Login", "");
				contentLoc.put("Password", "");
				
			}
			
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().UNCContentLocationSchema(contentLoc);
		}
		if(locationType.equalsIgnoreCase("SAN")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().SANContentLocationSchema(contentLoc);
		}
		if(locationType.equals("FTP")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().FTPContentLocationSchema(contentLoc);
		}
		if(locationType.equals("S3")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().S3ContentLocationSchema(contentLoc);
		}
		if(locationType.contains("S3 Compatible Location")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().S3CompatibleContentLocationSchema(contentLoc);
		}
		if(locationType.contains("EC2 via IAM role")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().S3StorageOnEC2viaIAMrole(contentLoc);
		}
		if(locationType.contains("azure")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().azureContentLocationSchema(contentLoc);
		}
		if(locationType.contains("Dropbox Token Based")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().DropboxLocationTokenBased(contentLoc);
		}
		if(locationType.contains("Dropbox Using Outh")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().DropboxLocationUsingOAuth(contentLoc);
		} 
		if(locationType.contains("HTTP Server")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().ProtocolLocationSchema(contentLoc);
		}
		if(locationType.contains("GCS Storage")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().GCSLocationSchema(contentLoc);
		}
		if(locationType.contains("GCS location via GCE ")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().GCSLocationViaGCESchema(contentLoc);
		}
		response = RestCall.accessRestCall().doPost(url, location, token);
		Object returnjson = response.getBody().as(Object.class);
		return returnjson;
	}
	
	public String deleteMultipleContentLocation(ArrayList<String> LocPath, String token) {
		TLM.accessTLM().addReport("[ContentLocREST] Calling DeleteSpecificContentLocation method....", 1);
		HashMap<String, String> Loc_id_Map = this.getListOfContentLocation(token);
		ArrayList<String> idList = new ArrayList<String>();
		System.out.println(LocPath);
		String locId = null ;
		for (String loc : LocPath){
			// Changed by Garima - Will discuss with saurabh for this, 	Loc_id_Map  containing not key loc 
			idList.add(Loc_id_Map.get(loc));
//			locId = this.getContentLocationIdOfGivenPath(loc,null);
//			idList.add(locId);
		}
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("ids", idList);
		Response response = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/locations";
		response = RestCall.accessRestCall().doDelete(this.urlToRead, mediaMap, token);
		System.out.println(response.asString());
		String str = null;
		if(response.getStatusCode() == 204){
			str = "Deletion Successful.";
		}
		return str;
	}
	
	public Object updateContentLocationOfGivenLocation(String locationPath, String locationType, TreeMap<String, String> contentLoc, String token){
		TLM.accessTLM().addReport("[ContentLocREST] Calling RegisterContentLocation method....", 1);
		String id = this.getContentLocationIdOfGivenPath(locationPath, token);
		String url = this.objBrowser.getBrowserURL() + "/api/v1/locations/"+ id;
		JSONObject location = new JSONObject();
        Response response = null;
		if(locationType.equals("UNC")){
			/**  Code added by varun **/
			ArrayList<String> domainIPs = SuiteUtility.accessSuiteUtility().getListOfDomainMachines();
//			int flag = 0 ;
//			for(String ip : domainIPs) {
//				if(contentLoc.get("Location *").contains(ip)) {
//					flag=1;
//					break;
//				}
//			}
//			
//			if(contentLoc.get("Login")=="media" && flag==1){
//				contentLoc.put("Login", "");
//				contentLoc.put("Password", "");
//				
//			}
			/**************************************************/
			
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().UNCContentLocationSchema(contentLoc);		
			
			/** Code addd by VArun  **/
				location.remove("location_type");
				JSONObject paramsObj = location.getJSONObject("params");
	
				// Remove the 'location' key from it
				paramsObj.remove("location");
	
				// (Optional) Re-assign if you're manipulating outside
				location.put("params", paramsObj);
				/**************************************************/
			
				/* Garima */
				if (contentLoc.containsKey("Location Name *")) {
			        location.put("loc_name", contentLoc.get("Location Name *"));
			    }
			    if (contentLoc.containsKey("Description")) {
			        location.put("description", contentLoc.get("Description"));			    
			    }
			    if(contentLoc.containsKey("Task Limit")) {
			    	location.put("task_limit", contentLoc.get("Task Limit"));
			    }
		}
		if(locationType.equals("SAN")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().UNCContentLocationSchema(contentLoc);
		}
		if(locationType.equals("FTP")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().FTPContentLocationSchema(contentLoc);
		}
		if(locationType.equals("S3")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().S3ContentLocationSchema(contentLoc);
			location.remove("location_type");
		}
		if(locationType.contains("S3 Compatible Location")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().S3CompatibleContentLocationSchema(contentLoc);
		}
		if(locationType.contains("EC2 via IAM role")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().S3StorageOnEC2viaIAMrole(contentLoc);
		}
		if(locationType.contains("azure")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().azureContentLocationSchema(contentLoc);
		}
		if(locationType.contains("Dropbox Token Based")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().DropboxLocationTokenBased(contentLoc);
		}
		if(locationType.contains("Dropbox Using Outh")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().DropboxLocationUsingOAuth(contentLoc);
		} 
		if(locationType.contains("HTTP Server")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().ProtocolLocationSchema(contentLoc);
		}
		if(locationType.contains("GCS Storage")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().GCSLocationSchema(contentLoc);
		}
		if(locationType.contains("GCS location via GCE ")){
			location = ContentLocation_Schema.accessContentLocation_RestAPI_Schemas().GCSLocationViaGCESchema(contentLoc);
		}
		response = RestCall.accessRestCall().doPatch(url, location, token);
		Object returnjson = response.getBody().as(Object.class);
		return returnjson;
	}
	
	public Object actionOnContentLocation(String actionType, ArrayList<String> contentLocList, String token){
		TLM.accessTLM().addReport("[ContentLocREST] Calling RegisterContentLocation method....", 1);
		String url = this.objBrowser.getBrowserURL() + "/api/v1/locations/actions";
		JSONObject locationMap = new JSONObject();
        Response response = null;
        HashMap<String, String> Loc_id_Map = this.getListOfContentLocation(token);
        
       
        System.out.println(Loc_id_Map);
		//ArrayList<String> idList = new ArrayList<>();
		ArrayList<String> idList = new ArrayList<String>();
		String locId = null ;
		for (String loc : contentLocList){
			locId = this.getContentLocationIdOfGivenPath(loc,null);
			//idList.add(Loc_id_Map.get(loc));
			idList.add(locId);
		}
        locationMap.put("action", actionType);
        locationMap.put("location_ids", idList);
		response = RestCall.accessRestCall().doPost(url, locationMap, token);
		Object returnjson = response.getBody().as(Object.class);
		return returnjson;
	}
}