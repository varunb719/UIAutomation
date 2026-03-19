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

public class POS_GUI_W223 {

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
		attributeMap.put("SCENARIO","<Verify that files get profiled successfully and "
				+ "created test plan has support  of WebVTT Subtitle format.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W223");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W223 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W223.",1);
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		/************* Profile a file. *******************/
//		Folders.accessFolders().profileTask(Path + "/Baton/Baton Customer/JIRA/Directv/BTN-8415"
//				+ "/WebVtt/content68/WebVTT1/output7_6_43.vtt",new String []{"ALL"});
		String profilepath = Path + "/JiraStreamArchive/BTN/Upto_2018/Directv/BTN-8415/WebVtt/content68/WebVTT1/output7_6_43.vtt";
				Folders.accessFolders().profileTask(Path + "/JiraStreamArchive/BTN/Upto_2018/Directv/BTN-8415"
						+ "/WebVtt/content68/WebVTT1/output7_6_43.vtt",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		ArrayList<String> list= new ArrayList<String>();
		list.add("output7_6_43.vtt");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan223");
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan223");
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W223.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan223");
	}
}
