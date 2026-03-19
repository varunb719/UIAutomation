package com.interra.baton.testcaseSuite.ContentLocation;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.json.simple.JSONObject;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_C036 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the user is able to register and modify the UNC content location if it is registered without a task limit with XMLRPC API");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_C036");
	}

	public POS_GUI_C036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_C036 ..... ", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String path = SuiteUtility.accessSuiteUtility().get88Location();
		/* Delete existing Content Location */
		ArrayList<String> locationArr = new ArrayList<String>();
		locationArr.add(path);
		RestApiCaller.accessRestApiCaller().deleteMultipleContentLocation(locationArr, null);
		
		
		/** SATA storage Location. */
		JSONObject obj = new JSONObject();
		obj.put("locName", "UncLocationPOS_GUI_C036");
		obj.put("login", "nasrd");
		obj.put("password", "CMmzG^t6HUhw");
		obj.put("location", path);
		Vector SharedStream = new Vector();
		SharedStream.addElement("unc");
		SharedStream.addElement(obj.toJSONString());
		try {
			AdminBaton.execute("Baton.Setup.ContentLocations.registerContentLocation", SharedStream);
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		String isLocationExist = RestApiCaller.accessRestApiCaller().getContentLocationIdOfGivenPath(path, null);
	    
		/** Edit Content Location. */
		TreeMap<String,TreeMap<String,String>> outermap= new TreeMap<String, TreeMap<String,String>>();
        TreeMap < String, String> innermap =new TreeMap<String,String>();
        innermap.put("Task Limit", "2");
        innermap.put("Password", "CMmzG^t6HUhw");
		outermap.put(path, innermap);
		ContentLoc.accessContentLoc().editContentLocationDetails(outermap);
		
		String jsonStr = RestApiCaller.accessRestApiCaller().getContentLocationDetailofGivenId(isLocationExist, null);
		JsonObject object = JsonParser.parseString(jsonStr).getAsJsonObject();
	    Integer task_limit = object.get("task_limit").getAsInt();
	    TLM.accessTLM().addReport("[REPORT | POS_GUI_C036] : Checkthat the task limit is changed successfully after update content location.",1,"EQ",task_limit, 2);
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
