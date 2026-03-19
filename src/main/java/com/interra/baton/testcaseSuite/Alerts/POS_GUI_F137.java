package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

public class POS_GUI_F137 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	// private String JSESSIONID = "";
	// private String ipPort1 = null;
	int HTTP ;
	int TCP ;
	int UDP ;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that after creating Alert from the my alerts section "
				+ "then all Alerts tab should be displayed the pop up for the same.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F137,POS_GUI_F140");
		attributeMap.put("SVN_REVISION", "66005");
	}

	public POS_GUI_F137 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F137.", 1);
		/** Get mail details. */
		HashMap<String, String> data = new HashMap<String, String>();
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/**  Create Task Alert.  */
		String page1 = "Task Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Task Alerts");
		alertInfo.put("When","Task is Completed");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Detailed Alert E-mail");
		Alerts.accessAlerts().addAlerts(page1, alertInfo);
		/**  Create Task Alert.  */
		String page2 = "Test Plan Alerts";
		HashMap<String,String> alertInfo2 = new HashMap<String,String>();
		alertInfo2.put("Name","Test Plan Alerts");
		alertInfo2.put("Test Plan","General eXchange Format (GXF) Test Plan");
		alertInfo2.put("When","Task is Completed");
		alertInfo2.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo2.put("Using Template","Detailed Alert E-mail");
		Alerts.accessAlerts().addAlerts(page2, alertInfo2);
		/**  Create Task Alert.  */
		String page3 = "System Alerts";
		HashMap<String,String> alertInfo3 = new HashMap<String,String>();
		alertInfo3.put("Name","System Alerts");
		alertInfo3.put("When","License issue is detected");
		alertInfo3.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		Alerts.accessAlerts().addAlerts(page3, alertInfo3);
		/** Go to Alert page. */
		Alerts.accessAlerts().gotoAlertsPage();
		Browser.getBrowserInstance().delay(3);
		int count = 0 ; 
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb)) {
			if(elem.getText().equals("Task Alerts") || elem.getText().equals("Test Plan Alerts") || elem.getText().equals("System Alerts")){
				count++;
				}
			}
		TLM.accessTLM().addReport("[REPORT | Testcase] : All alerts displying in All alert tab.",1,"EQ",count, 3);		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_F137.", 1);
		/** Delete Alerts. */
		try {
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}