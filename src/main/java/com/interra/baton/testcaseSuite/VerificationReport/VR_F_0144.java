package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0144 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Restrictions for 'Start Time' , 'End Time' are validated while adding manual QC errors.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0144");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public VR_F_0144(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0144", 1);

		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("MP4 Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP4Streams/madonna.mp4");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** To open the VR. */
		Map<String, ArrayList<String>> windowdata = 
				VerificationReport.accessVerificationReport().openVRInNewWindow("madonna.mp4");

		this.objBrowser.setAPIStepMark(1);

		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Click");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "5.2");
		map.put("End Time:", "");
		map.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");

		VerificationReport.accessVerificationReport().addManualError("AAC Audio (ID=101)", map);

		String text = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
				SuiteUtility.accessSuiteUtility().getBatonPopup())) {
			if (elm.getAttribute("class").contains("information")) {
				System.out.println("TEXT GOT IS :::" + elm.getText());
				text = elm.getText();
			}
		}
		TLM.accessTLM().addReport(
				"[ REPORT | Testcase ] : Proper Error found for the start time of incorrect format... ", 1,
				"EQ", text.contains("SMPTE start time code format is not correct") ? 1 : 0, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		//Start time code format is not correct.

		
		this.objBrowser.setAPIStepMark(1);
		map = new HashMap<String, String>(); 
		map.put("Item:", "Click");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "");
		map.put("End Time:", "5.2");
		map.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");

		VerificationReport.accessVerificationReport().addManualError("AAC Audio (ID=101)", map);

		text = null;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("div",
				SuiteUtility.accessSuiteUtility().getBatonPopup())) {
			if (elm.getAttribute("class").contains("information")) {
				TLM.accessTLM().addReport("TEXT GOT IS :::" + elm.getText(), 1);
				text = elm.getText();
			}
		}
		TLM.accessTLM().addReport(
				"[ REPORT | Testcase ] : Proper Error found for the start time of incorrect format... ", 1,
				"EQ", text.contains("SMPTE end time code format is not correct") ? 1 : 0, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_F_0144", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}