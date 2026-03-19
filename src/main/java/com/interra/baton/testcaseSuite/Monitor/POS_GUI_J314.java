package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J314 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that In Queue and 'In Progress' status are shown in the task page even if tasks are not present in 'In Queue' and 'In Progress'.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J314");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J314(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J314", 1);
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
		String secondPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath()+ File.separator + "Mpeg2TPTStreams"+File.separator+"" + File.separator+"Echostar" +File.separator+"CUT_1080PHDWatchmanSpray.mpg";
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
		/**
		 * Wait for task to get finish.
		 */
		MonitorTask.accessMonitorTask().waitForTaskFinished();
		/**
		 * Check for In queue Status.
		 */
		int labelDisplay =0;
		int valueDisplay=0;
		int value =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("InProgressText") && elem.getText().contains("In Progress")) {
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
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for In Progress is displayed" + value +" as no task is in In progress Status.", 1, "EQ", value, 0);
		/**
		 * Check for In Queue.
		 */
		labelDisplay =0;
		valueDisplay=0;
		value =0;
		Navigator.navigateTo("PLANNER");
		Navigator.navigateTo("TASKS");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("InQueueText") && elem.getText().contains("In Queue")) {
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
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct value for In Queue is displayed" + value +" as no task is in In progress Status.", 1, "EQ", value, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J314", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}
