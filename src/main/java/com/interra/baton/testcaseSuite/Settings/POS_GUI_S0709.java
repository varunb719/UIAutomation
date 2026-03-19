package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0709 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is not allowed to save Soft limit more than the hard limit.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0709");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0709(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0709 ...",
				1);

		Others.accessOthers().gotoOthers();

		Others.accessOthers().selectoptionfromOthersDropDown("Setup/Others/TaskCleanupPolicy");

		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();

		WebElement edit = CommonUtility.getElement("EDIT_BUTTON");
		WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(edit);

		WebElement hardlimit = SuiteUtility.accessSuiteUtility()
				.getInputElementAfterText("Start removing tasks when task count is more than (Hard cleanup limit)");
		hardlimit.clear();
		hardlimit.sendKeys("5000");

		WebElement softlimit = SuiteUtility.accessSuiteUtility()
				.getInputElementAfterText("Number of tasks to retain (Soft cleanup limit)*");
		softlimit.clear();
		softlimit.sendKeys("6000");
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		String tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(form);
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Proper warning message is thrown if hard limit is set less than soft limit",
				1, "EQ", (tooltip.contains("Valid Range : 1-5000")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0709.", 1);

	}
}