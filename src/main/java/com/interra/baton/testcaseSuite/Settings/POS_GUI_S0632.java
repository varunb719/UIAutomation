package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import java.util.List;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0632 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that for every email template that is associated with an System alert, a message will be displayed in the confirmation box for delete , stating that this email template might be in use when user Logs in with admin role.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0632");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0632(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0632.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Navigate to Alerts.
		 */
//		Alerts.accessAlerts().gotoAlertsPage();
		/**
		 * Delete all alerts initially.
		 */
//		Alerts.accessAlerts().gotoAlertsPage();
		SuiteUtility.accessSuiteUtility().deleteAllAlertApi();
//		Navigator.navigateTo("Alerts");
//		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
//		String Xpath = "//div[contains(text(),'There are no alerts configured yet.')]";
//		List<WebElement> elem1 = objBrowser.getDriverInstance().findElements(By.xpath(Xpath));
//		if(elem1.size()==0)
//		Alerts.accessAlerts().deleteAllAlerts("Ok");
		/**
		 * Create a system Alert.
		 */
		HashMap<String,String> Values = SuiteUtility.accessSuiteUtility().getMailDetails();
		String page = "System Alerts";
		HashMap<String,String> alertInfo = new HashMap<String,String>();
		alertInfo.put("Name","TestAlert");
		alertInfo.put("When","A Content Location is not accessible");
		alertInfo.put("Send an E-mail alert","ON,Enter an e-mail id," + Values.get("User"));
		alertInfo.put("Using Template","System Alert E-mail");
		alertInfo.put("Send this alert for tasks scheduled by","All Users");
		Alerts.accessAlerts().addAlerts(page, alertInfo);
		/**
		 * Navigate Back to Email Alert Templates.
		 */
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		/**
		 * Click on the input element before Detailed Alert E-mail Template.
		 */
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("System Alert E-mail");
		if(ele != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox before System Alert Email Template. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
			Browser.getBrowserInstance().delay(2);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox not clicked before System Alert Email Template. ", 1, "EQ", 0, 1);
			return;
		}
		/**
		 * Click on Delete button.
		 */
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if(elem.getText().trim().equals("Delete")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Delete Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		int flag =0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup != null ) {
			String popuptext = popup.getText();
			if(popuptext.contains("The selected template might be in use.")) {
				flag =1;
			}
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Popup does not appear from which text needs to be validated. ", 1, "EQ", 0, 1);
			return;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Text appears on popup.", 1, "EQ", flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
//		/**
//		 * Delete the Alert created.
//		 */
//		Alerts.accessAlerts().gotoAlertsPage();
//		if(!elem1.isDisplayed())
//		Alerts.accessAlerts().deleteAllAlerts("Ok");
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0632.", 1);
		SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
		/**
		 * Delete the Alert created.
		 */
		Navigator.navigateTo("Alerts");
		Alerts.accessAlerts().deleteAllAlerts("Ok");

	}
}