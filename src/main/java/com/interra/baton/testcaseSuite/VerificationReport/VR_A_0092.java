package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0092 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Export Report icon is  working properly in profiled Report.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0092");
		attributeMap.put("SVN_REVISION", "71847");
	}

	public VR_A_0092(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0090.", 1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector parameters = new Vector();
		parameters.addElement(Path + "\\MXFStreams\\MediaSet\\MDS_SD_dolby_10_2.mxf");
		try {
			AdminBaton.execute("Profiles.profileFile", parameters);
		} catch (Exception e) {
			e.printStackTrace();
		}
		Profiler.accessProfiler().waitForTaskFinished();
		/************* Open Verification Report. *******************/
		Profiler.accessProfiler().gotoProfiler();
		// open VR
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("MDS_SD_dolby_10_2.mxf");
		Browser.getBrowserInstance().delay(3);

		// Click on export button
		int i = WebUtility.accessWebUtility()
				.clickElement(SuiteUtility.accessSuiteUtility().getDivElement("exportReportBtn"));
		this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] : Clicked on Export report.", 1, "EQ", i, 1);

		// Validate all reports are displayed
		WebElement pdfReport = SuiteUtility.accessSuiteUtility().getSpanElementText("PDF Report");
		WebElement excelReport = SuiteUtility.accessSuiteUtility().getSpanElementText("Excel Report");
		WebElement xmlReport = SuiteUtility.accessSuiteUtility().getSpanElementText("XML Report");

		if (pdfReport.isDisplayed() && excelReport.isDisplayed() && xmlReport.isDisplayed()) {
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] : All the Report are displayed.", 1, "EQ", 1, 1);
		} else {
			this.objBrowser.objTLM.addReport(" [ REPORT | Setting ] : All the Report are displayed.", 1, "EQ", 0, 1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0090 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Profiles.deleteAllProfiles", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
