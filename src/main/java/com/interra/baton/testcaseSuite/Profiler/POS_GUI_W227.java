package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_W227 {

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
		attributeMap.put("SCENARIO","<Check that Center Downmix Level and  Surround Downmix Level info "
				+ "is displayed when user profile the stream and also create a testplan>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W227");
		attributeMap.put("SVN_REVISION","67951");
	}

	public POS_GUI_W227 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W227.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + "/MXFStreams/MediaSet/MDS_HD_dolby_10.mxf",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("MDS_HD_dolby_10.mxf");
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().generateTestPlanInVR("TestPlan227");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("TestPlan227");
		Testplan.accessTestplan().selectTestplanSection("MXF");
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Video");
		Testplan.accessTestplan().selectTestplanSection("DolbyE Audio ");
		Testplan.accessTestplan().selectTestplanSection("Subtitle ");
		Testplan.accessTestplan().gotoTestplanPage();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W227.",1);


		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlan227");
	}
}
