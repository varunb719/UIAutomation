package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import java.util.Date;  

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class TP_A_0637 {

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
		attributeMap.put("SCENARIO","Verify that last modification date is displayed  in the 'Description' tab for a test plan that has been created from profiling");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0637");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0637 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0637.",1);
		int flag=0;
		
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		
		Folders.accessFolders().profileTask(Path + "/MXFStreams/MediaSet/",new String []{"18384831.mxf"});
		//profileTask(Path + "/MXFStreams/MediaSet/",new String []{"18384831.mxf"});
		//TO BE CHANGED AS PER NEW API FUNCS
		Browser.getBrowserInstance().delay(10);
		
	
		ArrayList<String> input1 = new  ArrayList<String>();
		input1.add("18384831.mxf");
		
		System.out.println("Will generate plan now!");
		
		Profiler.accessProfiler().generateProfiledTestPlan(input1  , "TP_A_0637");
		objBrowser.delay(1);
		TestplanNew.accessTestplanNew().testplanSettingsSection("TP_A_0637", "Description", 1);
		
		String value = TestplanNew.accessTestplanNew().getTestPlanDescriptionValue("Last updated");
		
		Date date = new Date();
		SimpleDateFormat sdfDate = new SimpleDateFormat("dd MMM yy, HH");
		String avalue = sdfDate.format(date);
		System.out.println("DATE ACT>"+avalue);
		System.out.println("DATE VALUE>"+value);
		
		
		if(value.contains(avalue))
			flag=1;
		
		
		TLM.accessTLM().addReport("[REPORT | TP_A_0637 ] VERIFICATION OF VALUE OF UPDATED TIME IN DESCRIPTION. ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0637");
		}

}
