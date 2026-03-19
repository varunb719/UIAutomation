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

public class VR_F_0108 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify the look and feel of 'Add New Error' sub-window.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_F_0108, VR_F_0109 , VR_F_0110, VR_F_0111, VR_F_0112, VR_F_0113 , VR_F_0114 , VR_F_0115, VR_F_0116 , VR_F_0117, VR_F_0118");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_F_0108(Browser browser) {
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
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0108", 1);

		/**  Schedule a file from shared location. */
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SharedPath + "/GXFStreams/trailer.gxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** To open the VR. */
		Map<String, ArrayList<String>> windowdata1 = VerificationReport.accessVerificationReport().openVRInNewWindow("trailer.gxf");

		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Blockiness");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "00:00:00:04");
		map.put("End Time:", "00:00:00:08");
		map.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		map.put("Description:", "Error for Mpeg");
		map.put("Comment:", "Comment for Mpeg");

		VerificationReport.accessVerificationReport().addManualError("MPEG2 Video", map);

		Browser.getBrowserInstance().delay(20);

		HashMap<String, HashMap<String, HashMap<String, String>>> map1 = VerificationReport.accessVerificationReport().getSpecificNodeErrors("MPEG2 Video");

		System.out.println(map1.get("MPEG2 Video"));
		int flag = 0;
		for (int i = 0; i < map1.get("MPEG2 Video").size(); i++) {
			if (null != map1.get("MPEG2 Video").get(String.valueOf(i + 1))) {
				if (map1.get("MPEG2 Video").get(String.valueOf(i + 1)).get("description").contains("Error for Mpeg")) {
					flag++;
				}
				if (map1.get("MPEG2 Video").get(String.valueOf(i + 1)).get("selectedStartTimeCode")
						.contains("00:00:00:04")) {
					flag++;
				}
				if (map1.get("MPEG2 Video").get(String.valueOf(i + 1)).get("selectedEndTimeCode")
						.contains("00:00:00:08")) {
					flag++;
				}
			}
		}
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Manual Error added successfully and found in the errors page.... ",
				1, "EQ", (flag== 3) ? 1 : 0, 1);
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_F_0108", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}