package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.google.common.collect.Multimap;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I058 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap
				.put("SCENARIO",
						"<'Verify that Baton shows relevant information in the file preview tab if user schedule any stream from shared content location. >");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I058");
		attributeMap
				.put("SVN_REVISION",
						"64587");
	}

	public POS_GUI_I058(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I058.",1);
		/** Now Schedule File **/
		if(true)
			return;
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/MXFStreams/2232.mxf","Material eXchange Format (MXF) Test Plan" ,"High");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		int flag=0;
		TreeMap<String, TreeMap<String,String>> map= new TreeMap<String, TreeMap<String,String>>();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("2232.mxf", "File Info");
		System.out.println("The value of the map   "+map);
		if(map.get("File Info").get("File Format").equals("MXF") 
				&& (map.get("File Info").get("File Size").equals("36.29 MB (38,051,306 bytes)") || 
						map.get("File Info").get("File Size").equals("36.29 MB (3,80,51,306 bytes)")) ){
			flag+=1;	
		}
		map.clear();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("2232.mxf", "Task Information");
		if(map.get("Task Information").get("Priority").equals("High") && map.get("Task Information").get("Test Plan").equals("Material eXchange Format (MXF) Test Plan   Level: 3 (Full Decoding)") ){
			flag+=1;	
		}
		TreeMap<String, Multimap<String, TreeMap<String,String>>> map1= new TreeMap<String, Multimap<String, TreeMap<String,String>>>();
		map1=MonitorTask.accessMonitorTask().getReportPreviewInfo("2232.mxf");
		System.out.println("The Value under the File Structure is   "+map1);
		if(!map1.isEmpty()){
			flag+=1;
		}
		this.objBrowser.objTLM.addReport(
				" [ REPORT | SCHEDULER ] :   Baton shows relevant information in the file preview tab if user schedule any stream from shared content location. ............."
						+ " .. ", 1, "EQ", flag, 3);	
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
				.addReport(
						" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I058 ..... ",
						1);
		
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}

	}

}
