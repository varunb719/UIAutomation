package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0631 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that for every email template that is associated with an Task alert, a message will be displayed in the confirmation box for delete , stating that this email template might be in use when user Logs in with admin role.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0631");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0631(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0631 ...",
				1);

		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();

		String page = "Test Plan Alerts";
		HashMap<String, String> alertInfo = new HashMap<String, String>();
		alertInfo.put("Name", "New1");
		alertInfo.put("Test Plan", "Material eXchange Format (MXF) Test Plan");
		alertInfo.put("When", "File is verified with Warnings,Task is Started");
		alertInfo.put("Send an E-mail alert", "ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template", "Short Notification Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by", "All Users");
		// Create new alert.
		Alerts.accessAlerts().addAlerts(page, alertInfo);

		
		// To delete the email alert template.
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		try {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Short Notification Alert E-mail", "CheckBox",
					"ON", "Backward");
		} catch (Exception e) {
			System.out.println("Short Notification Alert E-mail" + " is not present.");
		}

		TLM.accessTLM().addReport(" Click on Delete Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
		
		String text = null;
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", popup)){
			if(elm.getAttribute("class").contains("dijitDialogPaneContent")){
				text = elm.getText();
				System.out.println(elm.getText());
			}
		}
		
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
				
//		this.objBrowser.objTLM.addReport(
//				"[ Testcase | executeTestcase ] : Proper message found when attempting to delete the email template which is associated with an alert.. ",
//				1, "EQ", (text.contains("Are you sure, you want to delete Short Notification Alert E-mail ?")) ? 1 : 0, 1);
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Proper message found when attempting to delete the email template which is associated with an alert.. ",
				1, "EQ", (text.contains("Are you sure, you want to delete a Template ?")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0631", 1);
		List<String> list1 = new ArrayList<String>();
		list1.add("New1");
		Alerts.accessAlerts().deleteAlert(list1, "OK");
	}
}