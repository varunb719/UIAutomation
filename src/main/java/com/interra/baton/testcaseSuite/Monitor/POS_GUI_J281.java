package com.interra.baton.testcaseSuite.Monitor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J281 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that  Logging should be done in z3.log for any canceled job when user is logged in with admin/planner rights.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J281");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J281(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J281.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();

		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac", "Video Test Plan", "null");

		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabel(wb, "cow2.aac", "CheckBox", "ON", "Backward");

		WebUtility.accessWebUtility().selectPopupFormButton(wb, "cancelbtn");
		
		WebUtility.accessWebUtility().selectPopupFormButton(SuiteUtility.accessSuiteUtility().getBatonPopup(), "OK");


		int flag = 0;
		try {
//			File file1 = new File("C:\\batonSites\\VerificationManager\\log\\z3.log");
			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\baton.log");
			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
				if (stt != null && stt.contains("TaskCancelled")) {
					str.add(stt);
				}
			}
			for (int i = 0; i < str.size(); i++) {
				if (str.get(i).contains("cow2.aac") ||  str.get(i).contains("TaskCancelled")) {
					flag = 1;
				}
			}
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
		
		System.out.println("Flag value is :::: " + flag);

		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J281 ] :  Task source for the task successfully shown in the tasks in queue page..........",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J281", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable2 = new HashMap<String, String>();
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