package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0718 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_A_0718 : Verify that while reporting  Extra error count, all the severitiy errors are considered, if multiple severity is specified for dropout.>");
		attributeMap.put("JIRA_ID", "BTN-31238");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0718");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_A_0718(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0718", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/**
		 * Delete all tasks present initially.
		 */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Import Test Plan.
		 */
		Testplan.accessTestplan().RemoveAndImportTestPlan("VR_A_0718");
		/**
		 * Schedule a File.
		 */
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MP4Streams"
				+ File.separator + "MOV" + File.separator + "SonyDADC" + File.separator + "NG_DigitalHit_001306_Benson_Ep031_EngMono_SE2216_4x3_133_SD2997_ProResHQ_Archival.mov";
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("VR_A_0718");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to be finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		VerificationReport.accessVerificationReport().openVRInNewWindow("NG_DigitalHit_001306_Benson_Ep031_EngMono_SE2216_4x3_133_SD2997_ProResHQ_Archival.mov");
		/**
		 * Set Detailed Report as template.
		 */
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		/**
		 * Get all the data from the error node.
		 */
		HashMap<String, HashMap<String, HashMap<String, String>>> map1 = 
        		VerificationReport.accessVerificationReport().getSpecificNodeErrors("Apple ProRes 422 HQ Video (QuickTime) (ID=1)");
		 int warning = 0;
		 int serious = 0;
		 int fatal = 0;
	        for(String key : map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").keySet()){
	        	if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("synopsis").equals("The check failed more times than specified error reporting limit.")){
	        		String desc = map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("description");
	        		System.out.println("Description is : "+ desc);
	        		if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("severity").equals("Warning")){
	        			if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("synopsis").contains("The check failed more times than specified error reporting limit.")) {
//	        			if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("description").contains("The check on Dropout failed 10 times more in the stream")) {
	        				warning = 1;
	        			}
	        		}
	        		if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("severity").equals("Serious")){
	        			if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("synopsis").contains("The check failed more times than specified error reporting limit.")) {
//	        			if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("description").contains("The check on Dropout failed 7 times more in the stream")) {
	        				serious = 1;
	        			}
	        		}
	        		if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("severity").equals("Fatal")){
	        			if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("synopsis").contains("The check failed more times than specified error reporting limit.")) {
//	        			if(map1.get("Apple ProRes 422 HQ Video (QuickTime) (ID=1)").get(key).get("description").contains("The check on Dropout failed 6 times more in the stream")) {
	        				fatal = 1;
	        			}
	        		}
	        	}
	        	if(fatal ==1 && serious==1 && warning==1) {
	        		break;
	        	}
	        }
	     TLM.accessTLM().addReport("[REPORT | executeTestcase] : The check failed more times than specified error reporting limit is reported with severity as Warning", 1, "EQ", warning, 1);
	     TLM.accessTLM().addReport("[REPORT | executeTestcase] : The check failed more times than specified error reporting limit is reported with severity as Serious.", 1, "EQ", serious, 1);
	     TLM.accessTLM().addReport("[REPORT | executeTestcase] : The check failed more times than specified error reporting limit is reported with severity as Warning", 1, "EQ", fatal, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0718.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
