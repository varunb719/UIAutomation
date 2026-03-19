package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class ProfileREST {

	private String urlToRead = null;
	private Browser objBrowser = null;
	XmlRpcClient AdminBaton = null;

	public ProfileREST() {
		this.objBrowser = Browser.getBrowserInstance();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	}

	/**
	 * @Parameters : ParamExtractor if we are not providing then send "" returns complete object
	 */
	public Object getListOfAllProfile(String ParamExtractor, String token) {
		TLM.accessTLM().addReport("[ProfileREST] Calling getListOfAllProfile api...", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/profiles";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, "id", idList);
		return idList;
	}

	public Response CreateProfiles(String mediaFilePath, String token) {
		TLM.accessTLM().addReport("[ProfileREST] Calling CreateProfiles api...", 1);
		String url = this.objBrowser.getBrowserURL() + "/api/v1/profiles";
		JSONObject mediaMap = new JSONObject();
		Response response = null;
		mediaMap.put("media_file", mediaFilePath);
		response = RestCall.accessRestCall().doPost(url, mediaMap, token);
		System.out.println(response.getBody().asString());
		return response;
	}

	public String deleteProfiles(String token) {
		TLM.accessTLM().addReport("[ProfileREST] Calling deleteProfiles api...", 1);
		Object profileListID = this.getListOfAllProfile("id", token);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("ids", profileListID);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/profiles";
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, mediaMap, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Profile deleted successfully.";
		}
		return returnMsg;
	}

	public String getIDOfProfile(String mediaFilePath, String token) {
		TLM.accessTLM().addReport("[ProfileREST] Calling getIDOfProfile api...", 1);
//		Object resp = this.getListOfAllProfile("", token);
//		HashMap<Object, Object> DataMap = new HashMap<>();
//		ParseObject.getJSONMap(resp, "media_file", "id", DataMap);
//		return (String) DataMap.get(mediaFilePath);
		
		
		  TLM.accessTLM().addReport("[ TasksREST ] Calling getIdOftask API...", 1);

		    Object resp = this.getListOfAllProfile("", token);
		    if (resp == null) {
		        TLM.accessTLM().addReport("[ TasksREST ] Failed to retrieve task list.", 0);
		        return null;
		    }

		    HashMap<Object, Object> rawMap = new HashMap<>();
		    HashMap<String, Object> fileNameOnlyMap = new HashMap<>();

		    // Parse JSON into rawMap: full media_file path => task ID
		    ParseObject.getJSONMap(resp, "media_file", "id", rawMap);

		    for (Map.Entry<Object, Object> entry : rawMap.entrySet()) {
		        String fullPath = String.valueOf(entry.getKey()).trim();

		        // Normalize path: replace backslashes with forward slashes
		        String normalizedPath = fullPath.replace("\\", "/");

		        // Extract file name
		        String fileName = normalizedPath.substring(normalizedPath.lastIndexOf("/") + 1).trim();

		        // Store in map with lowercase key for case-insensitive match
		        fileNameOnlyMap.put(fileName.toLowerCase(), entry.getValue());
		    }

		    // Normalize input
		    String normalizedInput = mediaFilePath.trim().replace("\\", "/");

		    // Step 1: Try exact match with full path (as-is)
		    if (rawMap.containsKey(mediaFilePath)) {
		        return String.valueOf(rawMap.get(mediaFilePath));
		    }

		    // Step 2: Try normalized full path match
		    if (rawMap.containsKey(normalizedInput)) {
		        return String.valueOf(rawMap.get(normalizedInput));
		    }

		    // Step 3: Try file-name-only match (case-insensitive)
		    String justFileName = normalizedInput.substring(normalizedInput.lastIndexOf("/") + 1).toLowerCase();
		    if (fileNameOnlyMap.containsKey(justFileName)) {
		        return String.valueOf(fileNameOnlyMap.get(justFileName));
		    }

		    // Not found
		    TLM.accessTLM().addReport("[ TasksREST ] Task ID not found for file: " + mediaFilePath, 0);
		    return null;
	}

	
	public Object GetDataOfPerticularProfile(String medaFilePath, String token) {
		TLM.accessTLM().addReport("[ProfileREST] Calling getIDOfProfile api...", 1);
		String id = this.getIDOfProfile(medaFilePath, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/profiles/" + id;
		Response resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		return resp.getBody().as(Object.class);
	}

	public String deletePerticularProfile(String medaFilePath , String token) {
		String returnMsg = null;
		String id = this.getIDOfProfile(medaFilePath, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/profiles/" + id;
		Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
//		System.out.println(resp.getBody().as(Object.class));
	
		String responseBody = "";
		   		if (resp.getStatusCode() == 204) {
			returnMsg = "Profile deleted successfully.";
		}
		return returnMsg;
	}
	
	
	/* This API will dump report of provided type of given media file path
	mediaFilePath : path of file
 	type : XML, XLS, PDF
 	return : target\classes\XMLREPORT 
/* EX: 	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XML");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
		RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
 * */
public void getProfiledFileReportOfGivenFile(String mediaFilePath, String type, String token) {
	Object TaskReport = null;
	String taskId = this.getIDOfProfile(mediaFilePath, token);
	Vector verifyFileParams = new Vector();
	verifyFileParams.addElement(taskId);
	String ext = "";
	try {
		if(type.toUpperCase().equals("PDF")) {
			ext = "pdf";
			TaskReport = AdminBaton.execute("Tasks.reportInPDF", verifyFileParams);
		}
		if(type.toUpperCase().equals("XML")) {
			ext = "xml";
			TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
		}
		if(type.toUpperCase().equals("XLS")) {
			ext = "xls";
			TaskReport = AdminBaton.execute("Tasks.reportInExcel", verifyFileParams);
		}
		if(type.equalsIgnoreCase("JSON")) {
		    ext = "json";
		    TaskReport = AdminBaton.execute("Tasks.reportInJSON", verifyFileParams);
		}
		if(type.equalsIgnoreCase("BVR")) {
		    ext = "bvr";
		    TaskReport = AdminBaton.execute("Tasks.reportInBVR", verifyFileParams);
		}
	} catch (XmlRpcException | IOException e) {
		e.printStackTrace();
	}
	/** Confirm Folder */
	String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/XMLREPORT";
	File newFile = new File(FolderName);
	if (newFile.isDirectory()) {
		this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder already exist.", 1);
	} else {
		newFile.mkdir();
		this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Folder is created.", 1);
	}
	/*******************************************************************************/
	File file = new File(mediaFilePath);
	String fileName = file.getName();
	/** Store TestPlan on Specified Folder */
	String first_filename = FolderName + "/" + fileName + "."+ext;
	File File = new File(first_filename);
	if (File.exists()) {
		File.delete();
	}
	Writer writer;
	try {
		writer = new FileWriter(first_filename);
		if(type.toUpperCase().equals("PDF") || type.toUpperCase().equals("XLS")) {
			// Decode base64
            byte[] pdfBytes = Base64.getDecoder().decode(TaskReport.toString());
            // Write to file
            try (FileOutputStream fos = new FileOutputStream(first_filename)) {
                fos.write(pdfBytes);
            }
		}
		if(type.toUpperCase().equals("XML") || type.toUpperCase().equals("JSON") || type.toUpperCase().equals("BVR")) {
		    writer.write(TaskReport.toString());
		}
		writer.close();
	} catch (IOException e1) {
		System.out.println(e1.getMessage());
	}
} 
	
	
}