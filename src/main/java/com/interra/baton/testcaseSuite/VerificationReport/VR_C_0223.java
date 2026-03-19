package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_C_0223 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	public TreeMap<String, ArrayList<String>> AddRemove;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the large file size should be reported in appropriate units like GB,KB etc  but not in bytes.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0223");
		attributeMap.put("SVN_REVISION", "76605");
	}

	public VR_C_0223(Browser browser) {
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

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_C_0223.", 1);

		/** To edit the test plan **/
		Testplan.accessTestplan().openTestplan("MP4 Test Plan");

		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Container Description");

		this.objBrowser.setAPIStepMark(1);

		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("File Size", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);

		HashMap<String, HashMap<String, HashMap<String, String>>> data4 = new HashMap<String, HashMap<String, HashMap<String, String>>>();
		HashMap<String, HashMap<String, String>> CheckLabel4 = new HashMap<String, HashMap<String, String>>();
		HashMap<String, String> Pixels = new HashMap<String, String>();
		Pixels.put("more than", "0");
		CheckLabel4.put("File Size", Pixels);
		data4.put("Check", CheckLabel4);
		Testplan.accessTestplan().editRestrictionPane("File Size", data4);

		/** Save Changes */
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		Browser.getBrowserInstance().delay(5);

		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "//MP4/MOV/MTV/Baton_vs_Harding/LBC085326.mov");
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			e2.printStackTrace();
		}

		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport()
				.openVRInNewWindow("LBC085326.mov");

		TreeMap<String, String> detail = VerificationReport.accessVerificationReport().getVRSumarryData("LBC085326.mov");

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		String status = null;
		for (String str : map.keySet()) {
			if (str.contains("File Size")) {
				status = detail.get(str);
				break;
			}
		}
		
		System.out.println("SIZE GOT IS ::: " + status);

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : On fresh Baton setup, 64 bit EXE will be launched if only Cinavia log/check is disabled in the testplan",
				1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_R1288.", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}