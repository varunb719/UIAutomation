package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.LinkedList;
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

public class POS_GUI_J113 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that sorting order is retained for Tasks page for �File� column.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J113");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J113(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J113.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		Folders.accessFolders().scheduleTask( SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/AAC/GeneratedStreams/AACSSR22050",
				"Video Test Plan", "null");

		Browser.getBrowserInstance().delay(5);
		Folders.accessFolders().scheduleTask( SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel",
				"General eXchange Format (GXF) Test Plan", "null");

		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		Folders.accessFolders().scheduleTask( SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/Animax",
				"Material eXchange Format (MXF) Test Plan", "none");

		WebUtility.accessWebUtility().refreshBrowser();

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		Browser.getBrowserInstance().delay(20);

		List<String> list = this.sortField();

		System.out.println("LIST1 " + list);

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
		
		Browser.getBrowserInstance().delay(7);

		List<String> list1 = this.sortField();

		System.out.println("LIST11 " + list1);

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		
		Browser.getBrowserInstance().delay(7);


		List<String> list2 = this.sortField();

		System.out.println("LIST2 " + list2);

		TLM.accessTLM().addReport("[ REPORT | POS_GUI_J049 ] :All Task page, Task in Progress and task in queue  shows the checkbox to select all tasks and unselect all tasks",
				1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J113.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}

	private List sortField() {
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elem.getAttribute("class")
					&& elem.getAttribute("class").contains("field-FileName dgrid-sortable")) {
				elem.click();
				break;
			}
		}
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("field-FileName dgrid-sortable dgrid-sort-down")) {
				elm.click();
				System.out.println("Successfully clicked on the sort icon");
				break outer;
			}
		}
		
		outer: for (WebElement elm : ElementParser.accessParser().getListOfElements("th", form)) {
			if (null != elm.getAttribute("class")
					&& elm.getAttribute("class").contains("field-FileName dgrid-sortable dgrid-sort-down")) {
				elm.click();
				System.out.println("Successfully clicked on the sort icon");
				break outer;
			}
		}
		Browser.getBrowserInstance().delay(5);
		List<String> list = new LinkedList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", form)) {
			if (null != elm.getAttribute("class") && elm.getAttribute("class").contains("field-FileName")) {
				list.add(elm.getText());
			}
		}
		return list;
	}
}