package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.google.common.collect.Multimap;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I057 {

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
						"<'Verify that Baton shows relevant information in the file preview tab if user schedule any stream from local content location. >");
		attributeMap.put("JIRA_ID", "BTN-28901");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I057");
		attributeMap
				.put("SVN_REVISION",
						"64587");
	}

	public POS_GUI_I057(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I057.",1);
		TreeMap<String, String> map2 = new TreeMap<String, String>();
		map2.put("Location *", "D:");
		map2.put("Name *", "Local D Location");
		ContentLoc.accessContentLoc().registerContentLoaction("san", map2, 1);
		/** Now Schedule File **/
		System.out.println("The aprt of the life is  "+SuiteUtility.accessSuiteUtility().getLocalTestStreamPath() + "/MXF/10 minutes.mxf");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getLocalTestStreamPath()
				+ "/MXF/10 minutes.mxf", "Material eXchange Format (MXF) Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		int flag=0;
		TreeMap<String, TreeMap<String,String>> map= new TreeMap<String, TreeMap<String,String>>();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "File Info");
		if(map.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("File Format")).equals("MXF") && 
					(map.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("File Size")).equals("3.07 MB (3,215,848 bytes)") ||
					map.get("File Info").get(SuiteUtility.accessSuiteUtility().getValue("File Size")).equals("3.07 MB (32,15,848 bytes)"))){
			flag+=1;	
		}
		map.clear();
		map=MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
		if(map.get("Task Information").get(SuiteUtility.accessSuiteUtility().getValue("Priority")).equals(SuiteUtility.accessSuiteUtility().getValue("Normal")) 
				&& map.get("Task Information").get(SuiteUtility.accessSuiteUtility().getValue("Test Plan")).equals("Material eXchange Format (MXF) Test Plan   Level: 3 (Full Decoding)") ){
			flag+=1;	
		}
		TreeMap<String, Multimap<String, TreeMap<String,String>>> map1= new TreeMap<String, Multimap<String, TreeMap<String,String>>>();
		map1=MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf");
		System.out.println("The Value under the File Structure is   "+map1);
		if(!map1.isEmpty()){
			flag+=1;
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | TestCase ] :   Baton shows relevant information in the file preview tab if user schedule any stream from local content location. ............."
						+ " .. ", 1, "EQ", flag, 3);	
	}





	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I057 ..... ",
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
