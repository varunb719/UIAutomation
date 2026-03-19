package com.interra.baton.testcaseSuite.Monitor;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_J219 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that in Baton, when tasks in queue, a �Change Priority� button is added up in the GUI ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_J219");
		attributeMap.put("SVN_REVISION", "63128");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_J219(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_J219.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable = new HashMap<String, String>();
		variable.put(Localchecker, "Secondary");
		Checkers.accessCheckers().changesCheckerPriority(variable);
//		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams//MP3";
//		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "//AAC//ConformanceBitStreams//aac_lc";
		String Path1 = SuiteUtility.accessSuiteUtility().getFTPLocation() + "TestStreams/MP3";
		String Path = SuiteUtility.accessSuiteUtility().getSharedStreamPath() + "/AAC/ConformanceBitStreams/aac_lc";

		// To schedule more than 9 files.
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Vector verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path1);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		

		// To schedule more than 9 files.
		Browser.getBrowserInstance().delay(3);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		verifyFileParams = new Vector();
		verifyFileParams.addElement("Global Test Plan");
		verifyFileParams.addElement("");
		verifyFileParams.addElement("High");
		verifyFileParams.addElement(Path);
		try {
			AdminBaton.execute("Tasks.verifyFolder", verifyFileParams);
		} catch (Exception e2) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : File not get scheduled." + e2.getMessage(), 1, "EQ", 0,
					1);
			return;
		}

		// To go to the Tasks in queue page.
		Navigator.navigateTo("Tasks in Queue");
//		ArrayList<String> list = new ArrayList<String>();
//		list.add("ABC");
//		list.add("abc.h264");
//		list.add("ABC.mxf");
//		list.add("aBcSDf.ts");
//		MonitorTask.accessMonitorTask().changePriorityOfTaskInQueue(list, "Change Priority", "High");
		Browser.getBrowserInstance().delay(2);
		WebElement inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("ABC");
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbnox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename : ABC ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox once again before filename : ABC ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		Browser.getBrowserInstance().delay(2);
		inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("abc.h264");
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename : abc.h264 ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox once again before filename : abc.h264 ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		Browser.getBrowserInstance().delay(2);
		inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("ABC.mxf");
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename : ABC.mxf ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox once again before filename : ABC.mxf ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		Browser.getBrowserInstance().delay(2);
		inputElem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("aBcSDf.ts");
		if(inputElem == null ){
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : input Checkbox before Text is not found.", 1);
		}else {
			TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox before filename : aBcSDf.ts ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
			Browser.getBrowserInstance().delay(2);
			if(!inputElem.isSelected()) {
				TLM.accessTLM().addReport("[Report |executeTestcase] : Clicked on checkbox once again before filename : aBcSDf.ts ", 1, "EQ", WebUtility.accessWebUtility().clickElement(inputElem), 1);
				Browser.getBrowserInstance().delay(2);
			}
		}
		Browser.getBrowserInstance().delay(2);
		
		/**
		 * Verify 'Change Priority' Button appears and click on the arrow to
		 * change the priority.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj())) {
			if (null != elem.getAttribute("name") && elem.getAttribute("name").equals("Priority")
					&& elem.getAttribute("class").contains("arrowicon")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Arrow Icon. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		/**
		 * Select the updated priority from the list.
		 */
		Browser.getBrowserInstance().delay(5);
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("PRIORITY_BUTTON_PANEL").getElementObj())) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").trim().equals("PriorityLow")
					&& elem.getText().contains(SuiteUtility.accessSuiteUtility().getValue("Low"))) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase ]: Click on Low Priority.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		
		int toaster = SuiteUtility.accessSuiteUtility().verifyToastContent("Priority changed for 4 task(s)");
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_J219 ] :  Change in priority option found to be correctly working .............",
				1, "EQ", toaster, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_J219.", 1);

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		HashMap<String, String> variable2 = new HashMap<String, String>();
		variable2.put(Localchecker, "Primary");
		Checkers.accessCheckers().changesCheckerPriority(variable2);

		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}