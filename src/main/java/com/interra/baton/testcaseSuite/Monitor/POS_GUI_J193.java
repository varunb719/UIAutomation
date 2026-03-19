package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.controller.TRM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J193 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that their is an Option to Display the name of User Who Submitted the Job on All Tasks Page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J193");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J193(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J193.", 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Browser.getBrowserInstance().delay(10);

		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("User");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		Browser.getBrowserInstance().delay(3);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("user", "user");
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		Browser.getBrowserInstance().delay(3);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("planner", "planner");
		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/13033b03.mp3", "Audio Test Plan",
				"none");

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		Browser.getBrowserInstance().delay(3);

		// To get the list of the task and user
		Navigator.navigateTo("PLANNER");
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");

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
		if(map.get("Main Hoon Don.mp3").equalsIgnoreCase("User")){
			flag++;
		}
		if(map.get("Err_Omkara.mp3").equalsIgnoreCase("Administrator")){
			flag++;
		}
		if(map.get("13033b03.mp3").equalsIgnoreCase("Test Plan Manager")){
			flag++;
		}

		System.out.println("FLAG VALUE " + flag);
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J193 ] :  An Option to Display the name of User Who Submitted the Job on All Tasks Page successfully displayed.... � ..........",
				1, "EQ", flag, 3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J193.", 1);
		TRM.BatonToken = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}