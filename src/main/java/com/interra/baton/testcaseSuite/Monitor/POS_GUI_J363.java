package com.interra.baton.testcaseSuite.Monitor;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J363 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Baton shows the Task ID of tasks if user has only kept 'Task ID field at 'Available Columns' of 'Configure Column' dialog.");
		attributeMap.put("JIRA_ID", "BTN-32919");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J363");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J363(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J363", 1);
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
		 * Open Configure Columns.
		 */
		MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
		Browser.getBrowserInstance().delay(2);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("ul", popup)) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("gridSettingsRightUL")) {
				for(WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().equals("p")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Moving "+ele.getText()+" from current Column to Available columns", 1,
								"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(ele), 1);
						/**
						 * Click on the arrow button to move selected column to the current
						 * column lust.
						 */
						for (WebElement element : ElementParser.accessParser().getListOfElements("div", popup)) {
							if (element.isDisplayed() && null != element.getAttribute("class")
									&& element.getAttribute("class").contains("task_left_move")) {
								TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
										WebUtilityNew.accessWebUtilityNew().clickElement(element), 1);
								break;
							}
						}
						Browser.getBrowserInstance().delay(2);
					}
				}
			}
		}
		/**
		 * Move Task Id from Available Column to Current Column.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p", popup)) {
			if (elem.getText().equals("Task Id")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Task ID on left Column.", 1,
						"EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on the arrow button to move selected column to the current
		 * column list.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (elem.isDisplayed() && null != elem.getAttribute("class")
					&& elem.getAttribute("class").contains("task_right_move")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ] : Clicked on Arrow Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Click on Apply Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("apply")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Apply")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Apply Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		/**
		 * Check for number of columns in table of tasks page.
		 */
		int count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("column")) {
				count ++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Only Taskid is visible as only 4 columns are present. (Checkbox, Serial num, TaskID, Preview.)", 1, "EQ", count, 4);
		Navigator.navigateTo("TASKS");
		/**
		 * 
		 * Schedule a file.
		 */
		String largeTaskId = null;
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			largeTaskId = (String) AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Refresh Browser once.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Check for Task ID.
		 */
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (elem.getText().trim().equals(largeTaskId)) {
					flag = 1;
					break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] :Correct Task Id for scheduled file is displayed.", 1, "EQ",
				flag, 1);
		/**
		 * Open Configure Columns.
		 */
		MonitorTask.accessMonitorTask().restoreDefaults();
		Browser.getBrowserInstance().delay(2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J363", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Restore default column on tasks page if exception occurs.
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Open Configure Columns.
		 */
		MonitorTask.accessMonitorTask().ClickOnConfigureColumn();
		Browser.getBrowserInstance().delay(2);
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		/**
		 * Click on Apply Button.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup1)) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("restoreDefaults")
					&& null != elem.getAttribute("value") && elem.getAttribute("value").equals("Restore Defaults")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Restore Defaults Button. ", 1, "EQ",
						WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
				break;
			}
		}
	}
}
