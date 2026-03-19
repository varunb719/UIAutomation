package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J246 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that,  �Delete All Recently Aborted Tasks� task is able to delete all the tasks from recent tasks page, which has aborted");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J246");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J246(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J246.", 1);

		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/AAC/GeneratedStreams/AACSSR22050",
				"Video Test Plan", "null");

		Browser.getBrowserInstance().delay(10);

		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel",
				"General eXchange Format (GXF) Test Plan", "null");

		// To abort running tasks.
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");

		int flag = 0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("src") && elm.getAttribute("src").contains("status_aborted.svg")) {
				flag = 1;
				break;
			}
		}

		System.out.println("VALUE OF FLAG IS :::: " + flag);

		MonitorTask.accessMonitorTask().adminAction("Delete All Aborted Tasks");

		int flag1 = 0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elm.getAttribute("src") && elm.getAttribute("src").contains("status_aborted.svg")) {
				flag1 = 1;
			}
		}

		System.out.println("VALUE OF FLAG 11111 IS :::: " + flag1);

		this.objBrowser.objTLM.addReport(" [ REPORT | POS_GUI_J246 ] : All the Aborted tasks successfully deleted from the tasks page ..... ", 1, "EQ", (flag == 1 && flag1 == 0) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J246.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}