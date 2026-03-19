package com.interra.baton.library.apiSpecificLib;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.JSONObject;
import java.util.Map;
import java.util.Vector;
import java.util.Base64;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSchemaLib.Alerts_RestAPI_Schemas;
import com.interra.baton.library.apiSchemaLib.Task_Schema;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ParseObject;

import io.restassured.response.Response;

class TasksREST {

	private String urlToRead = null;
	private Browser objBrowser = null;
	XmlRpcClient AdminBaton = null;

	public TasksREST() {
		this.objBrowser = Browser.getBrowserInstance();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
	}

	
	/**
	 * @Parameters : ParamExtractor if we are not providing then send "" returns complete object
	 */
	public Object getListOfAllTask (String ParamExtractor, String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling getListOfAllTask api...", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, ParamExtractor, idList);
		return idList;
	}
	
	/**MASTER
	 * @Parameters : ParamExtractor if we are not providing then send "" returns complete object
	 */
	public Object getListOfprovidedTypeTask (String ParamExtractor, String type, String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling getListOfprovidedTypeTask api...", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks?type="+type;
		resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, "id", idList);
		return idList;
	}
	
	/**
	 * @Parameters : ParamExtractor if we are not providing then send "" returns complete object
	 */
	public Object CreateTask (String ParamExtractor, String type, HashMap<String, String> taskMap, String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling CreateTask api...", 1);
		Response resp = null;
		JSONObject jsonMap = new JSONObject();
		
		try {
			this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks";
			if(type.toLowerCase().equals("Create a Task".toLowerCase())){
				 jsonMap = Task_Schema.accessTask_Schema().createSingleTaskSchema(taskMap);
			}
			else if(type.toLowerCase().equals("Create a Task with growing file".toLowerCase())){
				jsonMap = Task_Schema.accessTask_Schema().createTaskWithGrowingFileSchema(taskMap);
			}
			else if(type.toLowerCase().equals("Create a Task with versioned testplan".toLowerCase())){
				jsonMap = Task_Schema.accessTask_Schema().CreateTaskwithVersionedTestPlanSchema(taskMap);
			}
			else if(type.toLowerCase().equals("Verify a Folder".toLowerCase())){
				jsonMap = Task_Schema.accessTask_Schema().createSingleTaskSchema(taskMap);
			}
			else if(type.toLowerCase().equals("Verify a File and a Folder".toLowerCase())){
				jsonMap = Task_Schema.accessTask_Schema().VerifyFileAndFolderSchema(taskMap);
			}
			else if(type.toLowerCase().equals("Create a Task with dynamic testplan parameter".toLowerCase())){
				// Todo on requirement 
			}
			else if(type.toLowerCase().equals("Verify a File with Filter Template".toLowerCase())){
				// Todo on requirement	
			}
			resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonMap, token);
			Object responseBody = resp.getBody().as(Object.class);
			
			if (ParamExtractor.equals("")) {
				return responseBody;
			}
			ArrayList<Object> idList = new ArrayList<>();
			ParseObject.getJSONData(responseBody, "id", idList);
			return idList;
		}
			catch (Exception e) {

		        TLM.accessTLM().addReport(
		            "[ERROR] Exception in CreateTask(): " + e.getMessage(),
		            1, "EQ", 0, 1
		        );

		        e.printStackTrace();

		        // return null represent failure
		        return null;
		    }
	}
	
	/**
	 * @Parameters : ParamExtractor if we are not providing then send "" returns complete object
	 */
	public Object CreateMutipleTask (String ParamExtractor, HashMap<String, Object> mediaMap, String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling CreateMutipleTask api...", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks";
		JSONObject mediaMap1 = new JSONObject(mediaMap);
		resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap1, token);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, "id", idList);
		return idList;
	}
	
	public String deleteAlltask(String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling deleteAlltask api...", 1);
		Object taskListID = this.getListOfAllTask("id", token);
		String returnMsg = null;
		Response resp = null;
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("ids", taskListID);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks";
		resp = RestCall.accessRestCall().doDelete(this.urlToRead, mediaMap, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Profile deleted successfully.";
		}
		return returnMsg;
	}
	
	public String deleteIgnoredFile(ArrayList<String> list) {
		
		JSONObject IgnoredFilesDeleteActualSchema = null;
		
		String returnMsg = null;	
		ArrayList<String> ids = new ArrayList<>();
		IgnoredFilesDeleteActualSchema = Task_Schema.accessTask_Schema().deleteIgnoredFiles();
		IgnoredFilesDeleteActualSchema.put("extensions",list);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/ignoredfiles/actions";
		
		// POST is passing - not delete - check with unexposed  network tab
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead,IgnoredFilesDeleteActualSchema, null);
		System.out.println(resp.getBody().asString()+ resp.getStatusCode());
		if (resp.getStatusCode() == 200) {
			returnMsg = "Ignored Files deleted successfully.";
		}			
		
				return returnMsg;		
		}
	
	public String addPatternExtension(String PatternExt) {
		
		JSONObject addPatternExtensionActualSchema = null;
		
		String returnMsg = null;	
		ArrayList<String> ids = new ArrayList<>();
		addPatternExtensionActualSchema = Task_Schema.accessTask_Schema().addPatternExtensionSchema();
		addPatternExtensionActualSchema.put("inputvalue",PatternExt);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/ignoredfiles/actions";
		
		// POST is passing - not delete - check with unexposed  network tab
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead,addPatternExtensionActualSchema, null);
		System.out.println(resp.getBody().asString()+ resp.getStatusCode());
		if (resp.getStatusCode() == 200) {
			returnMsg = "Pattern added  successfully.";
		}			
		
				return returnMsg;		
		}
	
	
	
	public String addBookmark(String contentLocation) {		
		JSONObject addBookmarkSchemaActualSchema = null;		
		String returnMsg = null;	
		ArrayList<String> ids = new ArrayList<>();
		addBookmarkSchemaActualSchema = Task_Schema.accessTask_Schema().addBookMarkSchema();
		addBookmarkSchemaActualSchema.put("path",contentLocation);
		String id = getIdOfGivenLocationPath(contentLocation);
		addBookmarkSchemaActualSchema.put("location_id", id);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/settings/ignoredfiles/actions";	
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, addBookmarkSchemaActualSchema, null);
		System.out.println(resp.getBody().asString()+ resp.getStatusCode());
		if (resp.getStatusCode() == 200) {
			returnMsg = "Bookmark added  successfully.";
		}			
		
				return returnMsg;		
		}
	
	
	
	

	public String deleteBookmark(List<String>  bookmarkNames) {
		TLM.accessTLM().addReport("[ TestplanREST ] calling deleteBookMark api....", 1);
		JSONObject BookmarkDeleteActualSchema = null;
		BookmarkDeleteActualSchema = Task_Schema.accessTask_Schema().deleteBookmarkSchema();
		
		String returnMsg = null;	
		BookmarkDeleteActualSchema.put("names",bookmarkNames);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users/settings/actions";
		Response resp = RestCall.accessRestCall().doDelete(this.urlToRead,BookmarkDeleteActualSchema, null);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Bookmark deleted successfully.";
		}			
		
		return returnMsg;		
	}
	
	
	
	public Object getListOfBookmark (String ParamExtractor) {
		TLM.accessTLM().addReport("[ Folder | Bookmark ] calling getListOfBookMark api....", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users/settings";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, null);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, ParamExtractor, idList);
		return idList;
	
	}
	
	// Pending ---Garima
	public Object getListingOfCL (String ParamExtractor) {
		TLM.accessTLM().addReport("[ ContentLocation ] calling getListingOfCL api....", 1);
		Response resp = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/ui/locations/listing";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, null);
		Object responseBody = resp.getBody().as(Object.class);
		if (ParamExtractor.equals("")) {
			return responseBody;
		}
		ArrayList<Object> idList = new ArrayList<>();
		ParseObject.getJSONData(responseBody, ParamExtractor, idList);
		return idList;
	
	}
	
	public String getIdOfGivenLocationPath(String AlertName){
		TLM.accessTLM().addReport("[ TestplanREST ] calling getIdOfGivenlocation api....", 1);
		HashMap<Object, Object> dataMap = new HashMap<>();
		Object responseBody = this.getListingOfCL("");
		ParseObject.getJSONMap(responseBody, "path", "id", dataMap);
		System.out.println("location id -  " + (String)dataMap.get(AlertName));
		return (String)dataMap.get(AlertName);
		
	
	}

	
//	public String getIdOftask(String mediaFilePath, String token) {
////		TLM.accessTLM().addReport("[ TasksREST ] calling getIdOftask api...", 1);
////		Object resp = this.getListOfAllTask("", token);
////		HashMap<Object, Object> DataMap = new HashMap<>();
////		ParseObject.getJSONMap(resp, "media_file", "id", DataMap);
////		System.out.println((String) DataMap.get(mediaFilePath));
////		return (String) DataMap.get(mediaFilePath);
//		
//		
//		TLM.accessTLM().addReport("[ TasksREST ] calling getIdOftask api...", 1);
//	    Object resp = this.getListOfAllTask("", token);
//	    HashMap<Object, Object> rawMap = new HashMap<>();
//	    HashMap<Object, Object> DataMap = new HashMap<>();
//	    
//	    ParseObject.getJSONMap(resp, "media_file", "id", rawMap);
//
//	    // Normalize media_file path to filename only
//	    for (Map.Entry<Object, Object> entry : rawMap.entrySet()) {
//	        String fullPath = (String) entry.getKey();
//	        String filenameOnly = fullPath.substring(fullPath.lastIndexOf("/") + 1);
//	        DataMap.put(filenameOnly, entry.getValue());
//	    }
//
//	    System.out.println((String) DataMap.get(mediaFilePath));
//		    return (String) DataMap.get(mediaFilePath);
//	}
	
	public String getIdOftask(String mediaFilePath, String token) {
	    TLM.accessTLM().addReport("[ TasksREST ] Calling getIdOftask API...", 1);

	    Object resp = this.getListOfAllTask("", token);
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

	
	public Object GetDataOfPerticularTaskid(String id, String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling GetDataOfPerticularTaskid api...", 1);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/" + id;
		Response resp = RestCall.accessRestCall().doGet(this.urlToRead, token);
		return resp.getBody().as(Object.class);
	}
	
	public String deletePerticularTaskid(String id, String token) {
		TLM.accessTLM().addReport("[ TasksREST ] calling deletePerticularTaskid api...", 1);
		String returnMsg = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/" + id;
		Response resp = RestCall.accessRestCall().doDelete(this.urlToRead, token);
		if (resp.getStatusCode() == 204) {
			returnMsg = "Task deleted successfully.";
		}
		return returnMsg;
	}
	
	public String actionOnGivenTaskid(String id, HashMap<String, Object> actionMap, String token){
		TLM.accessTLM().addReport("[ TasksREST ] calling actionOnGivenTaskid api...", 1);
		String returnMsg = null;
		JSONObject jsonObject = Task_Schema.accessTask_Schema().actionOnGivenTask(actionMap);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/"+id+"/actions";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject, token);
		if (resp.getStatusCode() == 204) {
			System.out.println(resp.getBody().asString());
		}
		return returnMsg;
		
	}
	
	public String actionOnAllTask(ArrayList<String> FilePath, HashMap<String, Object> actionMap, String token){
		TLM.accessTLM().addReport("[ TasksREST ] calling actionOnAllTask api...", 1);
		String returnMsg = null;
		String action = (String) actionMap.get("action");

		    
		    if ("abort_all_running".equalsIgnoreCase(action)) {
		        boolean isAnyTaskRunning = checkTaskInProgress();  
		        if (!isAnyTaskRunning) {
		            System.out.println("No running tasks found. Abort not required.");
		            return "No running tasks to abort.";
		        }
		    }

	
		JSONObject jsonObject = Task_Schema.accessTask_Schema().actionOnAllTask(FilePath, actionMap);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/actions";
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, jsonObject, token);
		if (resp.getStatusCode() == 204) {
			System.out.println(resp.getBody().asString());
		}
		return returnMsg;
	}
	
	public boolean checkTaskInProgress() {
	    // Step 1: Get checker data
	    String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
	    HashMap<String, String> checkerData = Checkers.accessCheckers().getCheckerDetails(Localchecker);

	    int totalCores = 0;
	    int allocatedCores = 0;
	    int corePerTask = 0;
	    try {
	    	 Object totalCoresObj = checkerData.get("Total Cores");
	    	    Object allocatedCoresObj = checkerData.get("Allocated Cores");
	    	    Object corePerTaskObj = checkerData.get("Cores per Task");

	    	    System.out.println("total_cores = " + totalCoresObj);
	    	    System.out.println("allocated_cores = " + allocatedCoresObj);
	    	    System.out.println("core_per_task = " + corePerTaskObj);

	    	    totalCores = Integer.parseInt(totalCoresObj.toString());
	    	    allocatedCores = Integer.parseInt(allocatedCoresObj.toString());
	    	    corePerTask = Integer.parseInt(corePerTaskObj.toString());	    } catch (Exception e) {
	        System.out.println("Error parsing core data from checker: " + e.getMessage());
	        return false;
	    }

	    if (corePerTask == 0) {
	        System.out.println("Invalid corePerTask value: 0");
	        return false;
	    }

	    int maxTasksAllowed = allocatedCores / corePerTask;

	    // Step 2: Get list of all tasks
	    ArrayList<Object> taskIdList = (ArrayList<Object>) getListOfAllTask("id", null);

	    if (taskIdList == null || taskIdList.isEmpty()) {
	        System.out.println("No tasks found.");
	        return false;
	    }

	    // Step 3: Loop through tasks to wait for any task to enter progress state
	    for (Object taskIdObj : taskIdList) {
	        String taskId = String.valueOf(taskIdObj);
	        Object taskDetails = GetDataOfPerticularTaskid(taskId, null);

	        if (taskDetails == null) {
	            System.out.println("Task not found: " + taskId);
	            continue;
	        }

	        int taskProgress = extractTaskProgress(taskDetails);

	        // Wait up to 10 seconds for the task to enter progress
	        int totalWaitTimeMs = 60000;
//	        this totalWaitTimeMs changed from 10 seconds to 60 Seconds after discussing with Garima, as issue was coming for Test Case SF_A_366-FTP
	        int waited = 0;

	        while (taskProgress <= 0 && waited < totalWaitTimeMs) {
	            System.out.println("Waiting for task to enter progress: Task ID = " + taskId);
	            try {
	                Thread.sleep(2000);
	                waited += 2000;
	                taskDetails = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(taskId, null);
	                if (taskDetails == null) break;
	                taskProgress = extractTaskProgress(taskDetails);
	            } catch (InterruptedException e) {
	                System.out.println("Interrupted while waiting.");
	                return false;
	            }
	        }

	       
	        if (taskProgress > 0 && taskProgress < 100) {
	            // Count currently running tasks
	            int runningTasks = 0;
	            for (Object tObj : taskIdList) {
	                String tId = String.valueOf(tObj);
	                Object tDetails = GetDataOfPerticularTaskid(tId, null);
	                if (tDetails == null) continue;
	                int progress = extractTaskProgress(tDetails);
	                if (progress > 0 && progress < 100) {
	                    runningTasks++;
	                }
	                
	            }
	            System.out.println("Running task  == "   + runningTasks);
	            if (runningTasks > maxTasksAllowed) {
	                int extraTasksToAbort = runningTasks - maxTasksAllowed;
	                System.out.println("Core per task = " + corePerTask + ", extra tasks to abort = " + extraTasksToAbort + 
	                    ". Max task allowed = " + maxTasksAllowed + ", Running tasks = " + runningTasks);
	               
	            }

	            System.out.println("Found task in progress: " + taskId + " (progress = " + taskProgress + ")");
	            return true;
	        }
	    }

	    System.out.println("No tasks are currently in progress.");
	    return false;
	}

	
	
	
	// After a
	// Working code - garima  --  
//	public boolean checkTaskInProgress() {
//	    ArrayList<Object> taskIdList = (ArrayList<Object>) getListOfAllTask("id", null);
//
//	    if (taskIdList == null || taskIdList.isEmpty()) {
//	        System.out.println("No tasks found.");
//	        return false;
//	    }
//
//	    for (Object taskIdObj : taskIdList) {
//	        String taskId = String.valueOf(taskIdObj);
//	        Object taskDetails = GetDataOfPerticularTaskid(taskId, null);
//
//	        if (taskDetails == null) {
//	            System.out.println("Task not found: " + taskId);
//	            continue;
//	        }
//
//	        int taskProgress = extractTaskProgress(taskDetails);
//
//	       
//	        int totalWaitTimeMs = 10000; // max wait 10 seconds
//	        int waited = 0;
//
//	        while (taskProgress <= 0 && waited < totalWaitTimeMs) {
//	            System.out.println("Waiting for task to enter progress: Task ID = " + taskId);
//	            try {
//	                Thread.sleep(2000);
//	                waited += 2000;
//	                taskDetails = RestApiCaller.accessRestApiCaller().GetDataOfPerticularTaskid(taskId, null);
//	                if (taskDetails == null) break;
//	                taskProgress = extractTaskProgress(taskDetails);
//	            } catch (InterruptedException e) {
//	                System.out.println("Interrupted while waiting.");
//	                return false;
//	            }
//	        }
//
//	        if (taskProgress > 0 && taskProgress < 100) {
//	            System.out.println("Found task in progress: " + taskId + " (progress = " + taskProgress + ")");
//	            return true;
//	        }
//	    }
//
//	    System.out.println("No tasks are currently in progress.");
//	    return false;
//	}

    private  int extractTaskProgress(Object taskDetails) {
	    Integer progress = 0;

	    if (taskDetails instanceof Map) {
	        Map<String, Object> taskDetailsMap = (Map<String, Object>) taskDetails;
	        if (taskDetailsMap.containsKey("progress")) {
	            progress = (Integer) taskDetailsMap.get("progress");
	        }
	    } else {
	        System.out.println("Error: Task details format is not recognized.");
	    }

	    return progress;
	}
	public Object getTaskInfoOfAllTask(String token){
		TLM.accessTLM().addReport("[ TasksREST ] calling getTaskInfoOfAllTask api...", 1);
		@SuppressWarnings("unchecked")
		ArrayList<Object> taskIdList = (ArrayList<Object>)this.getListOfAllTask("id", token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/tasks/infos";
		JSONObject mediaMap = new JSONObject();
		mediaMap.put("ids", taskIdList);
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, token);
		return resp.getBody().as(Object.class);
	}
	
	public String actionOnAutoRefresh(boolean val, String token){
		String returnString = null;
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/accounts/users/preferences/actions";
		JSONObject mediaMap = new JSONObject();
		HashMap<Object,Object> innerMap = new HashMap<>();
		innerMap.put("autoRefresh", val);
		mediaMap.put("preferences",innerMap);
		mediaMap.put("action", "edit");
		Response resp = RestCall.accessRestCall().doPost(this.urlToRead, mediaMap, token);
		if(resp.statusCode() == 200)
			returnString = "Auto Refresh disable successfully.";
		else
			returnString = "Unable to action on Auto Refresh";
		return returnString;
	}
	
	/* This API will dump report of provided type of given media file path
		mediaFilePath : path of file
	 	type : XML, XLS, PDF
	 	return : target\classes\XMLREPORT 
	/* EX: 	RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XML");
			RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "XLS");
			RestApiCaller.accessRestApiCaller().getTypeOfReportOfGivenFile(mediaFilePath, "PDF");
	 * */
	public void getTypeOfReportOfGivenFile(String mediaFilePath, String type, String token) {
    	Object TaskReport = null;
    	String taskId = this.getIdOftask(mediaFilePath, null);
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
			if(type.equalsIgnoreCase("CAPTION_DATA")) {
			    ext = "xls";
			    TaskReport = AdminBaton.execute("Tasks.ccReportInExcel", verifyFileParams);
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
			if(type.toUpperCase().equals("PDF") || type.toUpperCase().equals("XLS") || type.toUpperCase().equals("CAPTION_DATA")) {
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
	
	public File getRMLPath(String filePath, String scheduleType, String template_Name, String token) {
//		Path outPath = null;
		String new_path = null;
		String id = null;
		if(scheduleType.equals("Profile")) {
			id = RestApiCaller.accessRestApiCaller().getIDOfProfile(filePath, token);
		}else {
			id = RestApiCaller.accessRestApiCaller().getIdOftask(filePath, null);
		}
		try {
			SuiteUtility.accessSuiteUtility().waitforFinishTask(id);
		} catch (XmlRpcException | IOException e) {
			e.printStackTrace();
		}
		//Template configuration
		RestApiCaller.accessRestApiCaller().configureReportDisplay(template_Name);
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
		return new File(new_path);
	}
	
	public Object getReportPrviewTaskInformation(String FilePath, String token) {
		TLM.accessTLM().addReport("[ TasksRest ] calling getReportPrviewTaskInformation api....", 1);
		Response resp = null;
		String taskID = this.getIdOftask(FilePath, token);
		this.urlToRead = this.objBrowser.getBrowserURL() + "/api/v1/reports/"+taskID+"/task_details?view=information";
		resp = RestCall.accessRestCall().doGet(this.urlToRead, null);
		Object responseBody = resp.getBody().as(Object.class);
		return responseBody;
	}

}