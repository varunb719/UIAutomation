package com.interra.baton.testcaseSuite.Profiler;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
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
import com.interra.baton.library.appSpecificLib.Checkers;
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

public class POS_GUI_W206 {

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
		attributeMap.put("SCENARIO","<Verify that Baton is able to profile the DCP stream "
				+ "correctly and user is able to generate the test plan with correct node details as in VR.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W206");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W206 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W206.",1);
		/************* Delete Extension. *******************/
		ArrayList<String> Ext = new ArrayList<String>();
		Ext.add("xml");
		Folders.accessFolders().deleteIgnoredFiles(Ext);
		Browser.getBrowserInstance().delay(5);
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation();
		Folders.accessFolders().profileTask(Path + "/Baton Regression/BatonQA/StreamsforPriorityRegression"
				+ "/PackageFormat/DCP/ADIEUX-A-LA-REINE_TLR_F_FR-XX_FR_51_2K_ADVI_20120220_ECL_OV/"
				+ "CPL_c639123c-8045-48bc-b113-18be8e968ebb.xml",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("ADIEUX-A-LA-REINE_TLR_F_FR-XX_FR_51_2K_ADVI_20120220_ECL_OV");
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().generateTestPlanInVR("Testplan206");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan206");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("BWF Audio");

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W206.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copied MPEG-2 Transport Test Plan");
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan206");
		Folders.accessFolders().addPatternExtension("xml", "Extension");
	}
}
