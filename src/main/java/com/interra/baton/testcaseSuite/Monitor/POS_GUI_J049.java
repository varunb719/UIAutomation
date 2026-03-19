package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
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

public class POS_GUI_J049 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that All Task page, Task in Progress and task in queue  shows the checkbox to select all tasks and unselect all tasks ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J049");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J049(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J049.", 1);
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/AAC/GeneratedStreams/AACSSR22050","Video Test Plan", "null");
		// To go to the All tasks page.
		int flag = 0;
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		/*Click on HOme drop down button*/
		Browser.getBrowserInstance().delay(3);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
				"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
			if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
			}
		}
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elm.getAttribute("class").contains("dgrid-selector")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input", elm)) {
					elem.click();
					flag = 1;
					break outer;
				}
			}
		}
		// To check in the task in progress page.
		int flag1 = 0;
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elm.getAttribute("class").contains("dgrid-selector")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input", elm)) {
					elem.click();
					flag1 = 1;
					break outer;
				}
			}
		}
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Folders.accessFolders().scheduleTask( SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel",
				"General eXchange Format (GXF) Test Plan", "null");
		WebUtility.accessWebUtility().refreshBrowser();
		// To check in the tasks in queue page
		int flag2 = 0;
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (elm.getAttribute("class").contains("dgrid-selector")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("input", elm)) {
					elem.click();
					flag2 = 1;
					break outer;
				}
			}
		}
		TLM.accessTLM().addReport("[ REPORT | POS_GUI_J049 ] :All Task page, Task in Progress and task in queue  shows the checkbox to select all "
				+ "tasks and unselect all tasks", 1, "EQ",(flag == 1 && flag1 == 1 && flag2 == 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J049.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}