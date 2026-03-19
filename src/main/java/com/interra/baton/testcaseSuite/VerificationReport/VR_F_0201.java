package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;
import java.io.File;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;

public class VR_F_0201 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that  Baton shows custom error entry at Audit Trail.>");
		attributeMap.put("JIRA_ID", "None");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0201");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public VR_F_0201(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0201", 1);
		// Schedule a file
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath() + File.separator + "MOV"
								+ File.separator + "StarTV" + File.separator + "H-TESTQT7105.mov","AllFormatTestPlan", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// Access the verification report
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("H-TESTQT7105.mov");
		// Details for manual error
		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Dropout");
		map.put("Severity:", "Serious");
		map.put("Synopsis:", "Audio Pop detected in the audio stream.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");
		// Add manual error
		VerificationReport.accessVerificationReport().addManualError("LPCM Audio (ID=15)", map);
		Browser.getBrowserInstance().delay(20);
		// Finish review
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		// Validate error is present in audit trail
		HashMap<String, HashMap<String, String>> validate1 = VerificationReport.accessVerificationReport()
				.getAuditTrial("Any", "All");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :" + validate1, 1);

		int flag = 0;
		if(SuiteUtility.accessSuiteUtility().batonEdition().equals("Standard Edition")){
			if(validate1.get("1").get("Comment").contains("A new error was added by Anonymous")){
				flag = 1;
			}
		}else{
			if(validate1.get("1").get("Comment").contains("A new error was added by Administrator")){
				flag = 1;
			}
		}
//		if (validate1.get("1").get("Comment").equals("A new error was added by Administrator")) {
//			TLM.accessTLM().addReport(
//					" [ REPORT | Testcase ] : user can search added error using  Audit Trail tab of VR.", 1, "EQ", 1,
//					1);
//		} else {
//			TLM.accessTLM().addReport(
//					" [ REPORT | Testcase ] : user can search added error using  Audit Trail tab of VR.", 1, "EQ", 0,
//					1);
//		}
//		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : user can search added error using  Audit Trail tab of VR.", 1, "EQ", flag,
				1);
	
		/** Close VR. **/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0201.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
