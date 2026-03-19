package com.interra.baton.testcaseSuite.SCHEDULER;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Vector;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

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

public class POS_GUI_I153 {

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
		attributeMap.put("SCENARIO","<Check that test plan created from profile of "
				+ "j2c files and wav files have proper checks enabled>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I153");
		attributeMap.put("SVN_REVISION","71047");
	}

	public POS_GUI_I153 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I153.",1);
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		/** Profile a file. **/
		Folders.accessFolders().profileTask(Path + "/BatonQA/BatonTestingSetup"
				+ "/BatonQA/JIRA_Issues/btn-11901/000000.j2c",new String []{"ALL"});
		Profiler.accessProfiler().waitForTaskFinished();
		Profiler.accessProfiler().gotoProfiler();
		ArrayList<String> list= new ArrayList<String>();
      	list.add("000000.j2c");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan153");
		/** Open Testplan. **/
		Testplan.accessTestplan().openTestplan("Testplan153");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		map.put("High Frequency Noise", value);
		map.put("Overmodulation", value);
		map.put("Audio Artifacts", value);
		map.put("Misplaced Channels", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/** Change Required checks */
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		map1.put("Chroma Change", value);
		map1.put("Moire Pattern", value);
		map1.put("Mosquito Noise", value);
		map1.put("Telecine", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I153.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/** Remove TestPlan. */
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan153");
	}
}

