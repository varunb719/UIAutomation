package com.interra.baton.testcaseSuite.Monitor;

import java.io.IOException;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J092 {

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
		attributeMap.put("SCENARIO", "<Verify that Baton rescheduled all the aborted tasks in "
				+ "All Task if user click on Reschedule all  aborted task.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J092");
		attributeMap.put("SVN_REVISION", "63609");
	}

	public POS_GUI_J092 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J092.",1);
		/**  Schedule a file.  */
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/C2614501.gxf","General eXchange Format (GXF) Test Plan" ,"null");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "/GXFStreams/Astral/HD056849.gxf","Global Test Plan With all check enable","null");
		/**  Wait for completion of file.  */
		Browser.getBrowserInstance().delay(2);
		MonitorTask.accessMonitorTask().adminAction("Abort All Running Tasks");
		Browser.getBrowserInstance().delay(5);
		/**  Reschedule All Aborted Tasks.  */
		MonitorTask.accessMonitorTask().adminAction("Reschedule All Aborted Tasks");
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/** Validation Point. **/
		int result = 0 ;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a",
				 ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			 if(elem.getText().trim().equals("HD056849.gxf")){
				 result += 1;
				 }
			 }
		TLM.accessTLM().addReport("[REPORT | Testcase] : Baton rescheduled all the aborted tasks in "
				+ "All Task if user click on Reschedule all  aborted task.",1,"EQ",result, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_J092.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
	}

}
