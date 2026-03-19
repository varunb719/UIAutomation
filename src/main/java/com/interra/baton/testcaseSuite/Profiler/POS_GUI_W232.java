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

public class POS_GUI_W232 {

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
		attributeMap.put("SCENARIO","<Check that the new section of DVB subtitle is present if we create a testplan from profile report.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W232");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W232 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W232.",1);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath();
		/************* Profile a file. *******************/
		Folders.accessFolders().profileTask(Path + "/Mpeg2TPTStreams/hdfx7_capture_05.m2t",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		/************* Open VR of file.  *******************/
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("hdfx7_capture_05.m2t");
		Browser.getBrowserInstance().delay(3);
		Profiler.accessProfiler().generateTestPlanInVR("Testplan232");
		/************* Close VR of file. *******************/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("Testplan232");
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		HashMap<String, ArrayList<String>> map4 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value4 = new ArrayList<String>();
		value4.add("Check");
		map4.put("DVB Subtitle", value4);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map4);
		Browser.getBrowserInstance().delay(3);
		int notbetwwen = 0;
		ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
		WebElement wb1 = restrictparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", wb1)){
			if(elem.getAttribute("title") != null && elem.getAttribute("title").equals("Select Languages")){
				if(elem.getText().equals("English")){
					notbetwwen = 1 ;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : new section of DVB subtitle is present if we create a testplan from profile report.",1,"EQ",notbetwwen, 1);
		int lang = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb1)){
			if(elem.getText().equals("DVB Subtitle Language")){
				lang = 1 ;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : new section of DVB subtitle is present if we create a testplan from profile report.",1,"EQ",lang, 1);



	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W232.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan232");
	}
}
