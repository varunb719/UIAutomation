package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J218 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in Baton, when tasks in queue, a �Change Priority� button is added up in the GUI ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J218, POS_GUI_J227");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J218(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J218.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		
		System.out.println("LOCAL ::: " + Localchecker);

		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");

	//	MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
	//	Navigator.navigateTo("Tasks in Queue");
		//To select the task
		try {
			ArrayList<String> list = new ArrayList<String>();
			list.add("cow2.aac");
			MonitorTask.accessMonitorTask().changePriorityOfTaskInQueue(list, "Change Priority", "High");
			String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
			System.out.println(toaster);
			TLM.accessTLM().addReport(
					" [ REPORT | POS_GUI_J218 ] :  Change in priority option found to be correctly working .............",
					1, "EQ", (toaster.contains("Priority changed for 1 task(s).")) ? 1 : 0, 1);
		} 
		catch (Exception e) {
			System.out.println("Priority cannot be changed !!!!!!!");
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J218.", 1);
		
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