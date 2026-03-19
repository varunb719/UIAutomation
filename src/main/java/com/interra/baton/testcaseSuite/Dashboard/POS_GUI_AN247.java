package com.interra.baton.testcaseSuite.Dashboard;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AN247 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO"," Verify that �Task� tab is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AN247");
		attributeMap.put("SVN_REVISION","74176");	
	}
	public POS_GUI_AN247 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_K005",	1);

		/**  Delete Task. */
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();

		Browser.getBrowserInstance().delay(3);
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ "/MXFStreams/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);	
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(),1,"EQ",0, 1);
			return;
		} 

		/**  Wait for Task to schedule. **/
		MonitorTask.accessMonitorTask().waitForTaskFinished();

		/**  Click on Health Summary Tab **/

		WebElement wb = ElementParser.accessParser().processElementAsForm("TOP_HEADER").getElementObj();

		

		Dashboard.accessDashBoards().goToBatonHealthPage("Tasks");
		

		int canvas_flag = 0;
		int total_task_flag = 0;
		WebElement taskResult = SuiteUtility.accessSuiteUtility().getDivElementText("Failed Tasks");
		WebElement taskpercentage = SuiteUtility.accessSuiteUtility().getDivElementText("100%");
		if(taskResult.isDisplayed() && taskpercentage.isDisplayed()) {
			total_task_flag = 1;
		}

		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Page open having Percentage of Total Task Status and Task Result!!.",1,"EQ", 
				total_task_flag,1);

		WebElement taskStatusSummary = SuiteUtility.accessSuiteUtility().getDivElementText("Tasks Status Summary");
		WebElement taskResultSummary = SuiteUtility.accessSuiteUtility().getDivElementText("Tasks Result Summary");
		if(taskStatusSummary.isDisplayed() && taskResultSummary.isDisplayed()) {
			canvas_flag = 1;
		}
	   


		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Pie chart of Task Result Summary and Task Status Summary!!.",1,"EQ", 
				canvas_flag,1);
	}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_K005",1); 
		
	}
}

