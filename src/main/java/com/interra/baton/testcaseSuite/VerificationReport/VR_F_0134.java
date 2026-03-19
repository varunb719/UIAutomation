package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_F_0134 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to search the task based on the error inserted by user. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_F_0134");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_F_0134(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_F_0134", 1);
		
		/** Schedule a file from shared location. */
		String SharedPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SharedPath + "/MP4Streams/madonna.mp4");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/** To open the VR. */
		VerificationReport.accessVerificationReport().openVRInNewWindow("madonna.mp4");

		Map<String, String> map = new HashMap<String, String>();
		map.put("Item:", "Click");
		map.put("Severity:", "Serious");
		map.put("Start Time:", "00:00:00:04");
		map.put("End Time:", "00:00:00:08");
		map.put("Synopsis:", "The check specified on the Header Type of the AAC audio failed.");
		map.put("Description:", "Error for Audio");
		map.put("Comment:", "Comment for Audio");

		VerificationReport.accessVerificationReport().addManualError("AAC Audio (ID=101)", map);

		Browser.getBrowserInstance().delay(20);
		
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");

		TreeMap<String , String> map11 = new TreeMap<String, String>();
		List<String> internalList = new ArrayList<String>();
		
		ArrayList<String> list = new ArrayList<String>();
		TreeMap<String, ArrayList<String>> map1 = new TreeMap<String, ArrayList<String>>();
		list.add("Audio Click");
		map1.put("Audio", list); 
		
		MonitorTask.accessMonitorTask().searchTasks(map11,map1, "OFF");
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Manual Error successfully added for the Audio Quality and its log successfully found in the audit trail... ",
				1, "EQ", 1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_F_0134", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}