package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J094 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that �Tasks in Progress� tab is working fine and the progress and duration field updates at each point.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J094, POS_GUI_J095");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J094(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J094.", 1);

		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
		TreeMap<String, ArrayList<String>> RemoveColumn = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> ColumnsToRemove = new ArrayList<String>();
		ColumnsToRemove.add("Progress");
		RemoveColumn.put("ADD", ColumnsToRemove);
		MonitorTask.accessMonitorTask().AddRemoveColumns(RemoveColumn, "apply");

		Folders.accessFolders().scheduleTask(
				SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + "/GXF/Foxtel/3737711.gxf",
				"Global Test Plan", "null");

		Browser.getBrowserInstance().delay(10);

		// To check in the All tasks and Tasks in progress page.
		String duration = null;
		String progress = null;

		WebUtility.accessWebUtility().refreshBrowser();

		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("All Tasks");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elm.getText().contains("3737711.gxf")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", elm)) {
					if (elem.getTagName().equals("div") && elem.getAttribute("class").contains("DurationText")) {
						duration = elem.getText();
					}
//					if (elem.getTagName().equals("img") && elem.getAttribute("src").contains("progress")) {
//						Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
//						action.moveToElement(elem).build().perform();
//						progress = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
//					}
				}
			}
		}
		
		WebElement progressElem = MonitorTaskOR.getElement("PROGRESS_IMAGE");
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.moveToElement(progressElem).build().perform();
		progress = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);

		System.out.println("DURATION " + duration + "Progress" + progress);

		WebUtility.accessWebUtility().refreshBrowser();

		String duration1 = null;
		String progress1 = null;
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elm.getText().contains("3737711.gxf")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", elm)) {
					if (elem.getTagName().equals("div") && elem.getAttribute("class").contains("DurationText")) {
						duration1 = elem.getText();
					}
//					if (elem.getTagName().equals("img") && elem.getAttribute("src").contains("progress")) {
//						Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
//						action.moveToElement(elem).build().perform();
//						progress1 = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
//					}
				}
			}//
		}
		WebElement progressElem1 = MonitorTaskOR.getElement("PROGRESS_IMAGE");
		action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.moveToElement(progressElem1).build().perform();
		progress1 = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);

		System.out.println("DURATION1 " + duration1 + "Progress1" + progress1);

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Tasks in progress and duration status successfully found to be updated at regular interval on All tasks page ......", 1, "EQ", (duration != duration1) && (progress != progress1) ? 1 : 0,
				1);


		String duration2 = null;
		String progress2 = null;
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Progress");
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Progress");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elm.getText().contains("3737711.gxf")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", elm)) {
					if (elem.getTagName().equals("div") && elem.getAttribute("class").contains("DurationText")) {
						duration2 = elem.getText();
					}
//					if (elem.getTagName().equals("img") && elem.getAttribute("src").contains("progress")) {
//						Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
//						action.moveToElement(elem).build().perform();
//						progress2 = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
//					}
				}
			}
		}
		WebElement progressElem2 = MonitorTaskOR.getElement("PROGRESS_IMAGE");
		action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.moveToElement(progressElem2).build().perform();
		progress2 = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);

		System.out.println("DURATION2 " + duration2 + "Progress2" + progress2);

		WebUtility.accessWebUtility().refreshBrowser();

		String duration3 = null;
		String progress3 = null;
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elm.getText().contains("3737711.gxf")) {
				for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", elm)) {
					if (elem.getTagName().equals("div") && elem.getAttribute("class").contains("DurationText")) {
						duration3 = elem.getText();
					}
//					if (elem.getTagName().equals("img") && elem.getAttribute("src").contains("progress")) {
//						Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
//						action.moveToElement(elem).build().perform();
//						progress3 = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
//					}
				}
			}
		}
		WebElement progressElem3 = MonitorTaskOR.getElement("PROGRESS_IMAGE");
	    action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.moveToElement(progressElem3).build().perform();
		progress3 = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);

		System.out.println("DURATION3 " + duration3 + "Progress3" + progress3);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Tasks in progress and duration status successfully found to be updated at regular interval.......", 1, "EQ", (duration2 != duration3) && (progress2 != progress3) ? 1 : 0,
				1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J094", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}