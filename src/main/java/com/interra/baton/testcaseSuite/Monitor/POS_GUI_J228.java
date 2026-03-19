package com.interra.baton.testcaseSuite.Monitor;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J228 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that without selecting any of the tasks and clicking on “Change Priority” button, Baton prompt for the message as popup to select the task in the GUI.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J228");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public POS_GUI_J228(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J228", 1);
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
		 * Schedule five tasks.
		 */
		List<String> fileList = new ArrayList<String>();
		fileList.add("BahamasHarbourIsl_20081117_movie_mpg.ts");
		fileList.add("CUT_1080PHDWatchmanSpray.mpg");
		fileList.add("CUT_FVODGranTorino_DD_end.mpg");
		fileList.add("CUT_LOWER_LEARNING.mpg");
		fileList.add("CUT2_CH_IPVOD_AmdericanV.ts");
		
		String path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+ File.separator + "Echostar" + File.separator+"BahamasHarbourIsl_20081117_movie_mpg.ts";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams1 = new Vector();
		verifyFileParams1.addElement("Global Test Plan With all check enable");
		verifyFileParams1.addElement("");
		verifyFileParams1.addElement("High");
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
		String secondPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+ File.separator + "Echostar" + File.separator+"CUT_1080PHDWatchmanSpray.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams2 = new Vector();
		verifyFileParams2.addElement("Global Test Plan With all check enable");
		verifyFileParams2.addElement("");
		verifyFileParams2.addElement("High");
		verifyFileParams2.addElement(secondPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams2);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String thirdPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+ File.separator + "Echostar" + File.separator+"CUT_FVODGranTorino_DD_end.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams3 = new Vector();
		verifyFileParams3.addElement("Global Test Plan With all check enable");
		verifyFileParams3.addElement("");
		verifyFileParams3.addElement("High");
		verifyFileParams3.addElement(thirdPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams3);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String fourthPath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+ File.separator + "Echostar" + File.separator+"CUT_LOWER_LEARNING.mpg";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams4 = new Vector();
		verifyFileParams4.addElement("Global Test Plan With all check enable");
		verifyFileParams4.addElement("");
		verifyFileParams4.addElement("High");
		verifyFileParams4.addElement(fourthPath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams4);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		String fifthpath = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + File.separator + "Mpeg2TPTStreams"+ File.separator + "Echostar" + File.separator+"CUT2_CH_IPVOD_AmdericanV.ts";
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams5 = new Vector();
		verifyFileParams5.addElement("Global Test Plan With all check enable");
		verifyFileParams5.addElement("");
		verifyFileParams5.addElement("High");
		verifyFileParams5.addElement(fifthpath);
		/*******************************************************************/
		try {
			AdminBaton.execute("Tasks.verifyFile", verifyFileParams5);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}
		Browser.getBrowserInstance().delay(1);
		/**
		 * Navigate to Tasks in Queue.
		 */
		MonitorTask.accessMonitorTask().selectMenuOfTasksPage("Tasks in Queue");
		Browser.getBrowserInstance().delay(2);
		/**
		 * Verify if the tasks list is available inside 'Tasks in Queue'
		 */
		int count =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", 
				ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj())) { 
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("FileNameLink") && fileList.contains(elem.getText())) {
				count ++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Tasks are present in Tasks in Queue.", 1, "EQ", (count > 0)? 1: 0, 1);
		/**
		 * Verify 'Change Priority' Button appears and is greyed out.
		 */
		outer : for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if(null != elem.getAttribute("name") && elem.getAttribute("name").equals("Priority") && elem.getText().equals("Change Priority")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Change Priority Button is displayed. ", 1, "EQ", (elem.isDisplayed()) ? 1:0 , 1);
				for (WebElement ele : ElementParser.accessParser().getListOfParentElements(elem)) {
					if(null != ele.getAttribute("data-dojo-attach-point") && ele.getAttribute("data-dojo-attach-point").contains("prioritybtn")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Change Priority Button is disabled. ", 1, "EQ", (ele.getAttribute("class").contains("Disabled")) ? 1:0 , 1);
						break outer;
					}
				}
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Testcase execution completed. ", 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_J228", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");

		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}