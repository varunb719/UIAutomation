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

public class POS_GUI_W270 {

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
		attributeMap.put("SCENARIO","<Verify that on profiling a file having Dolby E tracks and "
				+ "creating test plan from it, this check gets enabled with proper restriction.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W270");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W270 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W270.",1);
//		String Path = SuiteUtility.accessSuiteUtility().getSharedCustomerStreamPath();
		/********** Profile a file. *************/
//		Folders.accessFolders().profileTask(Path + "/Baton/Baton Customer/JIRA/Astro Malaysia/BTN-25241/3lpcm1dolby-02.mov",new String []{"ALL"});
		String Path = SuiteUtility.accessSuiteUtility().get88Location()+ "/JiraStreamArchive/BTN/Upto_2018/Astro Malaysia/BTN-25241/3lpcm1dolby-02.mov";
		Folders.accessFolders().profileTask(Path ,new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		/********** Generate TestPlan with profiled file. *************/
		ArrayList<String> list= new ArrayList<String>();
		list.add("3lpcm1dolby-02.mov");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"POS_GUI_W270");
		Browser.getBrowserInstance().delay(10);
		/************* Open TestPlan. *******************/
		Testplan.accessTestplan().openTestplan("POS_GUI_W270");
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		HashMap<String, ArrayList<String>> map4 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value4 = new ArrayList<String>();
		value4.add("Check");
		map4.put("DolbyE Track Count", value4);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map4);
		Browser.getBrowserInstance().delay(3);
		int notbetwwen = 0;
		ElementParser restrictparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE");
		WebElement wb = restrictparser.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
			if(elem.getAttribute("role") != null && elem.getAttribute("role").equals("option")){
				if(elem.getText().equals("not between")){
					notbetwwen = 1 ;
					break;
				}
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : not between selected for DolbyE Tracks Count.",1,"EQ",notbetwwen, 1);
		int zero = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)){
			if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("0")){
				zero = 1 ;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 0 enter as value for DolbyE Tracks Count.",1,"EQ",zero, 1);

		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
			if(elem.getAttribute("value") != null && elem.getAttribute("value").equals("2")){
				notbetwwen = 1 ;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 2 enter as value for DolbyE Tracks Count.",1,"EQ",notbetwwen, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W270.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_W270");
	}
}

