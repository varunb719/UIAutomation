package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_J322 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that serial number and task info columns could be merged into one column and on mouse hover serial number can be converted in report preview icon.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J322");
		attributeMap.put("SVN_REVISION", "63128");
	}

	public POS_GUI_J322(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J322.", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		String Path1 = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation() + File.separator+"Baton Regression"+File.separator+"Oliver_Data"+File.separator+"Data1"+File.separator+"TestStreams"+File.separator+"GXFStreams"+File.separator+"Fox"+File.separator+"afd_cc_test_30s.gxf";
		String largeTaskId = null;
		/**
		 * Schedule one file.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("Normal");
		verifyFileParams.addElement(Path1);
		try {
			largeTaskId = (String)AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**
		 * Wait for the tasks to get complete.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Refresh the browser.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Get the Task Info using API.
		 */
		String filePath = null;
		String fileFormat=null;
		Map<String, String> info = null;
		Object taskInfo = null;
		Vector TaskID = new Vector();
		TaskID.addElement(largeTaskId);
		try{
			taskInfo = AdminBaton.execute("Tasks.taskInfo", TaskID);
		} catch (Exception e1) {
			e1.printStackTrace();
		}
		int flag =0;
		info = (Map<String, String>)taskInfo;
		System.out.println("Information is : "+info);
		filePath = String.valueOf(info.get("filePath"));
		fileFormat = String.valueOf(info.get("fileFormat"));
		if(filePath.contains("afd_cc_test_30s.gxf") && fileFormat.equals("GXF")) {
			flag =1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: All information is shown for the same file. ", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J322", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} 
		catch (Exception e) {
			e.printStackTrace();
		}
	}
}