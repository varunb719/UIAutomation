package com.interra.baton.testcaseSuite.Unicode;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class UNICODE_POS_GUI_H008 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can copy any Test Plan successfully if testplan name is in Unicode.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "UNICODE_POS_GUI_H008");
		attributeMap.put("SVN_REVISION", "<71303>");
	}

	public UNICODE_POS_GUI_H008 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Report | executeTestcase ] : Execution initiated for UNICODE_POS_GUI_H008", 1);		
		// First creating Unicode Name TestPlan
//		Testplan.accessTestplan().copyTestplan("Global Test Plan", "호뮻호뮻호뮻", "OK");
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "호뮻호뮻호뮻", "OK");
		
		if (!Testplan.accessTestplan().isTestplanExists("호뮻호뮻호뮻")) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Unicode Name Test plan Created.. ", 1, "EQ", 0, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Unicode Name Test plan Created.", 1, "EQ", 1,	1);
		}
		Browser.getBrowserInstance().delay(5);
		// Copying From Unicode Test Plan
//		Testplan.accessTestplan().copyTestplan("호뮻호뮻호뮻", "Copy of 호뮻호뮻호뮻", "OK");
		TestplanNew.accessTestplanNew().copyTestplan("호뮻호뮻호뮻", "Copy of 호뮻호뮻호뮻", "OK");
		Browser.getBrowserInstance().delay(10);
		// Validate testplan is added to testplan list
		Boolean res=Testplan.accessTestplan().isTestplanExists("Copy of 호뮻호뮻호뮻");	//WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
	
		if (res == true) {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] :   test plan name displayed in the testplan list on copying", 1,"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan displaye din testplan list on copying", 1,"EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for UNICODE_POS_GUI_H008.", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("호뮻호뮻호뮻");
		array.add("Copy of 호뮻호뮻호뮻");
		Testplan.accessTestplan().deleteTestplan(array, "OK");

	}
}