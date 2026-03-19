package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0222 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the Error Groups are getting displayed in Error Detailed Dialog");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "VR_C_0222, VR_C_0224, VR_C_0226");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_C_0222(Browser browser) {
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

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0222.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		}
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0, 1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		
		HashMap<String, HashMap<String, HashMap<String, String>>> data2 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("MXF");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Data 2 : " + data2, 1);
		int result = 0;
		HashMap<String, String> data1 = new HashMap<String, String>();
		data1.put("nodename", "MXF");
		data1.put("synopsis", "Mismatch in system and elementary metadata.");
		HashMap<String, HashMap<String, String>> map1 = VerificationReport.accessVerificationReport()
				.getSpecificErrorDetails(data1);
		
		System.out.println("map got is ::: "+ map1);
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Verify that the Error Groups are getting displayed in Error Detailed Dialog ... ", 1, "EQ",( null != map1 ) ? 1 : 0, 1);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0222.", 1);
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
