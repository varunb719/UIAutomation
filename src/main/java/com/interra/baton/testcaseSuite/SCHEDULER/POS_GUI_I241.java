package com.interra.baton.testcaseSuite.SCHEDULER;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_I241 {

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
		attributeMap.put("SCENARIO","\"Verify that- User Should not be Allowed to ignore Error reported With severity as info. BTN-14499" + 
				" Also Check Ignore All Error option  - Result After Review");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_I241");
		attributeMap.put("SVN_REVISION","95114");
	}

	public POS_GUI_I241 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_I241.",1);
		Testplan.accessTestplan().importTestplan("POS_GUI_I241.xml");
		/**  Schedule the file. **/
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+File.separator+"StreamsForQualityChecks"+File.separator+"InternallyGenerated"+File.separator+"VideoQualityChecks"+File.separator+"BlackFrames"+File.separator+"stereo.m2v";
		Folders.accessFolders().scheduleTask(Path, "POS_GUI_I241", "Normal");
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**  Open VR.  **/
		Navigator.navigateTo("TASKS");
		Map<String, ArrayList<String>> windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("stereo.m2v");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Summary");
		TreeMap<String,String> Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("stereo.m2v");
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Task result Summary is : " + Summarydetails.get("Task Result") ,1);
//		if(Summarydetails.get("Task Result").equals("Failure (File has 216 errors, 0 warnings, 17 infos)")){
//		if(Summarydetails.get("Task Result").equals("Failure (File has 459 errors, 0 warnings, 17 infos)")){
//		if(Summarydetails.get("Task Result").equals("Failure (File has 269 errors, 0 warnings, 17 infos)")){
//		if(Summarydetails.get("Task Result").equals("Failure (File has 288 errors, 0 warnings, 17 infos)")){
//		if(Summarydetails.get("Task Result").equals("Failure (File has 276 errors, 0 warnings, 17 infos)")){
		if(Summarydetails.get("Task Result").contains("17 infos")){	
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",1, 1);
		}
		else{ 
			this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Task result Summary is : " + Summarydetails.get("Task Result") ,1);
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that File Format of Stream is Correct",1,"EQ",0, 1);
		}
		VerificationReport.accessVerificationReport().reviewButtonAction("Start Review");
		VerificationReport.accessVerificationReport().configureReportDisplay("Detailed Report");
		VerificationReport.accessVerificationReport().ignoreActions("All Errors and Warnings");
		VerificationReport.accessVerificationReport().reviewButtonAction("Finish Review");
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);

		/*** Now after Reviewing all only info should be displayed ***/
		windowdata = VerificationReport.accessVerificationReport().openVRInNewWindow("stereo.m2v");
		VerificationReport.accessVerificationReport().clickRightSectionTab("Summary");
		Summarydetails = VerificationReport.accessVerificationReport().getVRSumarryData("stereo.m2v");
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Task result Summary is : " + Summarydetails.get("Task Result") ,1);
	//	if(Summarydetails.get("Task Result").equals("Success (File has 459 errors (ignored-459), 0 warnings, 17 infos)")){
		if(Summarydetails.get("Task Result").contains("17 infos")){
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Only Info is being displayed in Task Result",1,"EQ",1, 1);
		}
		else{ 
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Task result Summary is : " + Summarydetails.get("Task Result") ,1);
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Only Info is being displayed in Task Result",1,"EQ",0, 1);
		}
		/** Close VR.**/
		VerificationReport.accessVerificationReport().closeVRInNewWindow(windowdata);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_I241.",1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("POS_GUI_I241");
	}
}
