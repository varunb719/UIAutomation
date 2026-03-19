package com.interra.rest.Library;

import java.io.IOException;
import java.util.HashMap;

import org.apache.http.client.ClientProtocolException;
import org.json.JSONObject;

import com.fasterxml.jackson.core.JsonGenerationException;
import com.interra.baton.library.appSpecificLib.Configuration;
import com.interra.baton.library.sustainableLib.PureRest;
//import com.fasterxml.jackson.databind.JsonMappingException;
//import com.interra.rest.Controller.LogManager;

import io.restassured.RestAssured;
import io.restassured.authentication.PreemptiveBasicAuthScheme;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class APIUtils {

	private static volatile APIUtils objAPIUtils = null;
	public static String baseURL = Configuration.accessConfiguration().getRestAPIBaseURL();
	
	private APIUtils() {
	}

	PureRest prest = new PureRest();

	public static APIUtils accessAPIUtils() {
		if (null == objAPIUtils) {
			synchronized (APIUtils.class) {
				if (null == objAPIUtils) {
					objAPIUtils = new APIUtils();
				}
			}
		}
		return objAPIUtils;
	}
	
/******************************************************************************
 * Rest API for scheduling of files in Baton
 * 
 * ARUMENTNAME    --  VALUE
mediaFilePath	  :   String specifying the path of the file to be verified			
testPlan	        String specifying the name of the Test Plan			
testPlanVersionNum  (optional) Integer specifying the version number of the Test Plan. 0 specifies the current Test Plan			
priority	(optional) String specifying the task priority.
Valid values: 'Immediate' | 'Urgent' | 'High' | 'Normal' | 'Low'			
checkers	(optional) List specifying the index numbers of checkers which are used for verifying the file			
dynamicTestPlanParams	(optional) Json string specifying the dynamic parameters			
contentId	(optional) String specifying the content Id of each content being verified in Baton			
postQCfilter	(optional) Json string specifying post verification action			
miscData	(optional)			
isGrowing	(optional) Boolean True to schedule a media file for verification as soon as the file starts writing onto the disk/video server			
isProfile	(optional) Boolean True to specify that the Task needs to be scheduled to Profiling instead of Verification			
 * @throws IOException 
 * @throws JsonMappingException 
 * @throws JsonGenerationException 

 ******************************************************************************/
	
	
	
	public String verifyFile(HashMap<String, String> args) {
		String url = APIUtils.baseURL + "tasks";
		String encodedArgs = "";
		try {
			for (String key : args.keySet()) {
				if (encodedArgs.equals(""))
					encodedArgs = encodedArgs + key + "=" + args.get(key);
				else
					encodedArgs = encodedArgs + "&" + key + "=" + args.get(key);
			}
			System.out.println("ENCODED ARGS TO BE PASED TO THE FUNCTION " + encodedArgs);
		} catch (Exception e) {
			System.out.println("EXCEPTION IN CREATING ENCODED ARGS FOR VERIFYFILES" + e.getMessage() + e.getStackTrace());
		}
//		String Values = 
//		String response = Parser.getKeyValueFromJson(Values, "RESPONSE");
//		String taskid = Parser.getKeyValueFromJson(response, "taskId");
		return PureRest.accessPureRest().doPost(url, encodedArgs);
	}
//	public String verifyFile(JSONObject args) {
//		String sr = JSONValue.toJSONString(args);
//		String url = APIUtils.baseURL + "tasks";
//		String encodedArgs = "";
//		try {
//			for (String key : args.keySet()) {
//				if (encodedArgs.equals(""))
//					encodedArgs = encodedArgs + key + "=" + args.get(key);
//				else
//					encodedArgs= encodedArgs + "&" + key + "=" + args.get(key);
//			}
//			
//			System.out.println("ENCODED ARGS TO BE PASED TO THE FUNCTION " + encodedArgs);
//		} catch (Exception e) {
//			System.out.println("EXCEPTION IN CREATING ENCODED ARGS FOR VERIFYFILES" + e.getMessage() + e.getStackTrace());
//		}
//	
//		
////		String Values = 
////		String response = Parser.getKeyValueFromJson(Values, "RESPONSE");
////		String taskid = Parser.getKeyValueFromJson(response, "taskId");
//		return APIUtils.accessAPIUtils().getRestRequest().body(sr).when().post(url).asString();
//	}
	
	public String postWithArgs(String url, HashMap<String, String> args) {
		url = APIUtils.baseURL + url;
		String encodedArgs = "";
		try {
			for (String key : args.keySet()) {
				if (encodedArgs.equals(""))
					encodedArgs = encodedArgs + key + "=" + args.get(key);
				else
					encodedArgs = encodedArgs + "&" + key + "=" + args.get(key);
			}
			System.out.println("ENDODED ARGS TO BE PASED TO THE FUNCTION " + encodedArgs);
		} catch (Exception e) {
			System.out.println("EXCEPTION IN CREATING ENCODED ARGS FOR VERIFYFILES" + e.getMessage() + e.getStackTrace());
		}
		return PureRest.accessPureRest().doPost(url, encodedArgs);
	}
	
	
	
	
	
	public String cancelTaskInQueue(String taskid)
	{
		String url = APIUtils.baseURL + "tasks/"+taskid+"/cancel";

		return PureRest.accessPureRest().doPut(url);

	}

	
//	public String deleteFiles(HashMap<String, String> args) throws ClientProtocolException, IOException 
//	{
//		String url = APIUtils.baseURL + "tasks";
//		String encodedArgs = "";
//		try {
//			for (String key : args.keySet()) {
//				if (encodedArgs.equals(""))
//					encodedArgs = encodedArgs + key + "=" + args.get(key);
//				else
//					encodedArgs = encodedArgs + "&" + key + "=" + args.get(key);
//			}
//			System.out.println("ENDODED ARGS TO BE PASED TO THE FUNCTION " + encodedArgs);
//		} catch (Exception e) {
//			System.out.println("EXCEPTION IN CREATING ENCODED ARGS FOR VERIFYFILES" + e.getMessage() + e.getStackTrace());
//		}
//		return PureRest.accessPureRest().sendDelete(url, encodedArgs);
//	
//	}
	
	/********
	 * 
	 * @return The version string from which we can get the other version related details
	 * Sample: {"major": 7, "postRelease": "", "patch": 0, "preRelease": "", "build": "86845", "minor": 4}
	 */
	public String getBatonVersion()
	{
		String version = null;
//		String expected_build_no = "87279"; //to be read from file later using features.cfg TODO
		try {
			version = PureRest.accessPureRest().doGet("version");
		} catch (Exception e) {
			e.printStackTrace();
//			LogManager.accessLogManager().addreport("Exception Got In GetBatonInfo  " + e.getMessage(),false);			
		} 
		return version;
	}
	
	public String getBatonUptime()
	{
		String uptime = null;
		try{
			uptime = PureRest.accessPureRest().doGet("uptime");
		} catch (Exception e)
		{
			e.printStackTrace();
//			LogManager.accessLogManager().addreport("Exception Got In GetBatonUptime  " + e.getMessage(),false);		
		}
		return uptime;
	}
	
	public String  getBatonEdition()
	{
		String edition = null;
		try{
			edition = PureRest.accessPureRest().doGet("edition");
		} catch (Exception e)
		{
			e.printStackTrace();
//			LogManager.accessLogManager().addreport("Exception Got In GetBatonEdition  " + e.getMessage(),false);		
		}
		return edition;
	}

	public String getNumberofTasks() {
		
		String output = null;
		try{
			output = PureRest.accessPureRest().doGet("tasks/count");
			JSONObject obj = new JSONObject(output);
			String count = obj.get("count").toString();
//			String count = Parser.getKeyValueFromJson(output, "count");
			return count;
		} catch (Exception e)
		{
			e.printStackTrace();
//			LogManager.accessLogManager().addreport("Exception Got In Retreiving count  " + e.getMessage(),false);		
		}
		return output;
		
		
	}
	
	public void delay(int waitTime) {
		long endTime = System.currentTimeMillis() + (waitTime * 1000);
		while (System.currentTimeMillis() < endTime) {}
	}
	
	public RequestSpecification getRestRequest()
	{
		
		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		PreemptiveBasicAuthScheme authScheme = new PreemptiveBasicAuthScheme();
		authScheme.setUserName("admin");
		authScheme.setPassword("admin");
		RestAssured.authentication = authScheme;
		RequestSpecification httpRequest  = RestAssured.given();
		return httpRequest;
	}
	
	public RequestSpecification getRestRequest(String user,String Password)
	{
		
		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		PreemptiveBasicAuthScheme authScheme = new PreemptiveBasicAuthScheme();
		authScheme.setUserName(user);
		authScheme.setPassword(Password);
		RestAssured.authentication = authScheme;
		RequestSpecification httpRequest  = RestAssured.given();
		return httpRequest;
	}
	
	public String createNewToken(String user, String Password) {
		
		String url = APIUtils.baseURL + "token";
		Response response = RestAssured.given()
				.contentType(ContentType.URLENC)
				.body("username="+user+"&password="+Password+"")
				.when()
				.post(url);
		
		String res = response.getBody().asString();
		JSONObject obj = new JSONObject(res);
		return obj.get("access").toString();
//		return Parser.getKeyValueFromJson(res, "access");
		
	}
	
	public Response TokenCreate(String user, String Password) {
		
		String url = APIUtils.baseURL + "token";
		Response response = RestAssured.given()
				.contentType(ContentType.URLENC)
				.body("username="+user+"&password="+Password+"")
				.when()
				.post(url);	
		
		return response;
		
	}
	
	public RequestSpecification getRestRequestAuthorization(String user, String Password)
	{

		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		String token = null;
		token = createNewToken(user,Password);
		System.out.println(token);
		RequestSpecification requestSpecification = new RequestSpecBuilder().addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36").build();
		
//		RestAssured.requestSpecification = requestSpecification;
		
		RequestSpecification httpRequest  = RestAssured.given().spec(requestSpecification).header("Authorization", "Bearer " + token);
		
		
		
		return httpRequest;
	}
	
	
}
