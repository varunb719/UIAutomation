package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0556 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	LinkedHashMap<String, String> map;
	private XmlRpcClient AdminBaton;


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the tasks are cleaned if user initiates the cleanup manually also verify that the health alerts are removed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0556");
		attributeMap.put("SVN_REVISION","72645");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0556 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0556 ...", 1);

		LinkedHashMap<String, String> map = new LinkedHashMap<String, String>();
		map.put("Start removing tasks when task count is more than (Hard cleanup limit)", "10");
		map.put("Number of tasks to retain (Soft cleanup limit)*", "9");
		Others.accessOthers().taskCleanUp(map);
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"/AAC/ConformanceBitStreams/ADIF_SBR";

		//To schedule more than 9 files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(120);
		String previous = objBrowser.getDriverInstance().getWindowHandle();
		//To go to the Baton Health Page.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		
		int flag = 0;
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");	
		for (String str : list) {
			if (str.contains(
					"Soft cleanup limit of tasks exceeded. Click here to rectify the problem")) {
				flag= 1;
				break;
			}
		}
		
		if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : System alerts found in the baton health page for soft cleanup  ... ",
				1, "EQ", flag, 1);
		
		//To initiate cleanup.
		Others.accessOthers().initiateCleanUp("Task Cleanup");
		String previous1 = objBrowser.getDriverInstance().getWindowHandle();
		//Check if the warning is removed.
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		
		int flag1 = 0;
		ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");	
		for (String str : list1) {
			if (str.contains(
					"Soft cleanup limit of tasks exceeded. Click here to rectify the problem.")) {
				flag1 = 1;
				break;
			}
		}
		if(!previous1.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : System alerts removed in the baton health page after initiating cleanup ... ",
				1, "EQ", flag1, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0556.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}
}