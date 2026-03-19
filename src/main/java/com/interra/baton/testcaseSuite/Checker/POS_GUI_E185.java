package com.interra.baton.testcaseSuite.Checker;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_E185 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Core not available alert is displayed in System Alert section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E185,POS_GUI_E186");
		attributeMap.put("SVN_REVISION", "95984");
	}

	public POS_GUI_E185(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E185.", 1);
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "/doc/interrad_lic_testing_new.lic";
		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BATONADDCORES");
		lic_comment.add("BATONCORES");
		SuiteUtility.accessSuiteUtility().createCustomizedLicenseContains(old_license, lic_comment, new_license);
		SuiteUtility.accessSuiteUtility().uploadlicense(new_license);
		Browser.getBrowserInstance().delay(360);
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		/*** To check alert in the baton health page. ***/
//		WebElement form = ElementParser.accessParser().processElementAsForm("SUMMARY_TAB").getElementObj();
		ArrayList<String> list = new ArrayList<String>();
		list =Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
//		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
//			list.add(elm.getText());
//		}
		int flag = 0;
		for (String str : list) {
			if (str.contains("Core value is unavailable in the license file. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Baton Health Dashboard is showing appropriate message by disabling Core feature", 1,
				"EQ", flag, 1);
		Browser.getBrowserInstance().delay(10);
		
		Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().delay(1);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		
		
		/***  POS_GUI_E185   ***/
		
		/** Upload license in order to remove alert  **/
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
		Navigator.navigateTo("TASKS");
		Browser.getBrowserInstance().delay(300);
		Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
		/*** To check alert in the baton health page. ***/
//		form = ElementParser.accessParser().processElementAsForm("SUMMARY_TAB").getElementObj();
		list = new ArrayList<String>();
		list =Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");
//		for (WebElement elm : ElementParser.accessParser().getListOfElements("tr", form)) {
//			list.add(elm.getText());
//		}
		flag = 0;
		for (String str : list) {
			if (str.contains("Core value is unavailable in the license file. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		} 
		TLM.accessTLM().addReport("Baton Alert related to Core is diabled after uploading correct feature", 1,"EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E185.", 1);
		/** To upload the license.. **/
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}