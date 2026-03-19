package com.interra.baton.testcaseSuite.ContentLocation;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_C035 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the user is able to register and modify the UNC content location if it is registered with a task limit with REST API");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C035");
	}

	public POS_GUI_C035(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C035 ..... ", 1);
		String path = SuiteUtility.accessSuiteUtility().get88Location();
		/* Delete existing Content Location */
		ArrayList<String> locationArr = new ArrayList<String>();
		locationArr.add(path);
		RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
		
		TreeMap<String, String> map = new TreeMap<String, String>();
		map.put("Name *", "UncLocationPOS_GUI_C035");
		map.put("Location *", path);
		map.put("Login", "nasrd");
		map.put("Password", "CMmzG^t6HUhw");
		map.put("Task Limit", "1");
		Object returnjson = RestApiCaller.accessRestApiCaller().registerContentLocation("UNC", map, null);
		System.out.println(returnjson);
		/** Register a Shared location */
		
		String isLocationExist = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(path, null);
		String jsonStr = RestApiCaller.accessRestApiCaller().getContentLocationDetailofGivenId(isLocationExist, null);
	    JsonObject object = JsonParser.parseString(jsonStr).getAsJsonObject();
	    Integer task_limit = object.get("task_limit").getAsInt();
	    TLM.accessTLM().addReport("[REPORT | POS_GUI_C035] : Checkthat the task limit is successfully register with tasklimit 1 in content location.",1,"EQ",task_limit, 1);
	    
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Task Limit", "2");
        innermap.put("Password", "CMmzG^t6HUhw");
		outermap.put(map.get("Location *"), innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
	    jsonStr = RestApiCaller.accessRestApiCaller().getContentLocationDetailofGivenId(isLocationExist, null);
	    object = JsonParser.parseString(jsonStr).getAsJsonObject();
	    task_limit = object.get("task_limit").getAsInt();
	    TLM.accessTLM().addReport("[REPORT | POS_GUI_C035] : Checkthat the task limit is changed successfully after update content location.",1,"EQ",task_limit, 2);
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_A001 ..... ", 1);
		/* Delete existing Content Location */
		String path = SuiteUtility.accessSuiteUtility().get88Location();
		ArrayList<String> locationArr = new ArrayList<String>();
		locationArr.add(path);
		RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
	}

}
