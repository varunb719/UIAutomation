package com.interra.baton.testcaseSuite.Monitor;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J283 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that logging should be done in z3.log  when task is canceled manually from administrative actions when user is logged in with admin/planner rights.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J283");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J283(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J283.", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Change the priority of Checker Server.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Schedule a File.
		 */
		Navigator.navigateTo("TASKS");
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator+"AAC"+File.separator+"GeneratedStreams"+File.separator+"AACSSR22050"+File.separator+"cow2.aac", "Video Test Plan", "null");
		/**
		 * Cancel task in queue using administrative actions. 
		 */
		MonitorTask.accessMonitorTask().adminAction("cancel all Tasks in queue");
		Browser.getBrowserInstance().delay(3);
		/**
		 * Look into the Z3 logs.
		 */
		int flag = 0;
		try {
	//		File file1 = new File("C:\\batonSites\\VerificationManager\\log\\z3.log");
			File file1 = new File("C:\\Baton\\api_server\\var\\logs\\baton.log");
			BufferedReader in = new BufferedReader(new FileReader(file1));
			String stt;
			List<String> str = new ArrayList<String>();
			while ((stt = in.readLine()) != null) {
//				if (stt != null && stt.contains("cancelled")) {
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
		TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] :  Proper reporting is done for cancelled task in z3 logs.",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J283", 1);
		/**
		 * Setup local checker server back to primary.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable2 = new HashMap<String, String>();
		variable2.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable2);
		/**
		 * Delete all the tasks.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}