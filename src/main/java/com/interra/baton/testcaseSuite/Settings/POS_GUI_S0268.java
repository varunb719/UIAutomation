package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0268 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that if Default Compact Report Template is Chosen as Report Template then only Summary Page Should be Displayed in Html Reports.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0268");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0268(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0268 ..... ", 1);
		/**
		 * Delete all tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		ReportTemplates.accessReportTemplates().ImportReportTemplate("Baton Compact Report",false);
		/**
		 * Change Setting of Report Template in My Preferences.
		 */
		Navigator.navigateTo("TASKS");
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Report Template", new String[] { "Baton Compact Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		/**
		 * Refresh Browser once.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		/**
		 * Schedule a File.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams
				.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MXF/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for Task to get Finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("10 minutes.mxf");
		/**
		 * Verify if Errors tab is present.
		 */
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
			try {
				if (elem.getAttribute("title").equals("Errors") && elem.isDisplayed()) {
					flag = 1;
					break;
				}
			} catch (Exception e) {
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Errors tab is not present in the Flat View of Report. ",
				1, "EQ", flag, 0);
		/**
		 * Verify if Info tab is present.
		 */
		flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("VR_RIGHT_TAB").getElementObj())) {
			try {
				if (elem.getAttribute("title").equals("Info") && elem.isDisplayed()) {
					flag = 1;
					break;
				}
			} catch (Exception e) {
			}
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Info tab is not present in the Baton Compact View of Report. ", 1, "EQ",
				flag, 0);
		/**
		 * Close the Verification REport.
		 */
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(3);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0268 . ", 1);
		/**
		 * Delete All Tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Change the Preferences to Detailed Report.
		 */
		Navigator.navigateTo("TASKS");
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Report Template", new String[] { "Detailed Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}
}
