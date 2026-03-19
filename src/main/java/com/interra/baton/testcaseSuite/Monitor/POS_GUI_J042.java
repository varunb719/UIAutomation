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
import org.openqa.selenium.interactions.Actions;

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

public class POS_GUI_J042 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that message will be shown in the Task in Progress page "
				+ "and Task in Queue page if no checker is registered with Baton.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J042");
		attributeMap.put("SVN_REVISION", "72962");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J042 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J042.", 1);
		/** Change checker priority.  **/
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
		/** Schedule a large file.  **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "/GXF/Foxtel/296163103.gxf", "General eXchange Format (GXF) Test Plan", "null");
		/** Goto progress page.  **/
		MonitorTask.accessMonitorTask().gotoSelectedTaskPages("Tasks in Queue");
//		Navigator.navigateTo("Tasks in Queue");
		Browser.getBrowserInstance().delay(5);
		/**  Check message */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TASK_QUEUE_MSG");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL",wb)){
			// All (1) registered checker(s) are backup checkers. Tasks in queue won't be processed.
			  
			System.out.println("################3");
			System.out.println("Text = " + elem.getText());

			System.out.println("################3");
			SuiteUtility.accessSuiteUtility().dyn_values.put("%(numCheckers)s", "1");
			System.out.println(SuiteUtility.accessSuiteUtility().dyn_values.put("%(numCheckers)s", "1"));
			System.out.println("TEST "+SuiteUtility.accessSuiteUtility().getValue("\"All %(numCheckers)s registered checker(s) are backup checkers. Tasks in queue won't be processed.\""));
			//System.out.println(SuiteUtility.accessSuiteUtility().getValue("\"All "+ 1 +" registered checker(s) are backup checkers. Tasks in queue won't be processed.\""));
			if(elem.getText().contains
					(SuiteUtility.accessSuiteUtility().getValue("\"All %(numCheckers)s registered checker(s) are backup checkers. Tasks in queue won't be processed.\""))){
				this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Proper message is given for "
						+ "Secondary Checker.", 1, "EQ",1, 1);
				return;
			}
		}
		this.objBrowser.objTLM.addReport(" REPORT | TestCases ] : Proper message is given for Secondary Checker.", 1, "EQ",0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J042.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
		//	AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable);	
	}
}