package com.interra.baton.library.apiSpecificLib;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.zip.ZipEntry;
import java.util.zip.ZipInputStream;

import org.codehaus.jackson.JsonNode;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.JSONArray;
import org.json.JSONObject;

import com.google.api.client.json.webtoken.JsonWebSignature.Parser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSchemaLib.SmartFolder_RestAPI_Schemas;
import com.interra.baton.library.apiSchemaLib.TestPlan_RestAPI_Schema;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class TestplanREST {

	private String urlToRead = null;
	private Browser objBrowser = null;

	public TestplanREST() {
		this.objBrowser = Browser.getBrowserInstance();
	}

	
	/**
	 * @Parameters : ParamExtractor if we are not providing then send "" returns complete object
	 */
	public Object getListOfAllTestplan (String ParamExtractor, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling getListOfAllTestplan api....", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, ParamExtractor, idList);
		return idList;
	}
	
	public String getIdOfGivenTestplan(String tesplanName, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling getIdOfGivenTestplan api....", 1);
		HashMap<Object, Object> dataMap = new HashMap<>();
		Object responseBody = this.getListOfAllTestplan("", token);
		ParseObject.getJSONMap(responseBody, "name", "id", dataMap);
		return (String)dataMap.get(tesplanName);
	}
////	
	public String createTestplanFromScratch(TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription,
			TreeMap<String, ArrayList<String>> ElementeryFormats, int Confirmationflag){
		JsonNode allFormatsJson = getAllFormatsOTestplan();
	    Map<String, List<String>> extractFormatDetails = null;
		try {
			extractFormatDetails = ParseObject.extractFormatDetails(allFormatsJson);
		} catch (Exception e) {
			e.printStackTrace();
		}

		System.out.println("Formats with empty essences: " + extractFormatDetails);
	    		
		ArrayList<String> commonList = new ArrayList<>();
		if (ElementeryFormats.containsKey("Elementary Audio Formats")) {
	        ArrayList<String> audioList = ElementeryFormats.get("Elementary Audio Formats");
	        List<String> extractedAudio = extractFormatDetails.get("audioFormats");
	        if (extractedAudio != null) {
	            audioList.addAll(extractedAudio);
	            commonList.addAll(extractedAudio);
		        
	        }
	    }

	    if (ElementeryFormats.containsKey("Elementary Image Formats")) {
	        ArrayList<String> imageList = ElementeryFormats.get("Elementary Image Formats");
	        List<String> extractedImage = extractFormatDetails.get("imageFormats");
	        if (extractedImage != null) {
	            imageList.addAll(extractedImage);

	    	    commonList.addAll(extractedImage);
	        }
	    }

	    if (ElementeryFormats.containsKey("Elementary Text Formats")) {
	        ArrayList<String> textList = ElementeryFormats.get("Elementary Text Formats");
	        List<String> extractedText = extractFormatDetails.get("textFormats");
	        if (extractedText != null) {
	            textList.addAll(extractedText);

	    	    commonList.addAll(extractedText);
	        }
	    }
	    if (ElementeryFormats.containsKey("Elementary Video Formats")) {
	        ArrayList<String> VideoList = ElementeryFormats.get("Elementary Video Formats");
	        List<String> extractedVideo = extractFormatDetails.get("videoFormats");
	        if (extractedVideo != null) {
	        	VideoList.addAll(extractedVideo);

	    	    commonList.addAll(extractedVideo);
	        }
	    }
	    
//	    if (ElementeryFormats.containsKey("Containers")) {
//	        ArrayList<String> ContainersList = ElementeryFormats.get("Containers");
//	        List<String> extractedContainers = extractFormatDetails.get("containerFormats");
//	        if (extractedContainers != null) {
//	        	ContainersList.addAll(extractedContainers);
//
//	    	    commonList.addAll(extractedContainers);
//	        }
//	    }
	    
	    if (extractFormatDetails != null) {
	        List<String> extractedContainers = extractFormatDetails.get("containerFormats");
	        if (extractedContainers != null) {
	            for (String c : extractedContainers) {
	                if (!commonList.contains(c)) {
	                    commonList.add(c);
	                }
	            }
	        }
	    }

//		JSONObject TestPlanActualSchema = null;
//		TestPlanActualSchema = TestPlan_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().CreateTPScratch();
//	    System.out.println(commonList);
//	    
//	    TreeMap<String, String> descriptionMap = WorkflowstageAndDescription.get("Description");
//	    TreeMap<String, String> workflowMap = WorkflowstageAndDescription.get("Workflowstage");
//	    TestPlanActualSchema.put("name", descriptionMap.get("Name:") );
//	    TestPlanActualSchema.put("summary", descriptionMap.get("Summary:") );
//	    TestPlanActualSchema.put("level", workflowMap.get("Test Plan Level:") );
//	    TestPlanActualSchema.put("description", descriptionMap.get("Description:") );
//	    TestPlanActualSchema.put("workflowStage", workflowMap.get("Select Workflow Stage:") );
//	    TestPlanActualSchema.put("vqLevel", workflowMap.get("Select Video Quality Level") );
//	    TestPlanActualSchema.put("aqLevel", workflowMap.get("Select Audio Quality Level") );
//	    TestPlanActualSchema.put("formats", commonList);
	    
	    JSONObject TestPlanActualSchema = TestPlan_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().CreateTPScratch();

	    System.out.println(commonList);

	    TreeMap<String, String> descriptionMap = WorkflowstageAndDescription.get("Description");
	    TreeMap<String, String> workflowMap = WorkflowstageAndDescription.get("Workflowstage");

	    // Overwrite only if non-null, else retain schema default
	    if (descriptionMap.get("Name:") != null)
	        TestPlanActualSchema.put("name", descriptionMap.get("Name:"));

	    if (descriptionMap.get("Summary:") != null)
	        TestPlanActualSchema.put("summary", descriptionMap.get("Summary:"));

	    if (workflowMap.get("Test Plan Level:") != null) {
	        TestPlanActualSchema.put("level", workflowMap.get("Test Plan Level:"));
	        if(workflowMap.get("Test Plan Level:").contains("0 (Only Eyeball)")) {
	        	 TestPlanActualSchema.put("level", "-1 (Only Eyeball)");
	  	       
	        }
	        
	    }

	    if (descriptionMap.get("Description:") != null)
	        TestPlanActualSchema.put("description", descriptionMap.get("Description:"));

	    if (workflowMap.get("Select Workflow Stage") != null)
	        TestPlanActualSchema.put("workflowStage", workflowMap.get("Select Workflow Stage"));

	    
	    if (workflowMap.get("Select Video Quality Level") != null) {
	        String vqLabel = workflowMap.get("Select Video Quality Level");
	        String vqValue = null;

	        switch (vqLabel) {
	            case "Low Quality": vqValue = "videoLow"; break;
	            case "Medium Quality": vqValue = "videoMedium"; break;
	            case "High Quality": vqValue = "videoHigh"; break;
	        }

	        if (vqValue != null) {
	            TestPlanActualSchema.put("vqLevel", vqValue);
	        }
	    }

	    // Map UI label → REST value for Audio Quality
	    if (workflowMap.get("Select Audio Quality Level") != null) {
	        String aqLabel = workflowMap.get("Select Audio Quality Level");
	        String aqValue = null;

	        switch (aqLabel) {
	            case "Low Quality": aqValue = "audioLow"; break;
	            case "Medium Quality": aqValue = "audioMedium"; break;
	            case "High Quality": aqValue = "audioHigh"; break;
	        }

	        if (aqValue != null) {
	            TestPlanActualSchema.put("aqLevel", aqValue);
	        }
	    }

	   
	    TestPlanActualSchema.put("formats", commonList);

	       
//	    JSONObject essenceMapJson = new JSONObject();
//
//	    for (JsonNode section : allFormatsJson.get("allFormats")) {
//	        if (!section.get("type").asText().equals("Containers")) continue;
//
//	        for (JsonNode format : section.get("formats")) {
//	            String containerName = format.get("name").asText();
//	            if (!commonList.contains(containerName)) continue;
//
//	            JsonNode essences = format.get("essences");
//	            if (essences == null || !essences.isArray()) continue;
//
//	            for (JsonNode essenceGroup : essences) {
//	                for (JsonNode essence : essenceGroup) {
//	                    String essenceName = essence.get("name").asText();
//	                    // Avoid duplicate entries
//	                    if (!essenceMapJson.has(essenceName)) {
//	                        essenceMapJson.put(essenceName, new JSONObject());
//	                    }
//	                }
//	            }
//	        }
//	    }
	    
	    
	    JSONObject essenceMapJson = new JSONObject();
//
//	    for (JsonNode section : allFormatsJson.get("allFormats")) {
//	        if (!section.get("type").asText().equals("Containers")) continue;
//
//	        for (JsonNode format : section.get("formats")) {
//	            String containerName = format.get("name").asText();
//	            if (!commonList.contains(containerName)) continue;
//
//	            JsonNode essences = format.get("essences");
//	           // if (essences == null || !essences.isArray()) continue;
//
//	            // Create a list to hold essence names for this container
//	            List<String> essenceList = new ArrayList<>();
//
//	            for (JsonNode essenceGroup : essences) {
//	                for (JsonNode essence : essenceGroup) {
//	                    String essenceName = essence.get("name").asText();
//	                    if (!essenceList.contains(essenceName)) {
//	                        essenceList.add(essenceName);
//	                    }
//	                }
//	            }
//
//	            essenceMapJson.put(containerName, new JSONArray(essenceList));
//	        }
//	    }
//
//	    TestPlanActualSchema.put("essence_map", essenceMapJson);
	    

	    
//		 // 1. Initialize all formats (commonList) with empty arrays
//		    for (String fmt : commonList) {
//		        essenceMapJson.put(fmt, new JSONArray());
//		    }
//
//		    // 2. Fill containers with their essences
//		    for (JsonNode section : allFormatsJson.get("allFormats")) {
//		        if (!"Containers".equals(section.get("type").asText())) continue;
//
//		        for (JsonNode format : section.get("formats")) {
//		            String containerName = format.get("name").asText();
//		            if (!commonList.contains(containerName)) continue;
//
//		            List<String> essenceList = new ArrayList<>();
//		            JsonNode essences = format.get("essences");
//		            if (essences != null && essences.isArray()) {
//		                for (JsonNode essenceGroup : essences) {
//		                    for (JsonNode essence : essenceGroup) {
//		                        String essenceName = essence.get("name").asText();
//		                        if (!essenceList.contains(essenceName)) {
//		                            essenceList.add(essenceName);
//		                        }
//		                    }
//		                }
//		            }
//
//		            // replace [] with actual list of essences
//		            essenceMapJson.put(containerName, new JSONArray(essenceList));
//		        }
//		    }

	    
	   

	 // 1) Initialize all formats (from commonList) with empty arrays so elementary formats have []
	 for (String fmt : commonList) {
	     essenceMapJson.put(fmt, new JSONArray());
	 }

	 // 2) Iterate Containers section in API and fill essences for containers that are present in commonList
	 JsonNode allFormatsNode = allFormatsJson.get("allFormats");
	 if (allFormatsNode != null && allFormatsNode.isArray()) {
	     for (JsonNode section : allFormatsNode) {
	         if (section == null || !section.has("type")) continue;
	         if (!"Containers".equals(section.get("type").asText())) continue;

	         JsonNode formatsNode = section.get("formats");
	         if (formatsNode == null || !formatsNode.isArray()) continue;

	         for (JsonNode formatNode : formatsNode) {
	             if (formatNode == null || !formatNode.has("name")) continue;
	             String containerName = formatNode.get("name").asText();

	             // only populate containers that caller placed into commonList (so we don't add unexpected containers)
	             if (!commonList.contains(containerName)) continue;

	             List<String> essenceList = new ArrayList<>();
	             JsonNode essencesNode = formatNode.get("essences");

	             // essences is expected to be array of groups (may be empty)
	             if (essencesNode != null && essencesNode.isArray()) {
	                 for (JsonNode essenceGroup : essencesNode) {
	                     if (essenceGroup == null || !essenceGroup.isArray()) continue;
	                     for (JsonNode essence : essenceGroup) {
	                         if (essence != null && essence.has("name")) {
	                             String ename = essence.get("name").asText();
	                             if (!essenceList.contains(ename)) { 
	                                 essenceList.add(ename);
	                             }
	                         }
	                     }
	                 }
	             }

	             // replace the default empty array with actual essences (may still be empty for VAST)
	             essenceMapJson.put(containerName, new JSONArray(essenceList));
	         }
	     }
	 }

	 // 3) attach to schema
	 TestPlanActualSchema.put("essence_map", essenceMapJson);
		    


	    System.out.println(TestPlanActualSchema);
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans";
	    Response resp = RestCall.accessRestCall().doPost(this.urlToRead, TestPlanActualSchema, null);

	    String returnMsg = "Testplan creation " + (resp.getStatusCode() == 201 ? "successful" : "failed");
	    return returnMsg;
	    
	    // Use the formats as needed here
	    
	}
	
	


	public String createTestplanFromUsingBuilt_inTemplate(String type, HashMap<String, String> testplanMap, String token){
		return null;
	}
	
	public String generateProfiledTestPlan(ArrayList<String> list, String testPlanName){
		JSONObject ProfiledTestPlanActualSchema = null;
		ProfiledTestPlanActualSchema = TestPlan_RestAPI_Schema.accessTestPlan_RestAPI_Schemas().CreateTPUsingProfile();
		ProfiledTestPlanActualSchema.put("name", testPlanName);
		ArrayList<String> ProfileIds = new ArrayList();
		for (String profileStream : list) {
			ProfileIds.addAll(Profiler.accessProfiler().getIdsByFileName(profileStream, null));
		}

		ProfiledTestPlanActualSchema.put("profile_ids", ProfileIds);
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans";
	    Response resp = RestCall.accessRestCall().doPost(this.urlToRead, ProfiledTestPlanActualSchema, null);

	    String returnMsg = "Testplan creation " + (resp.getStatusCode() == 201 ? "successful" : "failed");
	    return returnMsg;		
		
		
		
	}
	
	public String ImporTestplan(ArrayList<String> tpList, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling ImporTestplan api....", 1);
		JSONObject jsonObject = new JSONObject();
//		if(tpList.get(0) != null && tpList.get(0).contains(".zip")){
//			jsonObject.put("source", "zip");
//		}else{
			jsonObject.put("source", "xml");
		//}
		jsonObject.put("uploaded_files", tpList);
		jsonObject.put("overwrite_files", "true");
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans";
		resp = RestCall.accessRestCall().doPost_UsingMultipart(this.urlToRead, jsonObject, tpList, token);
		
		if(resp.getStatusCode() == 201)
			return "Testplan/Testplans imported successfully";
		System.out.println(resp.getBody().asString());
		return resp.getBody().asString();
	}
	
	public Integer getjsonOfTestplan(String name, String downloadPath, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling getjsonOfTestplan api....", 1);
		downloadPath = downloadPath+ File.separator + name+".json";
		Response response = null;
		String id = getIdOfGivenTestplan(name, token);
		System.out.println(id); 
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/"+id+"?filetype=json";
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		if (response.statusCode() == 200) {
            // Write the response body (PDF content) to the local file
            response.getBody().asByteArray();  // Get PDF content as a byte array
            // Write byte array to file
            try {
                File file = new File(downloadPath);
                file.getParentFile().mkdirs();  // Create directories if they don't exist
                file.createNewFile();
                response.getBody().asByteArray();  // Save the file content
                Files.write(file.toPath(), response.getBody().asByteArray());
                System.out.println("JSON downloaded successfully: " + downloadPath);
            } catch (IOException e) {
                System.err.println("Error saving the JSON file: " + e.getMessage());
            }
        } else {
        	TLM.accessTLM().addReport("Failed to download JSON. HTTP Response Code: "+String.valueOf(response.statusCode()), 1, "EQ", 0, 1);
        }
		return response.statusCode();
	}
	
	public Integer getxmlOfTestplan(String name, String downloadPath, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling getxmlOfTestplan api....", 1);
		downloadPath = downloadPath+ File.separator + name+".xml";
		Response response = null;
		String id = getIdOfGivenTestplan(name, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/"+id+"?filetype=xml";
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		if (response.statusCode() == 200) {
            // Write the response body (PDF content) to the local file
            response.getBody().asByteArray();  // Get PDF content as a byte array
            // Write byte array to file
            try {
                File file = new File(downloadPath);
                file.getParentFile().mkdirs();  // Create directories if they don't exist
                file.createNewFile();
                response.getBody().asByteArray();  // Save the file content
                Files.write(file.toPath(), response.getBody().asByteArray());
                System.out.println("XML downloaded successfully: " + downloadPath);
            } catch (IOException e) {
            	TLM.accessTLM().addReport("Error saving the XML file: ", 1, "EQ", 0, 1);
            }
        } else {
            TLM.accessTLM().addReport("Failed to download XML. HTTP Response Code: "+String.valueOf(response.statusCode()), 1, "EQ", 0, 1);
        }
		return response.statusCode();
	}
	
	public Integer getpdfOfTestplan(String name, String downloadPath, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling getpdfOfTestplan api....", 1);
		downloadPath = downloadPath+ File.separator + name+".pdf";
		Response response = null;
		String id = getIdOfGivenTestplan(name, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/"+id+"?filetype=pdf";
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		
		 // Check if the response code is 200 (OK)
        if (response.statusCode() == 200) {
            // Write the response body (PDF content) to the local file
            response.getBody().asByteArray();  // Get PDF content as a byte array
            // Write byte array to file
            try {
                File file = new File(downloadPath);
                file.getParentFile().mkdirs();  // Create directories if they don't exist
                file.createNewFile();
                response.getBody().asByteArray();  // Save the file content
                Files.write(file.toPath(), response.getBody().asByteArray());
                System.out.println("PDF downloaded successfully: " + downloadPath);
            } catch (IOException e) {
            	TLM.accessTLM().addReport("Error saving the PDF file: " + e.getMessage(), 1);
            }
        } else {
        	TLM.accessTLM().addReport("Failed to download PDF. HTTP Response Code: "+String.valueOf(response.statusCode()), 1, "EQ", 0, 1);
        }
        return response.statusCode();
	}
	
	public String deletePerticularTestplan(String tesplanName, String token) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling deletePerticularTestplan api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id;
		Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Testplan deleted successfully.";
		}
		return returnMsg;
	}
	
	public String deleteAllTestplan(String token){
		//Get All testplan
		boolean returnval = false;
		HashMap<Object,Object> tpMap = new HashMap<>();
		Object mapObject = RestApiCaller.accessRestApiCaller().getListOfAllTestplan("", token);
		ParseObject.getJSONMap(mapObject, "name", "id", tpMap);
		if(tpMap.keySet().size()>0){
			for (Object tpName : tpMap.keySet()){
				this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + tpMap.get(tpName).toString();
				Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
				if (resp.getStatusCode() == 204) {
					returnval = true;
					TLM.accessTLM().addReport("Testplan delete successfully : "+(String)tpName, 1, "EQ", 1, 1);
				}
				else{
					TLM.accessTLM().addReport("Unable to delete testplan : "+(String)tpName, 1, "EQ", 0, 1);
				}
			}
		}
		else{
			TLM.accessTLM().addReport("No testplan availble to delete. " , 1); 
		}
		return "All testplans deleted successfully";
	}
	
	public String performActionOfSelectedTestplan(String tesplanName, String actionName, String token ){
		TLM.accessTLM().addReport("[ TestplanREST ] calling performActionOfSelectedTestplan api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id + File.separator+"actions";
		JSONObject jsonObject = new JSONObject();
		if(actionName.equals("Enable log for all Auto QC features")){
			jsonObject.put("action", "enable_logging_all_features");
			returnMsg = "All feature log enabled successfully.";
		}else if(actionName.equals("Disable log for all Auto QC features")){
			jsonObject.put("action", "disable_logging_all_features");
			returnMsg = "All feature log disabled successfully.";
		}else if(actionName.equals("Enable check for all Auto QC features")){
			jsonObject.put("action", "enable_checking_all_features");
			returnMsg = "All feature check enabled successfully.";
		}else if(actionName.equals("Disable check for all Auto QC features")){
			jsonObject.put("action", "disable_checking_all_features");
			returnMsg = "All feature check disabled successfully.";
		}
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject, token);
		if(resp.getStatusCode() == 201)
			return returnMsg;
		return returnMsg;
	}
	
	
	public void performActionOnMultipleTestplan(ArrayList<String> tp_ids, String actionName ){
	    TLM.accessTLM().addReport("[ TestplanREST ] calling performActionOnMultipleTestplan api....", 1);

	    JSONObject jsonObject = new JSONObject();
	    jsonObject.put("action", actionName);
	    jsonObject.put("tp_ids", tp_ids);

	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/actions";
	    Response resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject,  null);

	    if(resp.getStatusCode() == 200) {
	        try {
	            byte[] zipBytes = resp.asByteArray();
	            String downloadFolder = Browser.getBrowserInstance().getDownloadFolderPath();

	            // ✅ detect actual internal folder name inside zip
	            String internalFolder = "TestPlansBackup_" +
	                    new java.text.SimpleDateFormat("yyyy-MM-dd_HH-mm-ss")
	                            .format(new java.util.Date()); // fallback only

	            try (ZipInputStream zis = new ZipInputStream(new ByteArrayInputStream(zipBytes))) {
	                ZipEntry entry = zis.getNextEntry();
	                if (entry != null && entry.getName().contains("/")) {
	                    internalFolder = entry.getName().substring(0, entry.getName().indexOf("/"));
	                }
	            }

	            // ✅ save zip using the REAL internal folder name
	            File zipFile = new File(downloadFolder, internalFolder + ".zip");

	            try (FileOutputStream fos = new FileOutputStream(zipFile)) {
	                fos.write(zipBytes);
	            }

	            TLM.accessTLM().addReport("REST ZIP saved as: " + zipFile.getAbsolutePath(), 1);

	        } catch (Exception e) {
	            TLM.accessTLM().addReport("[REST] ZIP save failed: " + e.getMessage(), 1, "EX", 0, 1);
	        }
	    }
	}

//
//	public void performActionOnMultipleTestplan(ArrayList<String> tp_ids, String actionName ){
//		TLM.accessTLM().addReport("[ TestplanREST ] calling performActionOnMultipleTestplan api....", 1);
//		String returnMsg = null;
////		ArrayList<String> tp_ids = new ArrayList<>();
////		String id  = null;
////		for (String tpName : tpNames) {
////			//id = this.getIdOfGivenTestplan(tpName,null);
////			tp_ids.add(id);
////		}
//		
//		JSONObject jsonObject = new JSONObject();
//		
//		jsonObject.put("action", actionName);
//		jsonObject.put("tp_ids", tp_ids);
//		Response resp = null;
//		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/actions";
//		resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject,  null);
//		
//		if(resp.getStatusCode() == 200) {
//			try {
//		        // 1. Get binary content of ZIP
//		        byte[] zipBytes = resp.asByteArray();
//
//		        // 2. Get download directory path
//		        String downloadFolder = Browser.getBrowserInstance().getDownloadFolderPath();
//
//		        // 3. Define ZIP file path with name
//		        File zipFile = new File(downloadFolder, "testplan_action_result.zip"); // <-- FIXED
//
//		        // 4. Write the file
//		        try (FileOutputStream fos = new FileOutputStream(zipFile)) {
//		            fos.write(zipBytes);
//		        }
//
//		        // 5. Optional: Log success
//		        TLM.accessTLM().addReport("ZIP file downloaded successfully to: " + zipFile.getAbsolutePath(), 1);
//
//		    } catch (FileNotFoundException e) {
//		        TLM.accessTLM().addReport("ZIP FileNotFoundException: " + e.getMessage(), 3);
//		        e.printStackTrace();
//		    } catch (IOException e) {
//		        TLM.accessTLM().addReport("ZIP IOException: " + e.getMessage(), 3);
//		        e.printStackTrace();
//		    }
//
//		
//						//return "TP action performed " + actionName; 
//		
//		}
//		
//		
//	}
//	private void unzipFile(File zipFile, File destDir) throws IOException {
//	    byte[] buffer = new byte[1024];
//
//	    try (ZipInputStream zis = new ZipInputStream(new FileInputStream(zipFile))) {
//	        ZipEntry zipEntry;
//	        while ((zipEntry = zis.getNextEntry()) != null) {
//	            File newFile = new File(destDir, zipEntry.getName());
//
//	            // Create directories for nested files
//	            new File(newFile.getParent()).mkdirs();
//
//	            try (FileOutputStream fos = new FileOutputStream(newFile)) {
//	                int len;
//	                while ((len = zis.read(buffer)) > 0) {
//	                    fos.write(buffer, 0, len);
//	                }
//	            }
//	        }
//	    }
//	}
	public String createCopyOfParticularSectionOfTestplan(String tesplanName, HashMap<String, String> updateMap, String token ){
		TLM.accessTLM().addReport("[ TestplanREST ] calling createCopyOfParticularSectionOfTestplan api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id + File.separator+"actions";
		JSONObject jsonObject = new JSONObject(updateMap);
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject, token);
		if(resp.getStatusCode() == 201)
			returnMsg = "Copy of particular section of testplan created.";
		return returnMsg;
	}
	
	public String applySharedSectionToTestplan(String tesplanName, HashMap<String, String> updateMap, String token ){
		TLM.accessTLM().addReport("[ TestplanREST ] calling applySharedSectionToTestplan api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id + File.separator+"actions";
		JSONObject jsonObject = new JSONObject(updateMap);
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject, token);
		if(resp.getStatusCode() == 201)
			returnMsg = "Shared Section to testplan applied.";
		return returnMsg;
	}
	
	public void exportJSONAllversionsOfTestplan(String name, String downloadPath, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling exportJSONAllversionsOfTestplan api....", 1);
		downloadPath = downloadPath+ File.separator + name+".json";
		Response response = null;
		String id = getIdOfGivenTestplan(name, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/"+id+"/versions?filetype=xml";
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		 // Check if the response code is 200 (OK)
        if (response.statusCode() == 200) {
            // Write the response body (JSON content) to the local file
            response.getBody().asByteArray();  // Get JSON content as a byte array
            // Write byte array to file
            try {
                File file = new File(downloadPath);
                file.getParentFile().mkdirs();  // Create directories if they don't exist
                file.createNewFile();
                response.getBody().asByteArray();  // Save the file content
                Files.write(file.toPath(), response.getBody().asByteArray());
                System.out.println("All version of Testplan JSON downloaded successfully: " + downloadPath);
            } catch (IOException e) {
                System.err.println("Error saving the JSON file: " + e.getMessage());
            }
        } else {
            System.out.println("Failed to download File. HTTP Response Code: " + response.statusCode());
        }
	}
	
	public void exportAllVersionOfTestplan(String tpName, String downloadPath, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling exportAllVersionOfTestplan api....", 1);
		downloadPath = downloadPath+ File.separator + tpName+".xml";
		Response response = null;
		String id = getIdOfGivenTestplan(tpName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/"+id+"/versions?filetype=xml";
		response = RestCall.accessRestCall().doGet(this.urlToRead, token);
		 // Check if the response code is 200 (OK)
        if (response.statusCode() == 200) {
            try {
                File file = new File(downloadPath);
                file.getParentFile().mkdirs();  // Create directories if they don't exist
                file.createNewFile();
                response.getBody().asByteArray();  // Save the file content
                Files.write(file.toPath(), response.getBody().asByteArray());
                System.out.println("All version of Testplan XML downloaded successfully: " + downloadPath);
            } catch (IOException e) {
                System.err.println("Error saving the file: " + e.getMessage());
            }
        } else {
            System.out.println("Failed to download file. HTTP Response Code: " + response.statusCode());
        }
	}
	
	public String createTestplanVersion(String tesplanName, String versionName , String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling createTestplanVersion api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id +"/versions";
		JSONObject updateMap = new JSONObject();
		updateMap.put("comment", versionName);
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, updateMap, token);
		System.out.println(resp.asString());
		if(resp.getStatusCode() == 201)
			returnMsg = "Shared Section to testplan applied.";
		return returnMsg;
	}
	
	public String deleteTestplanVersions(String tesplanName, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling deleteTestplanVersions api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id +"/versions";
		Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if(resp.getStatusCode() == 201)
			returnMsg = "All versions deleted successfully.";
		return returnMsg;
	}
	
	public String deleteGivenTestplanVersionNumber(String tesplanName, Integer tpVersionNum, String token){
		TLM.accessTLM().addReport("[ TestplanREST ] calling deleteGivenTestplanVersionNumber api....", 1);
		String returnMsg = null;
		String id = this.getIdOfGivenTestplan(tesplanName, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/" + id +"/versions/"+tpVersionNum.toString();
		Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if(resp.getStatusCode() == 204)
			returnMsg = tpVersionNum.toString()+ "of testplan version deleted successfully.";
		return returnMsg;
	}
	
	
	public JsonNode getAllFormatsOTestplan() {
	    TLM.accessTLM().addReport("[ TestplanREST ] calling getAllFormatOfTestplan api....", 1);
	    this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/testplans/getallformatsforscratch";
	    Response resp = RestCall.accessRestCall().doGet(this.urlToRead,null);

	    ObjectMapper mapper = new ObjectMapper();
	    try {
	        return mapper.readTree(resp.getBody().asString());
	    } catch (IOException e) {
	        e.printStackTrace();
	        return null;
	    }
	}


	
}