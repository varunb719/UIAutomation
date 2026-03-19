package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.json.simple.JSONObject;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_F_0333 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_F_0333 : Verify that session time is logged under Audit Trail page if task review is done through XMLRPC API.>");
		attributeMap.put("JIRA_ID", "BTN-31884");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0333");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_F_0333(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0333", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "MXFStreams"
				+ File.separator + "10 minutes.mxf";
		/**
		 * Schedule a File.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path);
		String taskId = null;
		/*******************************************************************/
		try {
			taskId = (String)AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for task to get completed.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Start review through API.
		 */
		try {
			Vector vec1 = new Vector();
			vec1.addElement(taskId);
			AdminBaton.execute("Tasks.startReview",vec1 );
		} catch (Exception e1) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception occurs in Start Review through API.", 1);
			e1.printStackTrace();
		}
		/**
		 * Ignore one error through XMLRPCAPI.
		 */
		try {
			Vector vec = new Vector();
			JSONObject obj = new JSONObject();
			obj.put("ignoreError", "1");
			vec.addElement(taskId);
			vec.addElement(obj.toJSONString());
			AdminBaton.execute("Tasks.reviewAction",vec );
		} catch (Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception occurs in Ignore Error through API.", 1);
			e.printStackTrace();
		}
		/**
		 * Finish review through API.
		 */
		try {
			Vector vec2 = new Vector();
			vec2.addElement(taskId);
			AdminBaton.execute("Tasks.finishReview",vec2 );
		} catch (Exception e1) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception occurs in Finish Review through API.", 1);
			e1.printStackTrace();
		}
		/**
		 * Click on File to open VR.
		 */
		String parentwindow = objBrowser.getDriverInstance().getWindowHandle();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) {
			if (null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink")
					&& elem.getText().equals("10 minutes.mxf")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on File name to open VR.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Switch to Other Window handle.
		 */
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		Browser.getBrowserInstance().delay(5);
		/**
		 * Get the details from tabular format.
		 */
		HashMap<String, HashMap<String, String>> validate = VerificationReport.accessVerificationReport().getReviewSessions("All");
		System.out.println(validate);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : One entry is present for new user.", 1, "EQ", validate.size(), 1);
		String Duration1 = validate.get("1").get("Duration");
		int total1 = totalSeconds(Duration1);
		String User = validate.get("1").get("User");
		String StartTime = validate.get("1").get("Start Time");
		int flag = 0;
		if (Duration1 != null && User != null && StartTime != null) {
			flag = 1;
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Name of user, Start Time and Duration is getting displayed.", 1, "EQ",
				flag, 1);
		String totalreview = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("REVIEW_SESSION_MAIN").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").contains("totalreviewdtime")) {
				totalreview = elem.getText();
				break;
			}
		}
		int total = totalSeconds(totalreview);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Time calculated is same as the Total Reviewed time. ",
				1, "EQ", (total == total1) ? 1 : 0, 1);
		/**
		 * Switch back to parent window
		 */
		if (!parentwindow.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle())) {
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(parentwindow);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_F_0333.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

	/**
	 * Return substring containing all characters before a string.
	 * 
	 * @param value : complete value of String that needs to be broken.
	 * @return
	 */
	public static int totalSeconds(String value) {
		int minstosec = 0;
		int seconds = 0;
		if (value.contains("min")) {
			int posA = value.indexOf("min");
			if (posA == -1) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Mins are not Present", 1);
			}
			minstosec = Integer.parseInt((value.substring(0, posA)).trim());
			seconds = Integer
					.parseInt((value.substring(value.lastIndexOf("min") + 3, value.indexOf("seconds"))).trim());
			return (minstosec * 60) + seconds;
		}
		seconds = Integer.parseInt((value.substring(0, value.indexOf("seconds"))).trim());
		return seconds;
	}
}
