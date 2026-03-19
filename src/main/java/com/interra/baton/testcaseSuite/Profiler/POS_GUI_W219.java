package com.interra.baton.testcaseSuite.Profiler;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_W219 {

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
		attributeMap.put("SCENARIO","<check that proper test plan is generated from the profile "
				+ "report if absolute path is given in the key of HLS file, all the checks are present.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_W219");
		attributeMap.put("SVN_REVISION","68324");
	}

	public POS_GUI_W219 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_W219.",1);
//		String Path = SuiteUtility.accessSuiteUtility().getSharedBackupCustomerStreamPath();
		String Path = SuiteUtility.accessSuiteUtility().get88Location();
		/********** Profile a file. *************/
//		Folders.accessFolders().profileTask(Path + "/Baton/Baton Customer/JIRA/"
//				+ "Clearleap/BTN-13664/MLB/master_wired.m3u8",new String []{"ALL"});
		Folders.accessFolders().profileTask(Path + "/JiraStreamArchive/BTN/Upto_2018/"
				+ "Clearleap/BTN-13664/MLB/master_wired.m3u8",new String []{"ALL"});
		Profiler.accessProfiler().gotoProfiler();
//		Browser.getBrowserInstance().delay(810);	
		Profiler.accessProfiler().waitForTaskFinished();
		/********** Generate TestPlan with profiled file. *************/
		ArrayList<String> list= new ArrayList<String>();
		list.add("master_wired.m3u8");
		Profiler.accessProfiler().generateProfiledTestPlan(list,"Testplan219");
		/********** Open TestPlan. *************/
		Testplan.accessTestplan().openTestplan("Testplan219");
		/********** Select Required Section. *************/
		Testplan.accessTestplan().selectTestplanSection("MPEG-2 Transport");
		Testplan.accessTestplan().selectTestplanSection("H.264 Video");
		Testplan.accessTestplan().selectTestplanSection("AAC Audio");
		Testplan.accessTestplan().selectTestplanSection("Subtitle");

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_W219.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllProfiledTasksAPI();
		/********************** Remove TestPlan *************************/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Testplan219");
	}
}

