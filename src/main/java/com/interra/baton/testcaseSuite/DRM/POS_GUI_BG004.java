package com.interra.baton.testcaseSuite.DRM;

import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BG004 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that all the buttons are not displayed in SetUP --> DRM → Encrypted DCP when we login in Baton except Admin rights");
		attributeMap.put("JIRA_ID", "BTN-13221 & BTN-31054 & BTN-31448");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BG004");
		attributeMap.put("SVN_REVISION", "92826");
		attributeMap.put("EDITION", "NotStandard");
	}

	public POS_GUI_BG004(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BG004", 1);
		/**
		 * Delete all previous files on the tasks page.
		 */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}
		/***Logout and login as 'user'**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Alreday baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("user", "user", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
		/**Navigate to Setup -> DRM -> Encrypted DCP**/
		Navigator.navigateTo("Encrypted DCP");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Check for Buttons on the bottom**/
		int flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
			if((elem.getText().trim().equals("Export Key(s)") || elem.getText().trim().equals("Publish Private Key") || elem.getText().trim().equals("Edit")) && elem.isDisplayed()) {
				flag ++;
			}
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Value of Flag : "+flag, 1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : No Button is visible when logged in Encrypted DCP with 'User' credentials. ", 1, "EQ", (flag > 0)?1:0, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BG004", 1);
		/***Logout and login as 'admin'**/
		Navigator.navigateTo("TASKS");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		try {
			Home.accessHome().batonLogout(1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Alreday baton is logout", 1);
		}

		Browser.getBrowserInstance().delay(3);
		try {
			Home.accessHome().batonLogin("admin", "admin", 1);
		} catch (Exception e) {
			TLM.accessTLM().addReport("Baton is login state", 1);
		}
	}
}
