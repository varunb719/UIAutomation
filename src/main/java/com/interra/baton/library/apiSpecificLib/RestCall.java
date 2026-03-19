package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import org.json.JSONArray;
import org.json.JSONObject;
import org.json.simple.JSONValue;

import com.interra.baton.DBManager_AutomationSuite.configuration.Configuration;
import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.sustainableLib.PureRest;
import com.opencsv.CSVWriter;

import io.restassured.RestAssured;
import io.restassured.builder.RequestSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import io.restassured.specification.RequestSpecification;

public class RestCall {
	
	private static volatile RestCall objRestCall = null;
	static CSVWriter writer = null;
	public static RestCall accessRestCall() {
		if (null == objRestCall) {
			synchronized (RestCall.class) {
				if (null == objRestCall) {
					objRestCall = new RestCall();
					try {
						writer = new CSVWriter(new FileWriter(System.getProperty("user.dir")+File.separator+"RESTCALLS.csv",true));
						// adding header to csv 
				        String[] header = { "URL", "Response Time(In milisecod)", "Response" }; 
				        writer.writeNext(header); 
					} catch (IOException e) {
						e.printStackTrace();
					}
				}
			}
		}
		return objRestCall;
	}

	public RequestSpecification getRestRequestAuthorization(String token) {
		RestAssured.baseURI = Configuration.accessConfiguration().getBaseURL();
		RequestSpecification requestSpecification = new RequestSpecBuilder()
				.addHeader("User-Agent",
						"Mozilla/5.0 (Windows NT 10.0; Win64; x64) AppleWebKit/537.36 (KHTML, like Gecko) Chrome/112.0.0.0 Safari/537.36")
				.build();
		RequestSpecification httpRequest = RestAssured.given().relaxedHTTPSValidation().spec(requestSpecification)
				.header("Authorization", "Bearer " + token);
		return httpRequest;
	}

	// For post related calls
	public Response doPost(String url, JSONObject jsonSchema, String token) {
		Response response = null;
		String jsonStr = null;
		if(token == null)
			token = TRM.BatonToken;
		try {
			jsonStr = JSONValue.toJSONString(jsonSchema);
			response = this.getRestRequestAuthorization(token)
					.contentType(ContentType.JSON).body(jsonStr).when().post(url);
			String line1[] = {url, String.valueOf(response.getTime()), response.asString()};
			//Writing data to the csv file
		    writer.writeNext(line1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception  = " + e.getMessage(), 1, "EX", 0, 1);
			e.printStackTrace();
		}
		return response;
	}
	
	// For import post related calls
	public Response doPost_UsingMultipart(String url, JSONObject json, ArrayList<String> tpList, String token) {
		Response response = null;
		 // Create a RestAssured request
//		if(token == null)
		token = TRM.BatonToken;
        RequestSpecification request = this.getRestRequestAuthorization(token)
				.contentType(ContentType.MULTIPART)
				.formParam("source", json.get("source").toString())
				.formParam("overwrite_files", json.get("overwrite_files").toString());
		try {
			for (String filePath : tpList) {
	            File file = new File(filePath);
	            if (file.exists() && file.isFile()) {
	                request.multiPart("uploaded_files", file);
	            } else {
	                System.err.println("File not found: " + filePath);
	            }
	        }
			response = request.when().post(url);
			String line1[] = {url, String.valueOf(response.getTime()), response.asString()};
			//Writing data to the csv file
		    writer.writeNext(line1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception  = " + e.getMessage(), 1, "EX", 0, 1);
			e.printStackTrace();
		}
		return response;
	}
	
	
	public Response doPost_UsingMultipartGeneric(String url, JSONObject json, String token) {

	    Response response = null;
	    if (token == null) token = TRM.BatonToken;

	    RequestSpecification request = this.getRestRequestAuthorization(token)
	            .contentType(ContentType.MULTIPART);

	    try {
	        // -------------------------------
	        // 1. Extract file paths from JSON
	        // -------------------------------
	        List<String> filesToAttach = new ArrayList<>();

	        if (json.has("uploaded_files")) {
	            Object fileObj = json.get("uploaded_files");

	            if (fileObj instanceof JSONArray) {
	                JSONArray arr = (JSONArray) fileObj;
	                for (int i = 0; i < arr.length(); i++) {
	                    filesToAttach.add(arr.getString(i));
	                }
	            } else {
	                filesToAttach.add(fileObj.toString());
	            }

	            // remove from JSON so it doesn't get added as a formParam
	            json.remove("uploaded_files");
	        }if (json.has("file")) {
                request.multiPart("file", (File) json.get("file"));
            } 

	        // -------------------------------------------
	        // 2. Add remaining JSON keys as form parameters
	        // -------------------------------------------
	        for (String key : json.keySet()) {
	        	if(key.equals("file"))
	        		continue;
	        		
	            Object val = json.get(key);

	            if (val instanceof JSONArray) {
	                JSONArray arr = (JSONArray) val;
	                for (int i = 0; i < arr.length(); i++) {
	                    request.formParam(key, String.valueOf(arr.get(i)));
	                }
	            } else if (val instanceof JSONObject) {
	                request.formParam(key, ((JSONObject) val).toString());
	            } else {
	                request.formParam(key, String.valueOf(val));
	            }
	        }

	        // -------------------------
	        // 3. Attach the files
	        // -------------------------
	        for (String path : filesToAttach) {
	            File file = new File(path);

	            if (file.exists()) {
	                request.multiPart("uploaded_files", file);
	            } else {
	                System.err.println("File not found: " + path);
	                TLM.accessTLM().addReport("File not found: " + path, 1, "EX", 0, 1);
	            }
	        }

	        // -------------------------
	        // 4. Execute POST
	        // -------------------------
	        response = request.when().post(url);

	        String line1[] = {url, String.valueOf(response.getTime()), response.asString()};
	        writer.writeNext(line1);

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception = " + e.getMessage(), 1, "EX", 0, 1);
	        e.printStackTrace();
	    }

	    return response;
	}

	

	// For fetching data related calls
	public Response doGet(String url, String token) {
		Response resp = null;
		if(token == null)
			token = TRM.BatonToken;
		try {
			resp = this.getRestRequestAuthorization(token).contentType(ContentType.JSON).when()
					.get(url);
			String line1[] = {url, String.valueOf(resp.getTime()), resp.asString()};
			//Writing data to the csv file
		    writer.writeNext(line1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception  = " + e.getMessage(), 1, "EX", 0, 1);
		}
		return resp;
	}

	// For delete related calls
	public Response doDelete(String url, String token) {
		Response resp = null;
		if(token == null)
			token = TRM.BatonToken;
		try {
			resp = PureRest.accessPureRest().getRestRequestAuthorization(token).contentType(ContentType.JSON).when()
					.delete(url);
			String line1[] = {url, String.valueOf(resp.getTime()), resp.asString()};
			//Writing data to the csv file
		    writer.writeNext(line1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception  = " + e.getMessage(), 1, "EX", 0, 1);
		}
		return resp;
	}

	// For delete related calls
	public Response doDelete(String url, JSONObject jsonSchema, String token) {
		Response resp = null;
		if(token == null)
			token = TRM.BatonToken;
		String jsonStr = JSONValue.toJSONString(jsonSchema);
		try {
			resp = PureRest.accessPureRest().getRestRequestAuthorization(token)
					.contentType(io.restassured.http.ContentType.JSON).body(jsonStr).when().delete(url);
			String line1[] = {url, String.valueOf(resp.getTime()), resp.asString()};
			//Writing data to the csv file
		    writer.writeNext(line1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception  = " + e.getMessage(), 1, "EX", 0, 1);
		}
		return resp;
	}

	// For patch related calls
	public Response doPatch(String url, JSONObject jsonSchema, String token) {
		Response response = null;
		if(token == null)
			token = TRM.BatonToken;
		String jsonStr = null;
		try {
			jsonStr = JSONValue.toJSONString(jsonSchema);

			response = PureRest.accessPureRest().getRestRequestAuthorization(token)
					.contentType(io.restassured.http.ContentType.JSON).body(jsonStr).when().patch(url);
			String line1[] = {url, String.valueOf(response.getTime()), response.asString()};
			//Writing data to the csv file
		    writer.writeNext(line1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Exception  = " + e.getMessage(), 1, "EX", 0, 1);
		}
		return response;
	}
	
	public Response doPatch(String url, JSONArray jsonArray, String token) {
        Response response = null;
        if (token == null) {
            token = TRM.BatonToken;
        }
        String jsonStr = null;
        try {
            // Convert the JSONArray to a String before sending in the request body
            jsonStr = jsonArray.toString(); // Now it’s a string representation of a JSON array

            response = PureRest.accessPureRest().getRestRequestAuthorization(token)
                    .contentType(io.restassured.http.ContentType.JSON).body(jsonStr).when().patch(url);

            // Log the response details (for debugging)
            String[] line1 = {url, String.valueOf(response.getTime()), response.asString()};
            writer.writeNext(line1); // Assuming 'writer' is defined elsewhere

        } catch (Exception e) {
            TLM.accessTLM().addReport("Exception = " + e.getMessage(), 1, "EX", 0, 1);
        }
        return response;
    }
	
	
	// For PUT related calls
	public Response doPut(String url, JSONObject jsonSchema, String token) {
	    Response response = null;
	    if (token == null)
	        token = TRM.BatonToken;

	    String jsonStr = null;

	    try {
	        jsonStr = JSONValue.toJSONString(jsonSchema);
	        response = this.getRestRequestAuthorization(token)
	                .contentType(ContentType.JSON)
	                .body(jsonStr)
	                .when()
	                .put(url);

	        String[] line1 = { url, String.valueOf(response.getTime()), response.asString() };
	        writer.writeNext(line1); // log into CSV

	    } catch (Exception e) {
	        TLM.accessTLM().addReport("Exception = " + e.getMessage(), 1, "EX", 0, 1);
	        e.printStackTrace();
	    }
	    return response;
	}

	
	
}