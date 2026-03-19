package com.interra.baton.testcaseSuite.Monitor;

import java.text.DateFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J241 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that task scheduled with priority Urgent ,Immediate gets scheduled previous to 'High', For FTP Location.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J241");
		attributeMap.put("SVN_REVISION", "74176");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_J241(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J241", 1);
		/**
		 * Make the checker Server as 'Secondary'.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,
		String>(); variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Schedule three tasks.
		 */
		List<String> fileList = new ArrayList<String>();
		fileList.add("10 minutes.mxf");
		fileList.add("ABC.mxf");
		fileList.add("aBcSDf.ts");

		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams"+ "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Urgent");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String secondPath = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams" + "/MP3/ABC.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("Immediate");
		verifyFileParams2.addElement(secondPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String thirdPath = SuiteUtility.accessSuiteUtility().getFTPLocation()+ "TestStreams" + "/MP3/aBcSDf.ts";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams3.addElement("");
		verifyFileParams3.addElement("High");
		verifyFileParams3.addElement(thirdPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Make the checker server as 'Primary' such that all tasks are scheduled for verification
		 */
		Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		/**
		 * Wait for the task to finish.
		 */
		Navigator.navigateTo("TASKS");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Get starting time for all tasks. **/
		TreeMap<String, TreeMap<String, String>> minutes = new TreeMap<String, TreeMap<String, String>>();
		minutes = MonitorTask.accessMonitorTask().getReportPreviewInfo("10 minutes.mxf", "Task Information");
		System.out.println(minutes);
		TreeMap<String, TreeMap<String, String>> abc = new TreeMap<String, TreeMap<String, String>>();
		abc = MonitorTask.accessMonitorTask().getReportPreviewInfo("ABC.mxf", "Task Information");
		System.out.println(abc);
		TreeMap<String, TreeMap<String, String>> abc2 = new TreeMap<String, TreeMap<String, String>>();
		abc2 = MonitorTask.accessMonitorTask().getReportPreviewInfo("aBcSDf.ts", "Task Information");
		System.out.println(abc2);
		/** Validate them. **/
		Date minutesdate = null;
		Date abcdate = null;
		Date abc2date = null;
		minutesdate = ConvertIntoDate(minutes.get("Task Information").get("Started At"));
		abcdate = ConvertIntoDate(abc.get("Task Information").get("Started At"));
		abc2date = ConvertIntoDate(abc2.get("Task Information").get("Started At"));

		TLM.accessTLM().addReport("" + minutesdate, 1);
		TLM.accessTLM().addReport("" + abcdate, 1);
		TLM.accessTLM().addReport("" + abc2date, 1);

		/** **/
		int count1 = 0;
		if (abcdate.before(minutesdate) && abcdate.before(abc2date)) {
			count1 += 1;
		}
		if (minutesdate.after(abcdate) && minutesdate.before(abc2date)) {
			count1 += 1;
		}
		if (abc2date.after(minutesdate) && abc2date.after(abcdate)) {
			count1 += 1;
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Hiearachy comes in the right manner. (Immediate, Urgent and then High)",
				1, "EQ", count1, 3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Testcase execution completed. ", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J241", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Wait for the task to finish.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,
		String>(); variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
	}

	public Date ConvertIntoDate(String time) {
		Date Datevalue = null;
		DateFormat formatter1;
		try {
			time = time.replace(" PM", "");
		} catch (Exception e) {
		}
		try {
			time = time.replace(" AM", "");
		} catch (Exception e) {
		}

		time = time.replace(", ", "*");
		time = time.replace(" ", "-");
		time = time.replace("*", " ");

		formatter1 = new SimpleDateFormat("dd-MMM-yy HH:mm:ss");
		try {
			Datevalue = (Date) formatter1.parse(time); // 13 Jan 17, 3:34:54 PM
														// "13-jan-17 3:34:54"
			return Datevalue;
		} catch (ParseException e1) {
			e1.printStackTrace();
		}
		return Datevalue;

	}
}
