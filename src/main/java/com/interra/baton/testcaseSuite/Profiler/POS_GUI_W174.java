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

public class POS_GUI_W174 {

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
		attributeMap.put("SCENARIO","<Verify that user can profile a DTS stream.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W174 ,POS_GUI_W175");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W174 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// TODO : Validate with VR info
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W174.",1);
		/** Profile a task. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		Folders.accessFolders().profileTask(Path + "/DTSAudio/MPEG-4/DTSTestReel_Hi_HR_48_24_6Ch_3840.mp4" ,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		Profiler.accessProfiler().waitForTaskFinished();
		/** Create a testplan. **/
		ArrayList<String> list= new ArrayList<String>();
      	list.add("DTSTestReel_Hi_HR_48_24_6Ch_3840.mp4");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan174");
		/** Open testplan. **/
		Testplan.accessTestplan().openTestplan("Testplan174");
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W174.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan174");
	}
}
