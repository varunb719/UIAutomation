package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J023 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "To verify the correctness of �No. of Tasks � that are shown on the Tasks page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J023");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J023(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J023.", 1);

		// To schedule a file.
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams//MP3";

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		Browser.getBrowserInstance().delay(8);
		Navigator.navigateTo("TASKS");
		// To go to the

//		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");

		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		String before = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (null != elm.getAttribute("name") && elm.getAttribute("name").contains("Total")) {
				before = elm.getText();
				break;
			}
		}

		System.out.println("BEFORE :::::: " + before);

		String files[] = new String[] { "ABC", "ABC.mxf" };
		MonitorTask.accessMonitorTask().deleteTask(files, 1);
		Browser.getBrowserInstance().delay(8);
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		String after = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (null != elm.getAttribute("name") && elm.getAttribute("name").contains("Total")) {
				after = elm.getText();
				break;
			}
		}

		System.out.println("AFTER :::::: " + after);
		Browser.getBrowserInstance().delay(5);

		TLM.accessTLM().addReport(" Correct total no. of tasks found to be displayed on the task page .........", 1,
				"EQ", (Integer.parseInt(before) - Integer.parseInt(after)), 2);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J023.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}