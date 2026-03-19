package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J197 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that User Column Should Also Available on Task in Queue page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J197");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_J197(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J197.", 1);

        MonitorTask.accessMonitorTask().selectoptionfromTaskDropDown("Tasks in Queue");

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("User");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();

		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");

		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
		
		Map<String, String> map = new HashMap<String, String>();
		String key = null;
		String val = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")) {
				key = elm.getText();
			}
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-User")) {
				val = elm.getText();
			}
			if (null != key && null != val) {
				map.put(key, val);
			}
		}

		System.out.println("MAP GOT IS " + map);
		
		int flag = 0;
		if(map.get("cow2.aac").contains("Administrator")){
			flag++;
		}
		
		System.out.println("FLAG VALUE " + flag);
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J197 ] :  An Option to Display the name of User Who Submitted the Job on All Tasks Page successfully displayed.... � ..........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J197.", 1);
		
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable2 = new HashMap<String,String>(); 
		variable2.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable2);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		}
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}