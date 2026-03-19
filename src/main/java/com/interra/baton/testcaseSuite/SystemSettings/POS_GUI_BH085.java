package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_BH085 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	String tokenID = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify “Assign tasks to checker servers in advance” has been removed from Task Manager settings>> Baton system settings");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH085");
		attributeMap.put("SVN_REVISION", "");
	}

	public POS_GUI_BH085(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH085", 1);

		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(2);

		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("TASKMANAGERSETTINGS").getElementObj())) {
			if (elem != null && elem.getText().contains("Task Manager Settings")) {
				flag = 1;
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("th",
				ElementParser.accessParser().processElementAsForm("TASKMANAGERSETTINGS").getElementObj())) {
			if (elem != null && elem.getText().contains("Assign tasks to checker servers in advance")) {
				flag = 2;
				break;
			}
		}

		TLM.accessTLM().addReport(
				"[ EXPECTED RESULT | POS_GUI_BH_0085 ] : “Assign tasks to checker servers in advance” has been removed from Task Manager settings>> Baton system settings.",
				1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH085", 1);
	}
}