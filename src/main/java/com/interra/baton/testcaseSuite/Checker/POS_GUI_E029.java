package com.interra.baton.testcaseSuite.Checker;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user is able to view the VR of the existing "
				+ "task in Baton if the project folder has been changed in between>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E029");
		attributeMap.put("SVN_REVISION", "64587");
	}

	public POS_GUI_E029 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E029.",1);
		// Schedule the stream
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
		verifyFileParams1.addElement(Path + File.separator + "MXFStreams" + File.separator + "10 minutes.mxf");
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
//		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		//VR opens up.
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/** Create new directory */	
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String newDir = "d:"+ File.separator +"temp3";
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			this.objBrowser.objTLM.addReport("[REPORT :: TestCases] : Content Location is already exist.", 1);
		}else{
			newFile.mkdir();
		}
		/* Change  Checker Project */
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Add", "Add");
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Set As Current", "Add");
		// Schedule task again
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		// Open VR again		
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("10 minutes.mxf");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		}		
		
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E029.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String newDir = "d:"+ File.separator +"temp3";
		Checkers.accessCheckers().projectFolderAction(Localchecker, newDir, "Delete", "OK");
		File newFile = new File(newDir);
		if(newFile.isDirectory()){
			newFile.delete();
		}
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}
