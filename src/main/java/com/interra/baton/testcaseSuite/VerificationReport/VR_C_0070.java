package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0070 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton reports the duration of any quality error in �Frame Index� mode for any audio stream.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0070");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_C_0070(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0070", 1);

		/** Edit report Template. **/
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		List.add("Frame Index");
		insidemap.put("Time Code Format", List);
		map.put("Errors", insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);

		/** Schedule a file. **/
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan With all check enable");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/StreamsForQualityChecks/InternallyGenerated/AudioQualityChecks/Audio Clipping/Yeh Mera Dil.mp3");	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
			} catch (Exception e2) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
				return;
				}
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/** To get all the errors. **/
		Map<String, ArrayList<String>> data = VerificationReport.accessVerificationReport().openVRInNewWindow("Yeh Mera Dil.mp3");

		HashMap<String, String> data1 = new HashMap<String, String>();
		
		data1.put("nodename", "MPEG Audio");
		data1.put("synopsis", "Audio Loudness error detected in the audio stream.");
		HashMap<String, HashMap<String, String>> map1 = VerificationReport.accessVerificationReport()
				.getSpecificErrorDetails(data1);

		VerificationReport.accessVerificationReport().closeVRInNewWindow(data);

		String strt = map1.get("Frame Index").get("Start");

		String end = map1.get("Frame Index").get("End");
		
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Frame index time format successfully found correct...... ",
				1, "EQ", (null != strt && null != end) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_C_0070", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		ArrayList<String> List1 = new ArrayList<String>();
		List.add("End TimeCode");
		List.add("Start TimeCode");		
		insidemap.put("Current Columns",List);
		List1.add("SMPTE hh:mm:ss:frame");
		insidemap.put("Time Code Format",List1);	
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("Detailed Report", map);
	}
}