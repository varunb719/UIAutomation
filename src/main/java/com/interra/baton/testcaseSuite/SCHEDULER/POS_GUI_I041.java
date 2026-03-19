package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_I041 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that task gets reattempted if checker is shut down.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I041");
		attributeMap.put("SVN_REVISION", "73239");
	}
	/**  Checker stopped testcases. **/
	public POS_GUI_I041(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I041.", 1);
		if(true)
			return;
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedLargeStreamPath()
				+ "/GXF/Foxtel/296163103.gxf", "General eXchange Format (GXF) Test Plan", "null");
		Browser.getBrowserInstance().delay(160);

		//		/ Stop the checker server

		if (SuiteUtility.accessSuiteUtility().executeCommand("net stop \"Baton Checker Server\"", "successfully"))
			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 1, 1);
		else {
			objBrowser.objTLM.addReport("STEP: Checker Server Stopped Successfully.", 0, "EQ", 0, 1);
			return;
		}

		Browser.getBrowserInstance().delay(15);

		//		/ Start the checker server
		if (SuiteUtility.accessSuiteUtility().executeCommand("net start \"Baton Checker Server\"", "successfully")) {
			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 1, 1);
		} else {
			objBrowser.objTLM.addReport("STEP: Checker Server Started Successfully.", 0, "EQ", 0, 1);
			return;
		}

		int i = 0;
		outer:for(i=0;i<3;i++) {
			SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
			SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
			try{
				for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
						ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {

					if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("status_aborted.png")) {
						this.objBrowser.objTLM.addReport(" [Report::Scheduler] : The file has been aborted ", 1, "EQ", 1,
								1);
						break outer;
					}
				}
			}
			catch(Exception e){
				this.objBrowser.objTLM.addReport(" [Report::Scheduler] : The file has been aborted ", 1, "EQ", 0,
						1);
			}
		}

		MonitorTask.accessMonitorTask().waitForTaskFinished();
		int flag =0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				ElementParser.accessParser().processElementAsForm("SEARCHTABLE").getElementObj())) {

			if(elem.getText()!=null && elem.getText().equals("296163103.gxf")){

				flag = 1;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [Report::MonitorTask] : The aborted file has been rescheduled", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_I041 ..... ", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		/** Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

	}

}
