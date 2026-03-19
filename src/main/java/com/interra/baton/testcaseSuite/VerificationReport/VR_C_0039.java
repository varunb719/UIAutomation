package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0039 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that the Frame reported in SMPTE format is correct for elementary Audio files if default setting is changed.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_C_0039");
		attributeMap.put("SVN_REVISION", "72300");
	}

	public VR_C_0039(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0039.", 1);
		/**
		 * Delete All Tasks.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Remove and Import required test plan.
		 */
		Testplan.accessTestplan().RemoveAndImportTestPlan("VR_C_39");
		/**
		 * Copy Detailed Report Template.
		 */
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "Copy Detailed Report VR_C_39",
				"okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Detailed Report VR_C_39");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List1 = new ArrayList<String>();
		List1.add("hh:mm:ss:msec");
		insidemap.put("Time Code Format", List1);
		map.put("Errors", insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Copy Detailed Report VR_C_39", map);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_C_39");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator
				+ "Baton Regression" + File.separator + "Oliver_Data" + File.separator + "Data1" + File.separator
				+ "TestStreams" + File.separator + "StreamsForQualityChecks" + File.separator + "InternallyGenerated"
				+ File.separator + "AudioQualityChecks" + File.separator + "All_audioQualityCheck1.aiff");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * 3.After stream is scheduled successfully,open its Verification
		 * Report.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("All_audioQualityCheck1.aiff");
		/**
		 * Select the template.
		 */
		VerificationReport.accessVerificationReport().configureReportDisplay("Copy Detailed Report VR_C_39");
		Browser.getBrowserInstance().delay(3);
		HashMap<String, HashMap<String, HashMap<String, String>>> data2 = VerificationReport.accessVerificationReport()
				.getSpecificNodeErrors("AIFF Audio",0);
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data 2 : " + data2, 1);
		String[] str1 = null;
		String[] str2 = null;
		int result = 0;
		for (String key : data2.get("AIFF Audio").keySet()) {
			str1 = data2.get("AIFF Audio").get(key).get("selectedStartTimeCode").split(":");
			System.out.println("Array Lengtthhhhhhhhhhhhhhhh1 : " + str1.length);
			str2 = data2.get("AIFF Audio").get(key).get("selectedStartTimeCode").split(":");
			System.out.println("Array Lengtthhhhhhhhhhhhhhhh1 : " + str2.length);
			System.out.println("Lenthhhhhhhhhhhhhhhhhhhh : " + str1[3].length());
			System.out.println("Lenthhhhhhhhhhhhhhhhhhhh : " + str2[3].length());
			if (str1[3].length() == 3 && str2[3].length() == 3) {
				result = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Audio Quality errors are reported in SMPTE format correctly.",
				1, "EQ", result, 1);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/**
		 * Change to SMPTE hh:mm:ss:frame
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Detailed Report VR_C_39");
		map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		insidemap = new TreeMap<String, ArrayList<String>>();
		List1 = new ArrayList<String>();
		List1.add("SMPTE hh:mm:ss:frame");
		insidemap.put("Time Code Format", List1);
		map.put("Errors", insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Copy Detailed Report VR_C_39", map);
		/**
		 * Navigate to Tasks.
		 */
		Navigator.navigateTo("TASKS");
		/**
		 * Again open VR and verify the same.
		 */
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("All_audioQualityCheck1.aiff");
		/**
		 * Select the template.
		 */
		VerificationReport.accessVerificationReport().configureReportDisplay("Copy Detailed Report VR_C_39");
		Browser.getBrowserInstance().delay(3);
		data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("AIFF Audio");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data 2 : " + data2, 1);
		str1 = null;
		str2 = null;
		result = 0;
		int flag=0;
		for (String key : data2.get("AIFF Audio").keySet()) {
			str1 = data2.get("AIFF Audio").get(key).get("selectedStartTimeCode").split(":");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Array Length : "+str1.length, 1);
			str2 = data2.get("AIFF Audio").get(key).get("selectedStartTimeCode").split(":");
			if(str1.length ==4){
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Length of Array used in condition: "+str1[3].length()+"     "+str2[3].length(), 1);
				flag=1;
				
			} else {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Str1 whose length is not 4 is : "+str1, 1);
				flag=0;
			}
			if (flag ==1 && str1[3].trim().length() == 2 && str2[3].trim().length() == 2) {
				result = 1;
				break;
			}
		}
		TLM.accessTLM().addReport(
				"[REPORT | Testcase] : Audio Quality errors are reported in SMPTE frame format correctly.", 1, "EQ",
				result, 1);
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0039 ..... ", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Delete Report Template.
		 */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy Detailed Report VR_C_39");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		/**
		 * Delete Test Plan.
		 */
		Vector export = new Vector();
		export.addElement("VR_C_39");
		try {
			AdminBaton.execute("Planner.TestPlans.remove", export);
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
