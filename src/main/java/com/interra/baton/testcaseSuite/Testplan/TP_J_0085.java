package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;

public class TP_J_0085 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that if we open planner>testplan and click on testplan settings section and click on "
						+ "Expand all Table button then should be expend all setting section item component.. and on clikcing collapse, all settings should be collapsed");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0085,TP_J_0086");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0085(Browser browser) {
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

	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_J_0085", 1);
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
			if (elem.getText().trim().equals("Test Plan Settings")) {
				TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
										+ " .. ",1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(2);
		WebElement elem = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (ele.getAttribute("title").trim().equals("Expand All") && ele.isDisplayed()) {
				TLM.accessTLM().addReport(
						" [ REPORT | testplanSettingsSection ] : Clicking done on the Expand all button ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/* Validate the click */
		int flag = 0;
		elem = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("th", elem)) {
			if (ele.getText().equals("Setting")) {
				flag++;
			}
			if (flag == 15)
				break;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All section settings are expanded ", 1, "EQ", flag, 15);

		/** TP_J_0086 starts **/
		elem = ElementParser.accessParser().processElementAsForm("FEATURESEARCH_TESTPLAN").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (ele.getAttribute("title").trim().equals("Collapse All") && ele.isDisplayed()) {
				TLM.accessTLM().addReport(
						" [ REPORT | testplanSettingsSection ] : Clicking done on the collapse all button ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		/* Validate the click */
		flag = 0;
		elem = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("th", elem)) {
			if (ele.getText().equals("Setting")) {
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All section settings are collapsed ", 1, "EQ", flag, 0);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0085..... ", 1);
	}
}
