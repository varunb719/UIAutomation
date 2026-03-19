package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0229 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	private XmlRpcClient AdminBaton;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that when “Flat View Report” option is selected in the Report Template dropdown under Report Display Options in “Configure Report Display” in verification report then Flat view is shown in verification report.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0229");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0229(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0229 ..... ",1);
		/**
		 * Delete all tasks.
		 */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Navigate to TASKS.
		 */
		Navigator.navigateTo("TASKS");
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
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getFTPLocation()+"TestStreams/MXF/10 minutes.mxf");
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
		VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		/**
		 * Configure Report Template.
		 */
		VerificationReport.accessVerificationReport().configureReportDisplay("Flat View Report");
		Browser.getBrowserInstance().delay(3);
		/**
		 * Click on Errors.
		 */
		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
		/**
		 * Verify if Synopsis is present.
		 */
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("th", 
				ElementParser.accessParser().processElementAsForm("TEST_FORM").getElementObj())) {
			if(elem.getText().equals("Synopsis")) {
				flag =1;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Synopsis is not present in the Flat View of Report. ",1, "EQ", flag, 0);
	}	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0229 . ", 1);
		/**
		 * Change the Preferences to Detailed Report.
		 */
		Navigator.navigateTo("TASKS");
		TreeMap<String, String[]> innerMap2 = new TreeMap<String, String[]>();
		innerMap2.put("Report Template", new String[] { "Detailed Report", "DropDownMenuForm" });
		Home.accessHome().editUserPreferancesSettings(innerMap2);
	}
}


