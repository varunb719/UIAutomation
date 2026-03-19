package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0519 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that EBU code column is not displayed in the report if it is not added in Report Template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0519");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0519(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0519.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Navigate to Report Templates.
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		/**
		 * Delete the modified report Template.
		 */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		/**
		 * Restore Deleted Report Template.
		 */
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
		Navigator.navigateTo("TASKS");
		/**
		 * Edit the user preferences
		 */
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Show EBU Codes", new String[] { "ON", "CheckBox" });
		innerMap2.put("Report Template", new String[] { "Detailed Report", "DropDownMenuForm" });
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
			TLM.accessTLM().addReport("[REPORT | Testcase] : EBU code (0051B) are displayed initially in the Verification report", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | Testcase] : EBU code ((0051B)) are displayed initially in the Verification report.", 1,
					"EQ", 0, 1);
		}
		/**
		 * Open Errors Tab.
		 */
		int flag =0;
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("0051B") && elem.isDisplayed()) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[Report | Testcase] : EBU Code is shown as column in the Error Table.", 1, "EQ", flag , 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**
		 * Open Detailed Report Template.
		 */
		Browser.getBrowserInstance().delay(5);
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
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
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Edit Button. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		int out = WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Edit Button.", 1,
				"EQ", out, 1);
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
		 * Click on the left arrow to move EBU Code from available to current
		 * column.
		 */
		Browser.getBrowserInstance().delay(1);
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
//				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
//			if (null != elem.getAttribute("src") && elem.getAttribute("src").contains("move-left")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Left Arrow.", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		WebElement leftArrow = CommonUtility.getElement("LEFT_Arrow");
		WebUtility.accessWebUtility().clickElement(leftArrow);
		/**
		 * Click on Save Button.
		 */
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if (elem.getText().trim().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		int save = WebUtility.accessWebUtility().selectFormButton(null, "Save");
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : 'Clicked On Save Button.", 1,
				"EQ", save, 1);
		Navigator.navigateTo("TASKS");
		/**
		 * Open VR Report.
		 */
		windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("FFflwr.m2v");
		/**
		 * Get Error Data and Verify EBU Codes in Error Tab.
		 */
//		Browser.getBrowserInstance().delay(2);
//		data1 = new HashMap<String, String>();
//		data1.put("synopsis", "Some pixels are Out-of-Gamut.");
//		data1.put("nodename", "MPEG2 Video");
//		map1 = VerificationReport.accessVerificationReport()
//				.getSpecificErrorDetails(data1);
//		TLM.accessTLM().addReport("[REPORT | Testcase] : New error windows data : " + map1, 1);
//		if (map1.get("OtherDetails").get("EBU Code").contains("0051B")) {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : EBU codes are displayed in the Verification report", 1,
//					"EQ", 0, 1);
//		} else {
//			TLM.accessTLM().addReport("[REPORT | Testcase] : EBU codes are not displayed in the Verification report.", 1,
//					"EQ", 1, 1);
//		}
		/**
		 * Open Errors Tab.
		 */
		flag =0;
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().trim().equals("0051B") && elem.isDisplayed()) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[Report | Testcase] : EBU Code is not shown as column in the Error Table.", 1, "EQ", flag , 0);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**
		 * Navigate back to Report Template.
		 */
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		/**
		 * Delete the modified report Template.
		 */
		array = new ArrayList<String>();
		array.add("Detailed Report");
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
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0519.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Show EBU Codes", new String[] { "OFF", "CheckBox" });
		innerMap2.put("Report Template", new String[] { "Detailed Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);

	}
}