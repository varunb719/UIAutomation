package com.interra.baton.testcaseSuite.Checker;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_E094 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that Baton would take as much tasks as set in the "
				+ "allowed core limit if allowed core limit=core per task.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E094");
		attributeMap.put("SVN_REVISION", "64227");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_E094(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E094.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		int flag = 0;
		/** Edit Checker core per task.*/
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "2");
		checkerCore1.put("Cores per Task", "2");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/** Schedule a task.*/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "\\AAC\\GeneratedStreams\\AACSSR22050\\cow2.aac","Video Test Plan" ,"null");
		/** Wait for task finished.*/
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {
			if(elem.getText().contains("cow2")){
				this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Correct file is scheduled.", 1, "EQ",1,1);
				flag +=1;
				break;
				}
			}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Only one file is scheduled "
				+ "when allowed core and core per task are equal.", 1, "EQ",flag,1);
	}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E094.", 1);
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String,HashMap<String , String>> checkerCoreMap = new HashMap<String,HashMap<String , String>>();
		HashMap<String , String> checkerCore1 = new HashMap<String , String>();
		checkerCore1.put("Allocated Cores", "3");
		checkerCore1.put("Cores per Task", "3");
		checkerCoreMap.put(Localchecker,checkerCore1 );
		Checkers.accessCheckers().editCheckerCore(checkerCoreMap);
		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
	}

}



