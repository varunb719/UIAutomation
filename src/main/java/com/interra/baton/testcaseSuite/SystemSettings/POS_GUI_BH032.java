package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BH032 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that unable to edit any field under Retain downloaded files without clicking on Edit button");
		attributeMap.put("JIRA_ID", "BTN-32493");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH032");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH032(Browser browser) {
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
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH032", 1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		/** Navigate to section 'Local Downloads on Checker' **/
		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Retain downloaded files");
		if(elem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is present. ", 1, "EQ", 1, 0);
		}
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file found. ", 1);
		int disable= 0;
		if (!elem.isEnabled()) {
			disable=1;
			Browser.getBrowserInstance().delay(3);
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox to retain download file is disabled. ", 1,
				"EQ", disable, 1);
		int dropdownEle = SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Retain downloaded files");
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Dropdown is not Expanded when Edit Button is not clicked. ", 1, "EQ", dropdownEle, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH032", 1);
	}
}