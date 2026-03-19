package com.interra.baton.testcaseSuite.Profiler;

import java.io.FileWriter;
import java.io.IOException;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.codehaus.jackson.map.ObjectMapper;
import org.json.simple.JSONObject;
import org.json.simple.JSONValue;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W278 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that BVR report of any tasks contains the following information:"
				+ "When user profile any file"
				+ "When user profile any unicode file"
				+ "Verify that task result in BVR report when any task is pass in Baton when user profiled any stream."
				+ "Verify that Baton version would be shown in the BVR in <task Info> and <Baton Info> tag in Profile page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W278,POS_GUI_W279,POS_GUI_W280,POS_GUI_W285");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_W278(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws ParseException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W278.", 1);
		String s = SuiteUtility.accessSuiteUtility().getBatonVersion();

		/*** Profile any file in Baton. ***/
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object profileId = null;
		Vector parameters = new Vector();
		parameters.addElement(path);
		try{
			profileId = AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinishedusingAPI();
		Profiler.accessProfiler().gotoProfiler();

		/*** Compare the following fields from report preview and BVR: Task Result
Status
Progress
Checker information
Started at
Completed at
taskDuration ***/

		Object profileInfo = null;
		Vector parameters1 = new Vector();
		parameters1.addElement(profileId.toString());
		try{
			profileInfo = AdminBaton.execute("Profiles.profileInfo", parameters1);
		}catch(Exception e){
			e.printStackTrace();
		}

		TreeMap<String, TreeMap<String, String>> taskInfoMap = null;
		try {
			taskInfoMap = SuiteUtility.accessSuiteUtility().readXMLtogetTaskInfo(profileId.toString(),"10 minutes.mxf");
		} catch (XmlRpcException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		String value = profileInfo.toString();
		value = value.substring(1, value.length()-1);          
		String[] keyValuePairs = value.split(",");             
		HashMap<String,String> map = new HashMap<>();               

		for(String pair : keyValuePairs)                       
		{
			if(pair.contains("=")) {
				String[] entry = pair.split("=");    
				if(entry.length==2)
					map.put(entry[0].trim(), entry[1].trim()); 
			}         
		}
		
		int flag = 0;
		if(map.get("status").equals(taskInfoMap.get("taskinfo").get("status")) && map.get("progress").equals(taskInfoMap.get("taskinfo").get("progress")) &&
				String.format("%.6f",Double.parseDouble(map.get("taskDuration"))).equals(String.format("%.6f",Double.parseDouble(taskInfoMap.get("taskinfo").get("taskDuration"))))) {
			flag = 1;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : The “Profile Details” tab and BVR would show the same info for the following fields:", 1, "EQ", 1, flag);
		
		/** POS_GUI_W279 starts here ***/
		
		/*** Profile any file in Baton. ***/
		path = SuiteUtility.accessSuiteUtility().getSharedLocationPath() + "\\BatonDump\\TestStreams\\UniCodeMP3\\¥«¹«§.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		profileId = null;
		parameters = new Vector();
		parameters.addElement(path);
		try{
			profileId = AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinishedusingAPI();
		Profiler.accessProfiler().gotoProfiler();

		/*** Compare the following fields from report preview and BVR: Task Result
Status
Progress
Checker information
Started at
Completed at
taskDuration ***/

		profileInfo = null;
		parameters1 = new Vector();
		parameters1.addElement(profileId.toString());
		try{
			profileInfo = AdminBaton.execute("Profiles.profileInfo", parameters1);
		}catch(Exception e){
			e.printStackTrace();
		}

		taskInfoMap = null;
		try {
			taskInfoMap = SuiteUtility.accessSuiteUtility().readXMLtogetTaskInfo(profileId.toString(),"10 minutes.mxf");
		} catch (XmlRpcException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		value = profileInfo.toString();
		value = value.substring(1, value.length()-1);          
		keyValuePairs = value.split(",");             
		map = new HashMap<>();               

		for(String pair : keyValuePairs)                       
		{
			if(pair.contains("=")) {
				String[] entry = pair.split("=");    
				if(entry.length==2)
					map.put(entry[0].trim(), entry[1].trim()); 
			}         
		}
		
		flag = 0;
		if(map.get("status").equals(taskInfoMap.get("taskinfo").get("status")) && map.get("progress").equals(taskInfoMap.get("taskinfo").get("progress")) &&
				String.format("%.6f",Double.parseDouble(map.get("taskDuration"))).equals(String.format("%.6f",Double.parseDouble(taskInfoMap.get("taskinfo").get("taskDuration"))))) {
			flag = 1;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : The “Profile Details” tab and BVR would show the same info for the following fields:", 1, "EQ", 1, flag);

		/*** POS_GUI_W280 and POS_GUI_W285 starts here ***/
		
		path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\MP3\\l2-test19.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		profileId = null;
		parameters = new Vector();
		parameters.addElement(path);
		try{
			profileId = AdminBaton.execute("Profiles.profileFile", parameters);
		}catch(Exception e){
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinishedusingAPI();
		Profiler.accessProfiler().gotoProfiler();

		/*** Compare the following fields from report preview and BVR: Task Result ***/

		profileInfo = null;
		parameters1 = new Vector();
		parameters1.addElement(profileId.toString());
		try{
			profileInfo = AdminBaton.execute("Profiles.profileInfo", parameters1);
		}catch(Exception e){
			e.printStackTrace();
		}

		taskInfoMap = null;
		try {
			taskInfoMap = SuiteUtility.accessSuiteUtility().readXMLtogetTaskInfo(profileId.toString(),"l2-test19.mpg");
		} catch (XmlRpcException | IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		value = profileInfo.toString();
		value = value.substring(1, value.length()-1);          
		keyValuePairs = value.split(",");             
		map = new HashMap<>();               

		for(String pair : keyValuePairs)                       
		{
			if(pair.contains("=")) {
				String[] entry = pair.split("=");    
				if(entry.length==2)
					map.put(entry[0].trim(), entry[1].trim()); 
			}         
		}
		
		flag = 0;
		if(map.get("result").equals(taskInfoMap.get("taskinfo").get("result"))) {
			flag = 1;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Both Task details and BVR would show Task result=”Success”", 1, "EQ", 1, flag);		
		
		int flag1 = 0;
		if(taskInfoMap.get("taskinfo").get("version").equals(SuiteUtility.accessSuiteUtility().getBatonVersion())) {
			flag1 = 1;
		}
		
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton version would be shown in both “<Task Info>” and “<Baton Info>” tag.", 1, "EQ", 1, flag1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W278.", 1);

		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}

}
