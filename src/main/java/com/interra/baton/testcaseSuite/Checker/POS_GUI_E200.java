package com.interra.baton.testcaseSuite.Checker;

import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import java.util.HashMap;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_E200 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if a particular mandatory license feature for checker server is missing from license file, proper error is shown in Baton Health -> License page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_E200");
		attributeMap.put("SVN_REVISION", "95972");
		attributeMap.put("Edition", "NotStandard");
	}

	public POS_GUI_E200(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() throws IOException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_E200.", 1);
		String old_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc/interrad All Features.lic";
		String new_license = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + "doc/interrad_lic_testing_new.lic";
		ArrayList<String> lic_comment = new ArrayList<String>();
		lic_comment.add("BATONCHECKERAPP");
		SuiteUtility.accessSuiteUtility().createCustomizedLicense(old_license, lic_comment, new_license);
		SuiteUtility.accessSuiteUtility().uploadlicenseUsingRestAPI(new_license);
		Browser.getBrowserInstance().delay(10);
		Dashboard.accessDashBoards().goToBatonHealthPage("License");
		ArrayList<String> list = Dashboard.accessDashBoards().gettextfromBatonHealth();
		int flag = 0;
		for (String str : list) {
			if (str.contains("BATONCHECKERAPP feature is not present or is expired.")) {
				flag++;
				break;
			}
		}

		Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().delay(1);
		for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
		}
		/*** To check in the baton health page. ***/
		Dashboard.accessDashBoards().goToBatonHealthPage("System Health Summary");
		list = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("License");

		String Localchecker = SuiteUtility.accessSuiteUtility().localChecker();
		String Port = SuiteUtility.accessSuiteUtility().getCheckerport();

		for (String str : list) {
			if (str.contains("CS:" + Localchecker + "@" + Port
					+ " BATONCHECKERAPP feature is not present or is expired. Click here to rectify the problem.")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport("Baton is showing appropriate message if BATONCHECKERAPP feature is not avialabe ", 1,
				"EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_E200.", 1);
		/** To upload the license.. **/
		try {
			SuiteUtility.accessSuiteUtility().uploadlicense();
		} catch (UnsupportedEncodingException e) {
			e.printStackTrace();
		}
	}
}