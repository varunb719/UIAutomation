package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J109 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to open the HTML verification report for "
				+ "Tasks Completed(Pass) by clicking on Result Flag");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J109");
		attributeMap.put("SVN_REVISION", "72962");
	}

	public POS_GUI_J109 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J109.", 1);
		/* 
		Stream :-\\192.168.4.66\sas\Baton Regression\Oliver_Data\Data1\TestStreams\H264Bitstreams\Allegro\Allegro_INTER_CABAC_08_DEMO_L40_5x6.26l
		Test Plan : Default Video Test Plan.
		*/
		
		
		/** Schedule file. **/
		String FilePath1 =SuiteUtility.accessSuiteUtility().getSharedStreamPath() +"\\H264Bitstreams\\Allegro\\Allegro_INTER_CABAC_08_DEMO_L40_5x6.26l";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Video Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(FilePath1);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams);
		} 
		catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		/** Schedule a task. **/
		Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath() 
				+ "\\H264Bitstreams\\Allegro\\Allegro_INTER_CABAC_08_DEMO_L40_5x6.26l","Video Test Plan","null");
		/* 1) Analyse above stream. */		
		/*2) Navigate to Recent Task and wait for  stream analysis to complete. */
		/**  Wait for completion of file.  */
		MonitorTask.accessMonitorTask().waitForTaskFinished();		
		/*
		 At Step 2.Flag should become green colured after stream analysis.
		Status should be 'Task is completed'.
		 */
		WebElement FlagValue = VerificationReport.accessVerificationReport().getColumnData("Allegro_INTER_CABAC_08_DEMO_L40_5x6.26l", "ResultAfterReview");
		TLM.accessTLM().addReport("[Monitor | POS_GUI_J109 ] : Flag should become green colured after stream analysis", FlagValue.getAttribute("src").contains("result_success"));
	
		WebElement StatusValue = VerificationReport.accessVerificationReport().getColumnData("Allegro_INTER_CABAC_08_DEMO_L40_5x6.26l", "Status");
		StatusValue.click();
		System.out.println(SuiteUtility.accessSuiteUtility().getValue("Task is completed"));
		
		String tooltipText = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);	
		System.out.println(tooltipText);
		TLM.accessTLM().addReport("[Monitor | POS_GUI_J109 ] : Status should be 'Task is completed", tooltipText.contains(SuiteUtility.accessSuiteUtility().getValue("Task is completed")));
		
		/* 3)Click flag for above task. */
		WebElement FlagValue1 = VerificationReport.accessVerificationReport().getColumnData("Allegro_INTER_CABAC_08_DEMO_L40_5x6.26l", "ResultAfterReview");
		FlagValue1.click();
		/* 	At Step 3.Report should open as if open by clicking on stream name link */
		String parentHandle = this.objBrowser.getDriverInstance().getWindowHandle();		
		for (String winHandle : this.objBrowser.getDriverInstance().getWindowHandles()) {
			this.objBrowser.getDriverInstance().switchTo().window(winHandle); 
			// switch focus of WebDriver to the next found window handle
			TLM.accessTLM().addReport("[Monitor | POS_GUI_J109] : switch focus of WebDriver to the next found window handle", 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J109.", 1);
		/**  Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try{
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
	}
}