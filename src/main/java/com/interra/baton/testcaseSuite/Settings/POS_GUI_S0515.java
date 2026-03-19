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

public class POS_GUI_S0515 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the EBU codes are  displayed in the VR if the column is added to Current columns in the report template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0515");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0515(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0515.", 1);
		/**
		 * Navigate to Report Templates.
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		/**
		 * Open Baton Default Report Template.
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");
		/**
		 * Click on Errors.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().contains("Errors") && null != elem.getAttribute("class")
					&& elem.getAttribute("class").contains("dijitTabContent")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Errors. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on Edit Button.
		 */
		Browser.getBrowserInstance().delay(2);

		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1, "EQ", out, 1);
		/**
		 * Click on EBU Code from Available Columns.
		 */
		Browser.getBrowserInstance().delay(3);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("p",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (elem.getText().trim().equals("EBU Code")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on EBU Codes. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Click on the forward arrow to move EBU Code from available to current column.
		 */
		Browser.getBrowserInstance().delay(1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("move-right")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Forward Arrow.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(2);
				break;
			}
		}
		/**
		 * Click on Save Button.
		 */

		int save = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Save Button.", 1, "EQ", save, 1);

		Navigator.navigateTo("TASKS");
		/**
		 * Edit the user preferences
		 */
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Show EBU Codes", new String[] { "ON", "CheckBox" });
		innerMap2.put("Report Template", new String[] { "Baton Default Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		/**
		 * Schedule File for verification.
		 */
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/FreezeFrameStreams/GeneratedStreams/FFflwr.m2v";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/**
		 * Open VR Report.
		 */
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("FFflwr.m2v");
		/**
		 * Get Error Data and Verify EBU Codes in Error Tab.
		 */
		Browser.getBrowserInstance().delay(2);
		HashMap<String, String> data1 = new HashMap<String, String>();
		data1.put("synopsis", "Some pixels are Out-of-Gamut.");
		data1.put("nodename", "MPEG2 Video");
		HashMap<String, HashMap<String, String>> map1 = VerificationReport.accessVerificationReport()
				.getSpecificErrorDetails(data1);
		TLM.accessTLM().addReport("[REPORT | Testcase] : New error windows data : " + map1, 1);
		if (map1.get("OtherDetails").get("EBU Code").contains("0051B")) {
			TLM.accessTLM().addReport("[REPORT | Testcase] : EBU codes are displayed in the Verification report", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : EBU codes are displayed in the Verification report.", 1,
					"EQ", 0, 1);
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**
		 * Navigate back to Report Template.
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		/**
		 * Delete the modified report Template.
		 */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Baton Default Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		/**
		 * Restore Deleted Report Template.
		 */
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0515.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Show EBU Codes", new String[] { "OFF", "CheckBox" });
		innerMap2.put("Report Template", new String[] { "Detailed Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);

	}
}