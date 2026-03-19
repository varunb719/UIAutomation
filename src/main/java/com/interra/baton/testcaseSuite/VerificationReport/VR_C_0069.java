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

public class VR_C_0069 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton reports the duration of any quality error in SMPTE hh:mm:ss:frame mode for any container stream and name of the stream is in unicode mode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0069");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_C_0069(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0069", 1);
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/Shakira.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		int i = this.getErrorDuration("Shakira.mp4", "MPEG4 Video (ID=1)");

		TLM.accessTLM().addReport("[ REPORT | Testcase ] : SMPTE time format successfully found for all the stream types in the VR ...... ", 1, "EQ", i, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_C_0069", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
		
	private int getErrorDuration(String filename, String node) {
		int flag = 0;
		Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow(filename);
		HashMap<String, HashMap<String, HashMap<String, String>>> map1 = VerificationReport.accessVerificationReport()
				.getSpecificNodeErrors(node);
		for (int i = 0; i < map1.get(node).size(); i++) {
			if (null != map1.get(node).get(String.valueOf(i + 1))) {
				if (map1.get(node).get(String.valueOf(i + 1)).get("selectedStartTimeCode")
						.matches("(.*):(.*):(.*):(.*)")) {
					flag = 1;
					break;
				}
			}
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(data);
		return flag;
	}
}
