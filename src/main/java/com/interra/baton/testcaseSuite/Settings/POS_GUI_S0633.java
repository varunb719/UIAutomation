package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0633 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that for every email template that is associated with an System alert, a message will be displayed in the confirmation box for delete , stating that this email template might be in use when user Logs in with admin role.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0633");
		attributeMap.put("SVN_REVISION", "72645");
		attributeMap.put("Edition", "NotSL8");
	}

	public POS_GUI_S0633(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0633 ...",
				1);

		HashMap<String, String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		
		String page2 = "Test Plan Alerts";
		HashMap<String,String> alertInfo2 = new HashMap<String,String>();
		alertInfo2.put("Name","Test Plan Alerts");
		alertInfo2.put("Test Plan","General eXchange Format (GXF) Test Plan");
		alertInfo2.put("When","Task is Completed");
		alertInfo2.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo2.put("Using Template","Detailed Alert E-mail");
		Alerts.accessAlerts().addAlerts(page2, alertInfo2);

		
		// To delete the email alert template.
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		try {
			WebUtility.accessWebUtility().editFormElementForLabel(wb, "Detailed Alert E-mail", "CheckBox",
					"ON", "Backward");
		} catch (Exception e) {
			System.out.println("Detailed Alert E-mail" + " is not present.");
		}

		TLM.accessTLM().addReport(" Click on Delete Button successfully... ", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Delete") == 1 ? 1 : 0, 1);
		
		String text = null;
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for(WebElement elm : ElementParser.accessParser().getListOfElements("div", popup)){
			if(elm.getAttribute("class").contains("dijitDialogPaneContent")){
				text = elm.getText();
				break;
			}
		}
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
				
//		this.objBrowser.objTLM.addReport(
//				"[ Testcase | executeTestcase ] : Proper message found when attempting to delete the email template which is associated with an alert.. ",
//				1, "EQ", (text.contains("Are you sure, you want to delete Detailed Alert E-mail ?")) ? 1 : 0, 1);
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Proper message found when attempting to delete the email template which is associated with an alert.. ",
				1, "EQ", (text.contains("Are you sure, you want to delete a Template ?")) ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0633", 1);
		List<String> list1 = new ArrayList<String>();
		list1.add("Test Plan Alerts");
		Alerts.accessAlerts().deleteAlert(list1, "OK");
	}
}