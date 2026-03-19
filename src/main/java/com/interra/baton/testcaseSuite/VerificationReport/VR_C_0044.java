package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

public class VR_C_0044 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that  Duration Column is sortable if error duration is in hh:mm:ss:msec form");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_C_0044, VR_C_0052, VR_C_0060, VR_C_0047, VR_C_0068, VR_C_0045");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_C_0044(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws ParseException
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws ParseException {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0044.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
//		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
//				+ "/StreamsForQualityChecks/InternallyGenerated/AudioQualityChecks/Audio Clipping/Yeh Mera Dil.mp3");

		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath()
				+  File.separator+  "StreamsForQualityChecks" + File.separator+  "InternallyGenerated" + File.separator + "AudioQualityChecks" +File.separator +
				"Audio Clipping"  +File.separator +"Yeh Mera Dil.mp3");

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

		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);

		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Yeh Mera Dil.mp3");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");

		ElementParser elementparserop = ElementParser.accessParser().processElementAsForm("VR_ALL_ERROR_PANE");
		WebElement op = elementparserop.getElementObj();

		for (WebElement elm : ElementParser.accessParser().getListOfElements("th", op)) {
			if (elm.getAttribute("class").contains("dgrid-sortable")) {
				if (elm.getAttribute("class").contains("dgrid-sort-up")) {
					elm.click();
					break;
				}
			}
		}

		List<String> list = new ArrayList<String>();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", op)) {
			if (elm.getAttribute("class").contains("field-duration")) {
				list.add(elm.getText());
			}
		}

		SimpleDateFormat sdf = new SimpleDateFormat("HH:mm:ss:SSS");

		int flag = 0;
		for (int i = 0; i < (list.size() - 1); i++) {
			try {
				if (sdf.parse(list.get(i)).getTime() > sdf.parse(list.get(i + 1)).getTime()) {
					flag++;
				}
			} catch (ParseException e) {
				e.printStackTrace();
			}
		}

		TLM.accessTLM().addReport("[REPORT | Testcase] :  Duration Column is sortable if error duration is in hh:mm:ss:msec form ... ", 1, "EQ", (flag > 1) ? 1 : 0, 1);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0044.", 1);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}