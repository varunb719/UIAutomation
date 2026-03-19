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

public class POS_GUI_W239 {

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
		attributeMap.put("SCENARIO","<Verify that if we create profiler test plan then "
				+ "Mpeg2TS -> PCR Duration -> FastMode (Setting) check should be true.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W239");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W239 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W239.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/********** Profile a file. *************/
		Folders.accessFolders().profileTask(Path + "/Mpeg2TPTStreams/Aladin.mpg",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/********** Generate TestPlan with profiled file. *************/
		ArrayList<String> list= new ArrayList<String>();
		list.add("Aladin.mpg");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan239");
		/********** Open TestPlan. *************/
		Testplan.accessTestplan().openTestplan("Testplan239");
		/********** Select Required Section. *************/
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		/********** Get Details of required Feature. *************/
		ArrayList<String> FeatureList = new ArrayList<String>(); 
		FeatureList.add("PCR Duration");
		HashMap<String, HashMap<String , String>> data = Testplan.accessTestplan().getFeturesLogAndCheck(FeatureList);
		System.out.println(data);
		/********** Validate The log and checks. *************/
		if(data.get("PCR Duration").get("Log").equals("OFF")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : PCR Duration type features log is disable. ",	1,"EQ",1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : PCR Duration type features log is disable.",1,"EQ",0, 1);
		}

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W239.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan239");
	}
}

