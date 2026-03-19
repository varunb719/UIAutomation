package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0162 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that user is able to edit/delete error comments after start review from Error comments in comments tab.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID",
				"VR_F_0162, VR_F_0164, VR_F_0166 ,VR_F_0168,  VR_F_0171");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_F_0162(Browser browser) {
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

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_R1036.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams
				.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		/** Wait for task finished. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");

		Browser.getBrowserInstance().delay(2);

		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");

		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();

		Browser.getBrowserInstance().delay(15);

		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

		String toasterFinish = SuiteUtility.accessSuiteUtility().getToasterMessage();
		
		TLM.accessTLM().addReport("[REPORT | POS_GUI_R1063 ] : Correct toaster found for start and finish of review ...... ", 1, "EQ", (toaster.contains(SuiteUtility.accessSuiteUtility().
				getValue("You have initiated process to review this report.")) && toasterFinish.contains(SuiteUtility.accessSuiteUtility().getValue("Review process is finished. Changes are saved.")) ? 1 : 0), 1);

		int flag = 0;
		try {
			HashMap<String, String> data1 = new HashMap<String, String>();
			data1.put("synopsis", "Mismatch in system and elementary metadata.");
			data1.put("nodename", "MXF");
			data1.put("ignore", "yes");
			data1.put("comment", "New Comment");
			VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);

			HashMap<String, String> data2 = new HashMap<String, String>();
			data2.put("synopsis", "Mismatch in system and elementary metadata.");
			data2.put("nodename", "MXF");
			data2.put("restore", "yes");
			data2.put("comment", "comment for restored");
			VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data2);

			// To delete the comments.
	    	VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
			VerificationReport.accessVerificationReport().actionOnError("Delete", "New Comment", null);
	    	VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

			
			flag = 1;

		} 
		catch (Exception e) {
			
			System.out.println("Exception Got .....");

		}

		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Successfully added comments, edited it, ignored it , restored it and deleted the comments. ...", 1,
				"EQ", flag, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0162.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}