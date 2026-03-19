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
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J317 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that “Pending” status will appear if Review required flag is enabled and user has not reviewed it.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J317");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J317(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J317", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		
		MonitorTask.accessMonitorTask().AddRemoveColumnUsingXpath("Review Status", 1);
		/**
		 * Copy a test plan
		 */
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "Test Global Test Plan J317", "OK");
		Browser.getBrowserInstance().delay(8);
		Testplan.accessTestplan().openTestplan("Test Global Test Plan J317");
		/**
		 * Click on Review Report under Test Plan Settings.
		 */
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		outer : for (WebElement elem : ElementParser.accessParser().getListOfElements("td", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").equals("restrictionCell") && null != elem.getAttribute("id") && elem.getAttribute("id").equals("ReviewRequired")) {
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if(ele.getTagName().equals("input") && null != ele.getAttribute("type") && ele.getAttribute("type").equals("checkbox")) {
						TLM.accessTLM().addReport("[REPORT | executeTEstcase] : clicked on Review Report under Test Plan Settings. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						if(ele.getAttribute("aria-checked") != null && ele.getAttribute("aria-checked").equals("false")) {
							TLM.accessTLM().addReport("[REPORT | executeTestcase] : clicked on Review Report again under Test Plan Settings. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						}
						
						break outer;
					}
				}
			}
		}
		/**
		 * Click on Save Changes.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_DESCRIPTION_BUTTONPANEL").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("saveChangesButton") && elem.getAttribute("value").equals("Save Changes")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on save changes button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Navigator.navigateTo("TASKS");
		/**
		 * 
		 * Schedule a file.
		 */
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Test Global Test Plan J317");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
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
		 * Check for Review Pending.
		 */
		int labelDisplay = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			Browser.getBrowserInstance().delay(2);
			if(null != elem.getAttribute("src")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : src attribute of element : "+elem.getAttribute("src").trim(), 1);
			}
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("review_Pending.svg")) {
				if (elem.isDisplayed()) {
					labelDisplay = 1;
					break;
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Review Pending label is displayed.", 1, "EQ",
				labelDisplay, 1);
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
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J317", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Delete the test plan created (Test Global Test Plan J317)
		 */
		Vector testplan = new Vector();
		testplan.add("Test Global Test Plan J317");
		try {
			AdminBaton.execute("Planner.TestPlans.remove", testplan);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
