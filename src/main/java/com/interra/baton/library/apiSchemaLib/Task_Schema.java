package com.interra.baton.library.apiSchemaLib;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.json.JSONArray;
import org.json.JSONObject;

public class Task_Schema {
	private static volatile Task_Schema objTask_Schema = null;
	
	HashMap<String, String> paramMap = new HashMap();
	ArrayList<HashMap<String, String>> paramlist = new ArrayList<HashMap<String, String>>();
	JSONObject jsonObject = new JSONObject();
	JSONObject paramjson = new JSONObject();
	
	private Task_Schema() {
	}

	public static Task_Schema accessTask_Schema() {
		if (null == objTask_Schema) {
			synchronized (Task_Schema.class) {
				if (null == objTask_Schema) {
					objTask_Schema = new Task_Schema();
				}
			}
		}
		return objTask_Schema;
	}


	public JSONObject createSingleTaskSchema(HashMap<String, String> taskMap) {
		if(taskMap.containsKey("media_file"))
			jsonObject.put("media_file", taskMap.get("media_file"));
		if(taskMap.containsKey("media_folder"))
			jsonObject.put("media_folder", taskMap.get("media_folder"));
		jsonObject.put("media_file", taskMap.get("media_file"));
		jsonObject.put("priority", taskMap.get("priority"));
		jsonObject.put("test_plan", taskMap.get("test_plan"));
		if(taskMap.containsKey("needed_cores"))
			jsonObject.put("needed_cores", taskMap.get("needed_cores"));
		return jsonObject;
	}

	public JSONObject createTaskWithGrowingFileSchema(HashMap<String, String> taskMap) {
		if(taskMap.containsKey("media_file"))
			jsonObject.put("media_file", taskMap.get("media_file"));
		if(taskMap.containsKey("media_folder"))
			jsonObject.put("media_folder", taskMap.get("media_folder"));
		jsonObject.put("priority", taskMap.get("priority"));
		jsonObject.put("test_plan", taskMap.get("test_plan"));
		jsonObject.put("is_growing", taskMap.get("is_growing"));
		if(taskMap.containsKey("needed_cores"))
			jsonObject.put("needed_cores", taskMap.get("needed_cores"));
		return jsonObject;
	}
	
	public JSONObject CreateTaskwithVersionedTestPlanSchema(HashMap<String, String> taskMap) {
		if(taskMap.containsKey("media_file"))
			jsonObject.put("media_file", taskMap.get("media_file"));
		if(taskMap.containsKey("media_folder"))
			jsonObject.put("media_folder", taskMap.get("media_folder"));
		
		jsonObject.put("priority", taskMap.get("priority"));
		jsonObject.put("test_plan", taskMap.get("test_plan"));
		jsonObject.put("test_plan_version", taskMap.get("test_plan_version"));
		if(taskMap.containsKey("needed_cores"))
			jsonObject.put("needed_cores", taskMap.get("needed_cores"));
		return jsonObject;
	}
	
	public JSONObject VerifyFolderSchema(HashMap<String, String> taskMap) {
		jsonObject.put("media_folder", taskMap.get("media_folder"));
		jsonObject.put("priority", taskMap.get("priority"));
		jsonObject.put("test_plan", taskMap.get("test_plan"));
		if(taskMap.containsKey("needed_cores"))
			jsonObject.put("needed_cores", taskMap.get("needed_cores"));
		return jsonObject;
	}
	
	public JSONObject VerifyFileAndFolderSchema(HashMap<String, String> taskMap) {
		if(taskMap.containsKey("media_file"))
			jsonObject.put("media_file", taskMap.get("media_file"));
		if(taskMap.containsKey("media_folder"))
			jsonObject.put("media_folder", taskMap.get("media_folder"));
		jsonObject.put("priority", taskMap.get("priority"));
		jsonObject.put("test_plan", taskMap.get("test_plan"));
		if(taskMap.containsKey("needed_cores"))
			jsonObject.put("needed_cores", taskMap.get("needed_cores"));
		return jsonObject;
	}
	
	public JSONObject actionOnGivenTask(HashMap<String, Object> actionMap) {
		jsonObject.put("action", actionMap.get("action"));
		if(actionMap.containsKey("priority"))
			jsonObject.put("priority", actionMap.get("priority"));
		if(actionMap.containsKey("test_plan"))
			jsonObject.put("test_plan", actionMap.get("test_plan"));
		if(actionMap.containsKey("core_per_task"))
			jsonObject.put("core_per_task", actionMap.get("core_per_task"));
		return jsonObject;
	}
	
	public JSONObject actionOnAllTask(ArrayList<String> pathList, HashMap<String, Object> actionMap) {
		jsonObject.put("task_list", pathList);
		jsonObject.put("action", actionMap.get("action"));
		if(actionMap.containsKey("priority"))
			jsonObject.put("priority", actionMap.get("priority"));
		if(actionMap.containsKey("test_plan"))
			jsonObject.put("test_plan", actionMap.get("test_plan"));
		if(actionMap.containsKey("core_per_task"))
			jsonObject.put("core_per_task", actionMap.get("core_per_task"));
		return jsonObject;
	}

	
	public JSONObject deleteIgnoredFiles() {
		
		JSONObject ignoredFile = new JSONObject();
        ignoredFile.put("extensions", new JSONArray().put("zip"));
        ignoredFile.put("expressions", new JSONArray());
        ignoredFile.put("action", "delete");

        return ignoredFile;
		
	}
	
	
	public JSONObject addPatternExtensionSchema() {
			
		 JSONObject jsonObject = new JSONObject();	        
	        
	        jsonObject.put("action", "add");
	        jsonObject.put("view", "ui");
	        jsonObject.put("extension", false);
	        jsonObject.put("expression", true);
	        jsonObject.put("inputvalue", "");
	        
	        return jsonObject;
			
		}
	
	public JSONObject addBookMarkSchema() {
		
		JSONObject bookmarkObject = new JSONObject();
        bookmarkObject.put("name", "Baton");
        bookmarkObject.put("path", "");
        bookmarkObject.put("location_id", "");        
        JSONObject mainObject = new JSONObject();
        mainObject.put("action", "add_bookmark");
        mainObject.put("bookmark", bookmarkObject);
        return mainObject;
			
	}
	
	
	
	public JSONObject deleteBookmarkSchema() {
		JSONObject bookmarkNames = new JSONObject();
        JSONArray bookmarkNamesArray = new JSONArray();
        bookmarkNames.put("action", "remove_bookmarks");
        bookmarkNames.put("names", bookmarkNamesArray);        
        return bookmarkNames;		
	}
	
	
	
//	public JSONObject SANContentLocationSchema(TreeMap<String, String> contentLoc) {
//
//		jsonObject.put("loc_name",contentLoc.get("Name *"));
//		jsonObject.put("description", "SAN Location");
//		paramjson.put("location", contentLoc.get("Location *"));
//		jsonObject.put("params",paramjson);
//		jsonObject.put("task_limit", contentLoc.get("Task Limit"));
//		return jsonObject;
//	}
}
