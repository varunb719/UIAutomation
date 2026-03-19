package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J238 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 'Task Source' column is available for manually scheduled stream in 'Task in Progress' page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J238");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J238(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J238.", 1);

        MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks in Progress");

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Task Source");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		
        String Path = SuiteUtility.accessSuiteUtility().getFTPLocation();
		Folders.accessFolders().scheduleTask(Path + "TestStreams/LargeStream", "General eXchange Format (GXF) Test Plan" ,"Normal");
		
		
		// To get the list of the task and user
        MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks in Progress");

		Map<String, String> map = new HashMap<String, String>();
		String key = null;
		String val = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")) {
				key = elm.getText();
			}
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-TaskSource")) {
				val = elm.getText();
			}
			if (null != key && null != val) {
				map.put(key, val);
			}
		}

		System.out.println("MAP GOT IS " + map);
		
		int flag = 0;
		if(map.get("296163103.gxf").contains("Manual")){
			flag++;
		}
		
		System.out.println("FLAG VALUE " + flag);
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J238 ] : Task source for the task successfully shown in the tasks in queue page........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J238.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}