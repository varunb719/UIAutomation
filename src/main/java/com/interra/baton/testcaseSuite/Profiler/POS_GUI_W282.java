package com.interra.baton.testcaseSuite.Profiler;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_W282 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can profile any MPEGDash file successfully "
				+ "and can create test plan from it.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W282");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W282 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W282.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + File.separator + "MPEG-Dash" + File.separator 
				+ "SPE_The_International_Trailer" + File.separator + "Trailer_.mpd",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("Trailer_.mpd");
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().generateTestPlanInVR("TestPlanW282");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("TestPlanW282");
		Testplan.accessTestplan().selectTestplanSection("AAC Audio");
		Testplan.accessTestplan().selectTestplanSection("H.264 Video");
		Testplan.accessTestplan().selectTestplanSection("MP4");
		Testplan.accessTestplan().gotoTestplanPage();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W282.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanW282");
	}
}
