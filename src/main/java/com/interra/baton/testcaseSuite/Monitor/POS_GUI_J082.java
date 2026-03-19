package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J082 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton display the checkers in Task in Progress page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J082");
		attributeMap.put("SVN_REVISION", "72962");
		attributeMap.put("Edition", "NotStandard,NotSL8");
	}

	public POS_GUI_J082 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J082.", 1);
		/** Change Checker core per task. **/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>(); 
		checkerCore1.put("Allocated Cores", "1");
		checkerCore1.put("Cores per Task", "1");
		checkerCoreMap.put(SuiteUtility.accessSuiteUtility().localChecker(),checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Schedule a task. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "/GXF/Foxtel/296163103.gxf", "General eXchange Format (GXF) Test Plan", "null");
		/**  Goto Task in Progress page. **/
		Browser.getBrowserInstance().delay(10);
		//MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Progress");
		Navigator.navigateTo("Tasks in Progress");
		/** Validate checker name.  **/
		int result = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if(elem.getText().contains(SuiteUtility.accessSuiteUtility().getSystemIP())){
				result = 1;
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton display the checkers in Task in Progress page.",1,"EQ",result, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J082.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}