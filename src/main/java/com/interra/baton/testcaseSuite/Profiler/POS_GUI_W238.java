package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W238 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on profiling a REDCODE stream, the format is displayed as 'REDCODE' in the VR");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W238");
		attributeMap.put("SVN_REVISION","72962");
	}

	public POS_GUI_W238 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W238.",1);
		/** * Profiling a task.* **/		
//		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath() 
//				+ "/Baton/Baton Customer/JIRA/Turner Atlanta/BTN-9584/RED/Z026_C032_0911C7_001.R3D",new String []{"ALL"});
		Folders.accessFolders().profileTask(SuiteUtility.accessSuiteUtility().get88Location()
				+ "/JiraStreamArchive/BTN/Upto_2018/Turner Atlanta/BTN-9584/RED/Z026_C032_0911C7_001.R3D",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/** Navigate to Profile.*/
		Profiler.accessProfiler().gotoProfiler();
		/** Open Profiled task with VR.*/
		VerificationReport.accessVerificationReport().openVRInNewWindow("Z026_C032_0911C7_001.R3D");

		VerificationReport.accessVerificationReport().clickRightSectionTab("Summary");

		TreeMap<String, String> task_detail = new TreeMap<String, String>();
		task_detail = VerificationReport.accessVerificationReport().getVRSumarryData("Z026_C032_0911C7_001.R3D");

		System.out.println(task_detail);
		TLM.accessTLM().addReport(" [REPORT | Setting] : REDCODE is appearing in format under Task Details....", 1, "EQ", task_detail.get("Format").equals("REDCODE") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W238",1);
		/** Delete all Scheduled Profile.*/
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
	}
}
