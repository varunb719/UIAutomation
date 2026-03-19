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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user is able to add different comments for same error at Error level in Verification Report.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_F_0009, VR_A_0040");
		attributeMap.put("SVN_REVISION", "72996");
	}

	public VR_F_0009(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0009.", 1);

		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Err_Omkara.mp3");

		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("Err_Omkara.mp3");

		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");

		HashMap<String, String> data = new HashMap<String, String>();
		data.put("nodename", "MPEG Audio");
		data.put("synopsis", "Forbidden Value for Bitrate Index.");
		VerificationReport.accessVerificationReport().actionOnSynopsisLevelForReview(data, "Add comment",
				"Invalid error 123");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		
		HashMap<String,String> data1 = new HashMap<String,String>(); 
		data1.put("synopsis", "Change in Value for Layer w.r.t. Previous Frames.");
		data1.put("nodename", "MPEG Audio");
		data1.put("comment", "Invalid error 456");
		VerificationReport.accessVerificationReport().actionOnspecificSynopsis(data1);

		//To check if the comments got added
		VerificationReport.accessVerificationReport().clickRightSectionTab("Comments");

		WebElement elem = ElementParser.accessParser().processElementAsForm("COMMENTCONTAINER").getElementObj();

		for (WebElement e : ElementParser.accessParser().getListOfElements("div", elem)) {
			if (e.getAttribute("data-dojo-attach-point") != null
					&& e.getAttribute("data-dojo-attach-point").equals("errorComments")) {
				e.click();
				break;
			}
		}
		int flag = 0;
		for (WebElement e : ElementParser.accessParser().getListOfElements("td", elem)) {
			if (e.getText() != null && (e.getText().equals("Invalid error 456") || e.getText().equals("Invalid error 123") )) {
				flag++;
			}
		}
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		TLM.accessTLM().addReport("FLAG VALUE ::: " + flag, 1);
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : comments added successfully found in the comments tab",1,"EQ",flag, 2);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0009 ..... ", 1);

		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}