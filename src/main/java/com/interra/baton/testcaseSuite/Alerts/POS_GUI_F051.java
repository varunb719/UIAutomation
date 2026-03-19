package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F051 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<To verify that Create test plan alert is working fine.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F051");
		attributeMap.put("SVN_REVISION", "64735");
	}

	public POS_GUI_F051 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F051.",1);
		/** Get mail details. */
		String Localchecker = SuiteUtility.accessSuiteUtility().getSystemIP();
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","New1");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When","File is verified with Warnings,Task is Started");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Short Notification Alert E-mail");
		alertInfo.put("Send a TCP Message","ON,"+Localchecker+",1729");
		alertInfo.put("Send a UDP Message","ON,"+Localchecker+",1234");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		List<String> list1 = new ArrayList<String>();
		list1.add("New1");
		// Validate alert is exist.
		Alerts.accessAlerts().deleteAlert(list1, "Cancel");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Alert is exist.",1,"EQ",Alerts.accessAlerts().isAlertExists("New1")? 1 : 0, 1);
		// Delete a alert.
		Alerts.accessAlerts().deleteAlert(list1, "OK");
		// Validate alert is exist.
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Alert is not exist.",1,"EQ",Alerts.accessAlerts().isAlertExists("New1") ? 0 : 1, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F051.", 1);
	}

}
