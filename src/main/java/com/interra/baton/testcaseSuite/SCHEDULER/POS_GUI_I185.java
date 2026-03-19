package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I185 {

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
		attributeMap.put("SCENARIO","<Verify that the encrypted HLS files are profiled "
				+ "correctly and test plan getting created from profiles.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I185");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I185 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I185.",1);
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		Folders.accessFolders().profileTask(Path + "/Baton Regression/BatonQA/StreamsforPriorityRegression"
				+ "/PackageFormat/HLS_Encrypted/5.4/F02003513____101332001/F02003513____101332001_Layer4_vod_.m3u8",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("F02003513____101332001_Layer4_vod_.m3u8");
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().generateTestPlanInVR("Testplan185");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan185");
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I185.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Remove TestPlan. */
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan185");
	}
}
