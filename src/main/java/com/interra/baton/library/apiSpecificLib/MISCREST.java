package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.util.Base64;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONArray;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class MISCREST {

	private String urlToRead = null;
	private Browser objBrowser = null;
	XmlRpcClient AdminBaton = null;
	
	public MISCREST() {
		this.objBrowser = Browser.getBrowserInstance();
		this.AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	}

	//API to clear silk DB
	public String clearALLSilkDB(String token) {
	    TLM.accessTLM().addReport("[MISCREST] Calling clear SilkData API...", 1);
	    // Prepare request body
	    JSONObject Obj = new JSONObject();
	    Obj.put("clear_all", "on");
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/Baton/silk/cleardb/";

	    Response resp = RestCall.accessRestCall().doPost(this.urlToRead, Obj, TRM.BatonToken);
	    int responseCode = resp.getStatusCode();

	    if (responseCode == 200) {
	        return "DB is cleared successfully";
	    }
	    return "Failed to cleared DB : " + responseCode;
	}
	
	//get API call data 
	public Object getSilkData(String token) {
	    TLM.accessTLM().addReport("[MISCREST] Calling getSilkData API...", 1);
	    // Prepare request body
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/Baton/silk/requests/";
	    Response resp = RestCall.accessRestCall().doGet(this.urlToRead, TRM.BatonToken);
	    int responseCode = resp.getStatusCode();

	    if (responseCode == 200) {
	    	Object responseBody = resp.getBody().as(Object.class);
	        return responseBody;
	    }
	    return "Failed to get Data : " + responseCode;
	}

	public String getAPIToken(String token) {
		//get API call data 
	    TLM.accessTLM().addReport("[MISCREST] Calling fetch UI API token API...", 1);
	    // Prepare request body
	    JSONObject Obj = new JSONObject();
	    Obj.put("username", "admin");
	    Obj.put("valid_days", 7);
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/api_token";

	    Response responseBody = RestCall.accessRestCall().doPost(this.urlToRead, Obj, TRM.BatonToken);
	    String res = responseBody.getBody().asString();
	    if(res.contains("A valid API Token is already active for 'admin'.")) {
	    	responseBody = RestCall.accessRestCall().doGet(this.urlToRead, TRM.BatonToken);
		    
	    }
	    res = responseBody.getBody().asString();
		return ParseObject.getKeyValueFromJson(res,"token");
//		ArrayList<Object> tokenList = new ArrayList<>();
//		ParseObject.getJSONData(responseBody, "token", tokenList);
//		return (String) tokenList.get(0);
	}
	
	public String getRMLPath(String filePath, String token) {
		String new_path = null;
		String id = RestApiCaller.accessRestApiCaller().getIdOftask(filePath, null);
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(id);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		try {
			Vector<Object> params = new Vector<>();
			params.add(id);
			Object rmlData = AdminBaton.execute("Tasks.reportInRML", params);
			// cast if you know return type
			String rmlXml = (String) rmlData;
			// Path where you want to save it
			String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/PDFREPORT";
			File newFile = new File(FolderName);
			if (newFile.isDirectory()) {
				this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder already exist.", 1);
			} else {
				newFile.mkdir();
				this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is created.", 1);
			}
			/*******************************************************************************/
		
			File file = new File(filePath.toString());
			String fileName = file.getName();
			/** Store TestPlan on Specified Folder */
			String [] fileNameArr = fileName.split("\\.");
			new_path = FolderName + "/" +fileNameArr[0]+ ".rml"; 
			File rml_filename = new File(new_path);
			if (rml_filename.exists()) {
				rml_filename.delete();
			}
			Path outPath = Paths.get(new_path);   // change path/name as needed
			// Write string to file (overwrites if exists)
			Files.write(outPath, rmlXml.getBytes(StandardCharsets.UTF_8));
			System.out.println("RML saved to: " + outPath.toAbsolutePath());
		}
		catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		return new_path;
		
	}
	
	public Integer updatePDFReportSetting(String footerText, String company_name, String imagePath) {
		//get API call data 
	    TLM.accessTLM().addReport("[MISCREST] Calling update PDF Report Setting API...", 1);

	    String base64Image = null;

	    if (imagePath != null && !imagePath.trim().isEmpty()) {
	        // Only try reading if valid path
	        byte[] fileContent = null;
			try {
				fileContent = Files.readAllBytes(Paths.get(imagePath));
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
	        base64Image = Base64.getEncoder().encodeToString(fileContent);
	    } else {
	        // Path is empty → put default or skip
	        base64Image = "";
	    }
	    
	 // Prepare request body
	    JSONArray list1 = new JSONArray();

	    JSONObject outerJson = new JSONObject();
	    JSONObject innerJson = new JSONObject();

	    innerJson.put("pdf_footer", footerText);
	    innerJson.put("company_name", company_name);
	    innerJson.put("pdf_logo", base64Image);
//	    innerJson.put("pdf_logo_ext", "admin");

	    outerJson.put("name", "pdf");
	    outerJson.put("value", innerJson);
	    list1.put(outerJson);
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/system_setting";

	    Response responseBody = RestCall.accessRestCall().doPatch(this.urlToRead, list1, TRM.BatonToken);
	    System.out.println(responseBody.getStatusCode());
		return responseBody.getStatusCode();
	}

	public String updateMyPreferences(JSONObject objConfig) {
		
		TLM.accessTLM().addReport("[MISCREST] Calling updateMyPreferences API...", 1);
		JSONObject finalPayload = new JSONObject();
	    finalPayload.put("preferences", objConfig);
	    finalPayload.put("action", "edit");

	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users/preferences/actions";
	    Response resp = RestCall.accessRestCall().doPost(this.urlToRead, finalPayload, TRM.BatonToken);
	    int responseCode = resp.getStatusCode();
	    if (responseCode == 200) {
	        return "My Preferences are updated successfully.";
	    }
	    return "Failed to update My Preferences " + responseCode;
	}
	
	

}