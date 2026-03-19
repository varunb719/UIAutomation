package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_S0634 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the user will not be able to delete any associated Email Template when Baton is logged in with  Planner or user or viewer role.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0634");
		attributeMap.put("SVN_REVISION", "72645");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_S0634(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0634 ...",
				1);

		//To create a task alert
		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();

		String page = "Test Plan Alerts";
		HashMap<String, String> alertInfo = new HashMap<String, String>();
		alertInfo.put("Name", "New1");
		alertInfo.put("Test Plan", "Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When", "File is verified with Warnings,Task is Started");
		alertInfo.put("Send an E-mail alert", "ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template", "Short Notification Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by", "All Users");
		Alerts.accessAlerts().addAlerts(page, alertInfo);

		//Login with planner.
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		
		Browser.getBrowserInstance().delay(3);
		
		try {
			Home.accessHome().batonLogin("viewer", "viewer", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		
		
		// To delete the email alert template.
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
//		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		WebElement wb = elementparser.getElementObj();
//		
//
//		TLM.accessTLM().addReport("[ REPORT | TestCase ] :  Delete button successfully not found for the viewer login.. ", 1, "EQ",
//				WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 0 ? 1 : 0, 1);
		WebElement delete = SuiteUtility.accessSuiteUtility().getSpanElementText("Delete");
		int count = 0;
		if(delete==null) {
			count = 1;
		}
		TLM.accessTLM().addReport("[ REPORT | TestCase ] :  Delete button successfully not found for the viewer login.. ", 1, "EQ", count, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0634", 1);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			System.out.println("Alreday baton is logout");
		}
		
		Browser.getBrowserInstance().delay(3);
		
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			System.out.println("Baton is login state");
		}
		List<String> list1 = new ArrayList<String>();
		list1.add("New1");
		Alerts.accessAlerts().deleteAlert(list1, "OK");
	}
}