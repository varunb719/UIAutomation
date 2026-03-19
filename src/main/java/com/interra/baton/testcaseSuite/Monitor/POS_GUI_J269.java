package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J269 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "POS_GUI_J269: Verify that links displayed  Finished, Aborted, Canceled,  In Queue and In Progress reports above the recent tasks page as the number hyperlink." + 
							"POS_GUI_J270 : Verify that Result Summary displayed  Success, Failure, Warnings  reports above the recent tasks page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J269 , POS_GUI_J270");
		attributeMap.put("SVN_REVISION", "74176");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J269(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J269", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Schedule a file.
		 */
		String path = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams"+ "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Material eXchange Format (MXF) Test Plan");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("Normal");
		verifyFileParams1.addElement(path);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams1);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		Browser.getBrowserInstance().delay(3);
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Verify that Finish is present and count is 1.
		 */
		int labelDisplay =0;
		int valueDisplay=0;
		int value =0;
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("FinishedText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Finished"))) {
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("Finished") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Finished")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Finished label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for finished is displayed.", 1, "EQ", value, 1);
		/**
		 * Check for Failure Count, it should be 1.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("FailureText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Failure"))) {
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("rFailure") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Failure")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Failure label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for failure is displayed.", 1, "EQ", value, 1);
		/**
		 *  Schedule another file , check for in progress and further abort it.
		 */
		String secondPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "Mpeg2TPTStreams"+File.separator+"Echostar" +File.separator+"CUT_1080PHDWatchmanSpray.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("Normal");
		verifyFileParams2.addElement(secondPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(2);
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		/**
		 * Check for In queue Status.
		 */
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		Browser.getBrowserInstance().delay(10);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(2);
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(5);
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("InProgressText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("In Progress"))) {
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("Running") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Running")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Progress label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for In Progress is displayed.", 1, "EQ", value, 1);
		/**
		 * After scheduling abort the task.
		 */
		MonitorTask.accessMonitorTask().AbortAllTaskInProgress();
		Browser.getBrowserInstance().delay(1);
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		/**
		 * Check for Aborted Status on Tasks Page.
		 */
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("AbortedText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Aborted"))) {
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("Aborted") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Aborted")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Aborted label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for Aborted is displayed.", 1, "EQ", value, 1);
		/**
		 * Delete all tasks.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * Change the priority of checker server to secondary.
		 */
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String,String>(); 
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
		Navigator.navigateTo("TASKS");
		/**
		 * Schedule another file for Cancelled status.
		 */
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(3);
		/**
		 * Check for In Queue.
		 */
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("InQueueText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("In Queue")) ){
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("Ready") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Ready")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : In Queue label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for Queue is displayed.", 1, "EQ", value, 1);
		/**
		 * Cancel the file.
		 */
		MonitorTask.accessMonitorTask().CancelAllTaskinQueue();
		/**
		 * Change the priority of checker server to 'Primary'.
		 */
		HashMap<String, String> variable1 = new HashMap<String,String>(); 
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
		Browser.getBrowserInstance().delay(30);	
		Navigator.navigateTo("TASKS");
		WebUtility.accessWebUtility().refreshBrowser();
		/**
		 * Check for Cancelled Label on Tasks page. 
		 */
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("CancelledText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Cancelled")) ){
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("Cancelled") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Cancelled")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Cancelled label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for Cancelled is displayed.", 1, "EQ", value, 1);
		/**
		 * Check for warning in Result.
		 */
		  Vector importtestplan = new Vector();	       
	        String testdata=  readFile(SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump\\TestPlan\\"+"WarningTestPlan.xml");    
	        Object object1 = null ;
	        try {
	                   importtestplan.addElement(testdata);
	                   object1 = AdminBaton.execute("Planner.TestPlans.xmlImport", importtestplan);
	                   if(object1.toString().contains("True")){
	       				TLM.accessTLM().addReport(" [ Report | Testcases ] : Testplan get imported.",1,"EQ", 1, 1);
	       			}else{ 
	       				TLM.accessTLM().addReport(" [ Report | Testcases ] : Testplan get imported.",1,"EQ", 0, 1);
	       				}
	        } 
	        catch (Exception e) {
	              e.printStackTrace();
	        }
	        importtestplan.clear();   
		Browser.getBrowserInstance().delay(3);
		/**
		 * Schedule file with imported test plan to generate warning count.
		 */
		String warningpath = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams"+ "/MXF/10 minutes.mxf";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement("WarningTestPlan");
		verifyFileParams3.addElement("");
		verifyFileParams3.addElement("Normal");
		verifyFileParams3.addElement(warningpath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Verify that Warnings is present and count is 1.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("WarningText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Warnings")) ){
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("rWarning") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Warning")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Warning label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for Warning is displayed.", 1, "EQ", value, 1);
		/**
		 * Schedule another file Main Hoon Don.mp3 with 'Audio Test Plan' to have success count.
 		 */
		String successpath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "MP3"+File.separator+"Main Hoon Don.mp3";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams4 = new Vector();
		verifyFileParams4.addElement("Audio Test Plan");
		verifyFileParams4.addElement("");
		verifyFileParams4.addElement("Normal");
		verifyFileParams4.addElement(successpath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams4);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Verify that Success is present and count is 1.
		 */
		WebUtility.accessWebUtility().refreshBrowser();
		 labelDisplay =0;
		 valueDisplay=0;
		 value =0;
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("SuccessText") && elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Success"))) {
				labelDisplay =1;
			}
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("rSuccess") && null != elem.getAttribute("name") && elem.getAttribute("name").contains("Success")) {
				valueDisplay =1;
				value = Integer.parseInt(elem.getText().trim());
			}
			if(valueDisplay ==1 && labelDisplay ==1){
				break;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Success label is displayed and value is displayed.", 1, "EQ", (labelDisplay ==1 && valueDisplay ==1) ? 1:0, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for Success is displayed.", 1, "EQ", value, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J269", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		Vector vector = new Vector();
		vector.addElement("Warning TestPlan");
		try {
			AdminBaton.execute("Planner.TestPlans.remove", vector);
		} catch (Exception e) {
			e.printStackTrace();
		}
		/**
		 * In case exception occurs, checker must be set a primary.
		 */
		HashMap<String, String> variable1 = new HashMap<String,String>(); 
		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		variable1.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable1);
	}
	public String readFile (String file) {		 
		File fileHandle = new File(file);
		Scanner scanner = null;
		String data = "";
		try {
			scanner = new Scanner(fileHandle);
			while(scanner.hasNext()) {
				data = data + scanner.nextLine().trim();
			}
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		}
		return data;
		
	}
}
