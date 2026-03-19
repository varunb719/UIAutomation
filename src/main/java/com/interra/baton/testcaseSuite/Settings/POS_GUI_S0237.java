package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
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


public class POS_GUI_S0237 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","< Verify that Flat view report is shown properly for the stream which has multiple audio/video essences.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0237");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0237(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0237 ..... ",1);
		/**
		 * Delete all tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Navigate to Planner and further to report template.
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("Flat View Report");
		/**
		 * Navigate to Errors tab and click on to include thumbnail. 
		 */
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("ON");
		insidemap.put("Show Error Comments",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Flat View Report", map);
		/**
		 * Change Setting of Report Template in My Preferences.
		 */
		Navigator.navigateTo("TASKS");
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Report Template", new String[] { "Flat View Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
		/**
		 * Refresh Browser once.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		/**
		 * Schedule a File.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams"+"/MXF"+"/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,	1);
			return;
		}
		/**
		 * Wait for Task to get Finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		Map<String, ArrayList<String>> windowdata =  VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/**
		 * Start Review to add error comment. 
		 */
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		/**
		 * Click on Errors.
		 */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/**
		 * Click on to comment on error.
		 */
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (elem.getText().contains("Stream is analyzed with ITU-R BT.1702 2018 (v1.0) algorithm and low sensitivity")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Description to open popup. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				WebElement innerpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				if (innerpopup == null) {
					TLM.accessTLM().addReport(
							"[MESS | executeTestcase] : Popup could not be found. Error could not be ignored. Hence, test case execution stopped.",
							1);
					return;
				}
				for (WebElement ele : ElementParser.accessParser().getListOfElements("div", innerpopup)) {
					if (null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("commentsPane") && ele.getText().contains("Comments")) {
						TLM.accessTLM().addReport(
								"[REPORT | executeTestcase] : Clicked on Comments on Conformance Error Popup.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
						break;
					}
				}
				/*******************************************************************************************************/
				/** Switch to iFrame to enter comment. */
				for (WebElement ele : ElementParser.accessParser().getListOfElements("iframe",innerpopup)){
					try{
						if(ele.getAttribute("class").equals("dijitEditorIFrame")){
							this.objBrowser.getDriverInstance().switchTo().frame(ele);
						}
					}catch(Exception e){}
				}
				for (WebElement ELEM : ElementParser.accessParser().getListOfElements("ALL", 
						ElementParser.accessParser().processElementAsForm("IFRAME").getElementObj())){
					if (null != ELEM.getAttribute("id") && ELEM.getAttribute("id").equals("dijitEditorBody")) {
						TLM.accessTLM().addReport(" [ REPORT | executeTestcase ] : Node level comment has been entered into the textbox ....... ",1,"EQ", 
								WebUtility.accessWebUtility().setElementText(ELEM, "Testing Error Comment"),1);
						break;
					}
				}
				/** Switch back to Top Window. */
				Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
				innerpopup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
				for (WebElement ele : ElementParser.accessParser().getListOfElements("a", innerpopup)) {
//					if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("formButton") && ele.getText().equals("Submit")) {
					if(null != ele.getAttribute("class") && ele.getAttribute("class").contains("formTableBtnEnabled") && ele.getText().equals("Submit")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Submit on Popup. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
						break outer;
					}
				}
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Refresh the browser.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(10);
		/**
		 * Verify if error comment is present.
		 */
		
		int flag =0;
		Navigator.navigateTo("TASKS");
		/**
		 * Open VR Report.
		 */
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/**
		 * Click on Errors.
		 */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().contains("Testing Error Comment")) {
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error Comment is present in the Flat View of Report. ",1, "EQ", flag, 1);
		/**
		 * Close the Verification REport.
		 */
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		Browser.getBrowserInstance().delay(3);
		/**
		 * Navigate to Planner and further to report template.
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("Flat View Report");
		/**
		 * Navigate to Errors tab and click on to include thumbnail. 
		 */
		map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		insidemap = new TreeMap<String, ArrayList<String>>();
		List = new ArrayList<String>();
		List.add("OFF");
		insidemap.put("Show Error Comments",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Flat View Report", map);
		/**
		 * Navigate to TASKS.
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Open VR Report.
		 */
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/**
		 * Click on Errors.
		 */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/**
		 * Verify if thumbnails is present.
		 */
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().contains("Testing Error Comment")) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Error Comment is not present in the Flat View of Report. ",1, "EQ", flag, 0);
	}	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0237 . ", 1);
		/**
		 * Delete all tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Navigate to Planner and further to report template.
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("Flat View Report");
		/**
		 * Navigate to Errors tab and click on to include thumbnail. 
		 */
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("OFF");
		insidemap.put("Include Thumbnails",List);
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Flat View Report", map);
		/**
		 * Change the Preferences to Detailed Report.
		 */
		Navigator.navigateTo("TASKS");
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Report Template", new String[] { "Detailed Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}
}


