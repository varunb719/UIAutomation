
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0904 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify for DV, ProRes, Cineform streams GOP length is equal to no. of frames.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0904");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public TP_A_0904(Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0904", 1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1499");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);

		//Testplan.accessTestplan().selectTestplanSection("Video Description");
		/** Open Test Plan */
		Testplan.accessTestplan().openTestplan("TestPlanFromScratch1499");
		
		/** Navigate to Video Description>> Average GOP length */
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		HashMap<String, HashMap<String,HashMap<String,String>>> data4 = new HashMap<String, HashMap<String,HashMap<String,String>>>();
		HashMap<String,HashMap<String,String>> GOP = new HashMap<String,HashMap<String,String>>();
		HashMap<String,String> Option2 = new HashMap<String,String>();	
		
		/** To Check GOP structure during the audio*/
//		Option2.put("checkbox", "on");
//		Option2.put("more than", "5");
//		GOP.put("GOP Count", Option2);
//					
//		data4.put("Check", GOP);
//		Testplan.accessTestplan().editRestrictionPane("GOP Structure", data4);
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Testplan.accessTestplan().clickOnCheckName("GOP Structure");
		TestplanNew.accessTestplanNew().setLogForFeature("GOP Structure");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("GOP Count");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("GOP Count");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		ArrayList<WebElement> elem1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("GOPCount");
		WebUtilityNew.accessWebUtilityNew().setElementText(elem1.get(0), "5");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		String PathForScheduling = SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+ "/StreamsForQualityChecks/InternallyGenerated/VideoQualityChecks/Flashiness/epilepsy.m2v";

		
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("TestPlanFromScratch1499");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(PathForScheduling);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("epilepsy.m2v");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");

		int flag = 0;
		ElementParser parser1 = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb3 = parser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb3)) {
			
			// The Average length of the GOP does not match the specified criteria.
			if (elem.getText() != null && elem.getText().equals("The total number of GOPs present in the video is 113. Specified criteria: Report as Serious if  'GOP Count'  more than 5.")) {
				flag = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TESTCASE  ] :The GOP structure Issue detected", 1, "EQ", flag, 1);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		/******** TP_A_0659 ***********/

		String ReportName = "Detailed Report";
		ReportTemplates.accessReportTemplates().openReportTemplate(ReportName);
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("CHECKBOXTREE_REPORTTEMPLATE")
				.getElementObj();
		Browser.getBrowserInstance().delay(2);

		WebUtility.accessWebUtility().editFormElementForLabel(wb1, "Video Description Errors", "CheckBox", "OFF",
				"Forward");

		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Map<String, ArrayList<String>> windowdata_afterdisable = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("epilepsy.m2v");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");

		int flag1 = 1;
		ElementParser parser2 = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement wb4 = parser2.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb4)) {
			if (elem.getText() != null && elem.getText().equals("The total number of GOPs present in the video does not match the specified criteria.")) {
				flag1 = 0;
				break;
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TESTCASE  ] : The GOP structure not found after disabling the check of Video Quality Error from report template",
				1, "EQ", flag1, 1);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata_afterdisable);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(
				" [ MESS | cleanState ] : Execution initiated for TP_A_0904 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1499");
		AdminBaton=SuiteUtility.accessSuiteUtility().GetBatonObject("admin","admin");
//		Object object = null;
//		Vector para = new Vector();
//		para.addElement("TestPlanFromScratch1499");
//		try {
//			object = AdminBaton.execute("Planner.TestPlans.remove", para);
//			if (object.toString().equals("true")) {
//				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing TestPlanFromScratch1499 ......", 1, "EQ",
//						1, 1);
//			} else {
//				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing TestPlanFromScratch1499......", 1, "EQ",
//						0, 1);
//			}
//		} catch (Exception e) {
//			e.printStackTrace();
//		}
		// Enable the Check
		String ReportName = "Detailed Report";
		ReportTemplates.accessReportTemplates().openReportTemplate(ReportName);
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		WebElement wb1 = ElementParser.accessParser().processElementAsForm("CHECKBOXTREE_REPORTTEMPLATE")
				.getElementObj();
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().editFormElementForLabel(wb1, "Video Description Errors", "CheckBox", "ON", "Forward");
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);


	}
}