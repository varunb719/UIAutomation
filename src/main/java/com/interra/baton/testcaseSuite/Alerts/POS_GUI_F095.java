package com.interra.baton.testcaseSuite.Alerts;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.NetworkServices;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_F095 {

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
		attributeMap.put("SCENARIO", "<Verify that user having admin right can enable and "
				+ "disable the alert created by other user say planner/user.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F095");
		attributeMap.put("SVN_REVISION", "66225");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_F095 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_F095.", 1);
		/** Get mail details. */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		// Create new alert.
		String page = "Test Plan Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","Alert95");
		alertInfo.put("Test Plan","Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When","File is verified with Warnings,Task is Started");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","Short Notification Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		Browser.getBrowserInstance().delay(5);
		/** Log in with planner. */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		Browser.getBrowserInstance().delay(5);
		/** Disable the alert*/
		List<String> alertlist1 = new ArrayList<String>();
		alertlist1.add("Alert95");
		Alerts.accessAlerts().enableDisableAlert(alertlist1,"Disable");
		Browser.getBrowserInstance().delay(5);
		Alerts.accessAlerts().gotoAlertsPage();
		/** Validation*/
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb)){
			if(elem.getAttribute("src").contains("false")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get disable sucessfully.",1,"EQ",1, 1);
			} else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get disable sucessfully.",1,"EQ",0, 1);
			}
		}
		/** Enable the alert*/
		Browser.getBrowserInstance().delay(5);
		Alerts.accessAlerts().enableDisableAlert(alertlist1,"Enable");
		Alerts.accessAlerts().gotoAlertsPage();
		/** Validation*/
		Browser.getBrowserInstance().delay(3);
		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb1 = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",wb1)){
			if(elem.getAttribute("src").contains("true")){
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get Enable sucessfully.",1,"EQ",1, 1);
			} else{
				TLM.accessTLM().addReport("[REPORT | Testcase] : Alert get Enable sucessfully.",1,"EQ",0, 1);
			}
		}
		// Delete a alert.
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		List<String> list1 = new ArrayList<String>();
		list1.add("Alert95");
		Alerts.accessAlerts().deleteAlert(list1, "OK");
		// Validate alert is exist.
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Alert delete on button work Successfully .. ",1,"EQ",
				Alerts.accessAlerts().isAlertExists("Alert95") ? 0 : 1, 1);
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_95.", 1);
		/**  Delete Alerts.*/
		try{
			AdminBaton.execute("Planner.Alerts.removeAll", new Vector());
			}catch(Exception e){
				e.printStackTrace();
				}
		
		
	}

}
