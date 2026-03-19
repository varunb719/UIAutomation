package com.interra.baton.library.apiSchemaLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.json.JSONObject;

public class ContentLocation_Schema {
	private static volatile ContentLocation_Schema objContentLocation_RestAPI_Schemas = null;

	private ContentLocation_Schema() {

	}

	public static ContentLocation_Schema accessContentLocation_RestAPI_Schemas() {
		if (null == objContentLocation_RestAPI_Schemas) {
			synchronized (ContentLocation_Schema.class) {
				if (null == objContentLocation_RestAPI_Schemas) {
					objContentLocation_RestAPI_Schemas = new ContentLocation_Schema();
				}
			}
		}
		return objContentLocation_RestAPI_Schemas;
	}

	HashMap<String, String> paramMap = new HashMap();
	ArrayList<HashMap<String, String>> paramlist = new ArrayList<HashMap<String, String>>();
	JSONObject jsonObject = new JSONObject();
	JSONObject paramjson = new JSONObject();

	public JSONObject UNCContentLocationSchema(TreeMap<String, String> contentLoc) {
		
		jsonObject = new JSONObject();
		paramjson = new JSONObject();

		jsonObject.put("loc_name", contentLoc.get("Name *"));
		jsonObject.put("description", "UNC Location");
		paramjson.put("location", contentLoc.get("Location *"));
		paramjson.put("login", contentLoc.get("Login"));
		paramjson.put("password", contentLoc.get("Password"));
		jsonObject.put("params", paramjson);
		jsonObject.put("location_type","UNC"); 
		jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		return jsonObject;
	}

	public JSONObject SANContentLocationSchema(TreeMap<String, String> contentLoc) {

		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name",contentLoc.get("Name *"));
		jsonObject.put("description", "SAN Location");
		paramjson.put("location", contentLoc.get("Location *"));
		jsonObject.put("params",paramjson);
		jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		jsonObject.put("location_type", "SAN");
		return jsonObject;
	}
	
	public JSONObject FTPContentLocationSchema(TreeMap<String, String> contentLoc){
		jsonObject = new JSONObject();
		paramjson = new JSONObject();

		jsonObject.put("loc_name",contentLoc.get("Name *"));
		paramjson.put("address", contentLoc.get("Address *"));
		paramjson.put("port", contentLoc.get("Port *"));
		paramjson.put("login", contentLoc.get("Login *"));
		paramjson.put("password", contentLoc.get("Password *"));
		paramjson.put("servertype", contentLoc.get("Server Type *"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			paramjson.put("task_limit", contentLoc.get("Task Limit"));
		jsonObject.put("location_type", "FTP");
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		return jsonObject;
	}
	
	public JSONObject S3ContentLocationSchema(TreeMap<String, String> contentLoc){
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", contentLoc.get("Account Type *"));
		paramjson.put("accesskey", contentLoc.get("Access Key Id *"));
		paramjson.put("secretkey", contentLoc.get("Secret Access Key *"));
		paramjson.put("bucketname", contentLoc.get("Bucket Name *"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "S3");
		System.out.println(jsonObject);
		return jsonObject;
	}
	
	public JSONObject S3CompatibleContentLocationSchema(TreeMap<String, String> contentLoc){
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", "S3 compatible storage");
		paramjson.put("accesskey", contentLoc.get("Access Key Id *"));
		paramjson.put("secretkey", contentLoc.get("Secret Access Key *"));
		paramjson.put("bucketname", contentLoc.get("Bucket Name *"));
		if (contentLoc.containsKey("Endpoint Url"))
			paramjson.put("endpoint_url", contentLoc.get("Endpoint Url"));
		if (contentLoc.containsKey("Address"))
			paramjson.put("address", contentLoc.get("Address"));
		if (contentLoc.containsKey("Port"))
			paramjson.put("port", contentLoc.get("Port"));
		if (contentLoc.containsKey("Protocol"))
			paramjson.put("protocol", contentLoc.get("Protocol"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "S3");
		return jsonObject;
	}
	
	public JSONObject S3StorageOnEC2viaIAMrole(TreeMap<String, String> contentLoc){
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", contentLoc.get("Account Type *"));
		paramjson.put("bucketname", contentLoc.get("Bucket Name *"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "S3");
		return jsonObject;
	}
	
	public JSONObject azureContentLocationSchema(TreeMap<String, String> contentLoc){
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("account_name", contentLoc.get("Account Name *"));
		paramjson.put("account_key", contentLoc.get("Account Key *"));
		paramjson.put("storage_type", "Blob Storage");
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "AZURE");
		return jsonObject;
	}

	public JSONObject ProtocolLocationSchema(TreeMap<String, String> contentLoc) {
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("host", contentLoc.get("Host/IP *"));
		paramjson.put("protocol", contentLoc.get("Protocol *"));
		paramjson.put( "port", contentLoc.get("Port"));
		if (contentLoc.containsKey("Username"))
			paramjson.put( "username", contentLoc.get("Username"));
		if (contentLoc.containsKey("Password"))
			paramjson.put( "password", contentLoc.get("Password"));
		if (contentLoc.containsKey("Certificate"))
			jsonObject.put("certificate", contentLoc.get("Certificate"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "HTTP");
		return jsonObject;
	}
	
	public JSONObject DropboxLocationTokenBased(TreeMap<String, String> contentLoc) {
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", contentLoc.get("Registration Type *"));
		paramjson.put("token", contentLoc.get("Access Token *"));
		paramjson.put( "prefix", contentLoc.get("Location App Name *"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "DROPBOX");
		return jsonObject;
	}
	
	public JSONObject DropboxLocationUsingOAuth(TreeMap<String, String> contentLoc) {
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", contentLoc.get("Registration Type *"));
		paramjson.put("accesskey", contentLoc.get("Access Key Id *"));
		paramjson.put( "secretkey", contentLoc.get("Secret Access Key *"));
		paramjson.put( "prefix", contentLoc.get("Location App Name *"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "DROPBOX");
		return jsonObject;
	}
	
	public JSONObject GCSLocationSchema(TreeMap<String, String> contentLoc) {
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", "GCS");
		paramjson.put("privatekeyinfo", contentLoc.get("Private key *"));
		paramjson.put( "bucketname", contentLoc.get("Bucket Name"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "GCS");
		return jsonObject;
	}
	
	public JSONObject GCSLocationViaGCESchema(TreeMap<String, String> contentLoc) {
		jsonObject = new JSONObject();
		paramjson = new JSONObject();
		jsonObject.put("loc_name", contentLoc.get("Name *"));
		paramjson.put("accountType", "GCS_GCE");
		paramjson.put( "bucketname", contentLoc.get("Bucket Name"));
		jsonObject.put("params",paramjson);
		if (contentLoc.containsKey("Task Limit"))
			jsonObject.put("task_limit", contentLoc.get("Task Limit"));
		if(contentLoc.containsKey("description"))
			jsonObject.put("description", contentLoc.get("description"));
		jsonObject.put("location_type", "GCS");
		return jsonObject;
	}
	
}
