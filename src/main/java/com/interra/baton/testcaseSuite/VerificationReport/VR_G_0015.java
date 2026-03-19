package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_G_0015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that comparison is done properly for streams having different tracks.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "VR_G_0015, VR_B_0011");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public VR_G_0015(Browser browser) {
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

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_G_0015", 1);

		// To delete other running files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

		/** Schedule file. **/
		String FilePath1 = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MP3/Main Hoon Don.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Audio Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/MXFStreams/10 minutes.mxf");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		}
		/** Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		TreeMap<String, String> TracksMap = new TreeMap<String, String>();

		TracksMap.put("RightNode", "MPEG Audio");
		TracksMap.put("LeftNode", "BWF Audio (ID=3)");
		TracksMap.put("Info", "Yes");
		TracksMap.put("Errors", "Yes");
		TracksMap.put("Summary", "Yes");
		TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>> Details = new TreeMap<String, TreeMap<String, TreeMap<String, TreeMap<String, String>>>>();
		Details = VerificationReport.accessVerificationReport().CompareVRofTwoFiles("Main Hoon Don.mp3", "10 minutes.mxf",TracksMap);
		
		System.out.println(Details);
		
		int flag = 0 , flag1 = 0, flag2 = 0;
		for (String str : Details.get("Summarytable").get("Summary").keySet()) {
			if (! (Details.get("Summarytable").get("Summary").get(str).get("Left").equals(Details.get("Summarytable").get("Summary").get(str).get("Right")))) {
				flag ++;
			}
		}
		
		for (String str : Details.get("Infotable").get("Info").keySet()) {
			if (! (Details.get("Infotable").get("Info").get(str).get("Left").equals(Details.get("Infotable").get("Info").get(str).get("Right")))) {
				flag1 ++;
			}
		}
		
	
		System.out.println("FLAG VALUE GOT IS ::: " + flag );
		
		System.out.println("FLAG1 VALUE GOT IS ::: " + flag1 );

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : comparison is done properly for streams having different tracks......", 1, "EQ",
				(flag > 1 && flag1 > 1) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_G_0015", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}