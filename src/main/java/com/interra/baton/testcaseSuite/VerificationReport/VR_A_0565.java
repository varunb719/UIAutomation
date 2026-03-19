package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0565 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "check that the details are independent of the report template selected");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0565");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0565(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0565", 1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLocationPath() 
				+ "/BatonDump/TestStreams/MXF/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		// To open the VR.
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().configureReportDisplay("Baton Default Report");
		Map<String, HashMap<String, HashMap<String, String>>> Errorlist = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("BWF Audio (ID=4,Parent=2)");
		VerificationReport.accessVerificationReport().configureReportDisplay("Audio Errors Report");
		Map<String, HashMap<String, HashMap<String, String>>> Errorlist1 = 
				VerificationReport.accessVerificationReport().getSpecificNodeErrors("BWF Audio (ID=4,Parent=2)");
		
		int flag = 0;
		if(Errorlist.get("BWF Audio (ID=4,Parent=2)").get("1").get("description").equals(
				Errorlist1.get("BWF Audio (ID=4,Parent=2)").get("1").get("description"))){
			if(Errorlist.get("BWF Audio (ID=4,Parent=2)").get("1").get("severity").equals(
					Errorlist1.get("BWF Audio (ID=4,Parent=2)").get("1").get("severity"))){
				if(Errorlist.get("BWF Audio (ID=4,Parent=2)").get("1").get("selectedStartTimeCode").equals(
						Errorlist1.get("BWF Audio (ID=4,Parent=2)").get("1").get("selectedStartTimeCode"))){
						flag = 1;
						}
				}
			}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Error Description successfully found to be "
				+ "same even if we change the report template.",1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ REPORT  | cleanState ] : Execution initiated for VR_A_0565 ....", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}