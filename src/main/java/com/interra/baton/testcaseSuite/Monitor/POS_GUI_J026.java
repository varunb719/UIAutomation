package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J026 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "To verify that application have drop down for tasks per page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J026");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_J026(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J026.", 1);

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

		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"//AAC//ConformanceBitStreams//aac_lc";

		//To schedule more than 9 files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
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

		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("All Tasks");
		
		WebUtility.accessWebUtility().refreshBrowser();

		List<String> list = this.getTasksName();

		this.pageNavigation("dgrid-next dgrid-page-link");

		List<String> list1 = this.getTasksName();

		System.out.println("0" + list);
		System.out.println("1" + list1);

		int flag = 0;
		if (list.equals(list1)) {
			flag++;
		}

		this.objBrowser.objTLM.addReport(
				" [ REPORT | POS_GUI_J026  ] : Page Navigation at footer is working correctly at Tasks inQueue page ........ ",
				1, "EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J026.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	private List<String> getTasksName() {

		List<String> list = new ArrayList<String>();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").contains("FileNameLink")) {
				list.add(elem.getText());
			}
		}
		return list;
	}

	private void pageNavigation(String str) {

		ElementParser parser = ElementParser.accessParser().processElementAsForm("TASK_FOOTER");
		WebElement wb2 = parser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", wb2)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals(str)
					&& elem.getAttribute("tabindex").equals("0")) {
				elem.click();
				break;
			}
		}
	}
}
