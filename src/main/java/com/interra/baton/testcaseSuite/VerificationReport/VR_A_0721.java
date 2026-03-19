package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0721 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<VR_A_0721 : Verify for unicode files File name should be shown in Tab.>");
		attributeMap.put("JIRA_ID", "BTN-29348");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0721");
		attributeMap.put("SVN_REVISION", "73563");
	}

	public VR_A_0721(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0721", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		String srcPath = SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+"TestStreams"+ File.separator +"MXF"+File.separator+"10 minutes.mxf";
		String Path =SuiteUtility.accessSuiteUtility().getFTPLocation() + "WatchDump/結果結果.mxf";
		String destPath= SuiteUtility.accessSuiteUtility().getFTPAsSharedLocation() +File.separator+"WatchDump";
		SuiteUtility.accessSuiteUtility().filecopy(srcPath, destPath);
		File f1 = new File(destPath+File.separator+"10 minutes.mxf");
		File f2 = new File(destPath+File.separator+"結果結果.mxf");
		boolean b = f1.renameTo(f2);
		if(b==true) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : File is renamed successfully.", 1);
		}
		/**
		 * Delete all tasks present initially.
		 */
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Schedule a File (Without use of API as name of file is in Unicode.).
		 */
		Folders.accessFolders().scheduleTask(Path, "Audio Test Plan", "Normal");
		/**
		 * Wait for task to be finished.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Open VR.
		 */
		VerificationReport.accessVerificationReport().openVRInNewWindow("結果結果.mxf");
		/**
		 * Verify the Title on this window.
		 */
		String title = Browser.getBrowserInstance().getDriverInstance().getTitle();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : File name is dispalyed in Tab. ", 1, "EQ", (title.contains("結果結果.mxf"))?1:0, 1);
		/**
		 * Delete the copied file.
		 */
		File file = new File(destPath+File.separator+"結果結果.mxf");
		if(file.delete()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Unicode File is deleted. ", 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0721.", 1);
		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
