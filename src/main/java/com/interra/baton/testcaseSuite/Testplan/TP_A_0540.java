
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0540 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Baton should not accept all values as 0 for Margin for Action Safe Area.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0540");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0540(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0540", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_0540");
		Testplan.accessTestplan().openTestplan("TP_A_0540");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Action Safe Area", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);

		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();

		Testplan.accessTestplan().OpenRelatedSettings();

		String[] parameters = { "Top", "0", "Bottom", "0", "Left", "0", "Right", "0" };
		int i = 0;
		Browser.getBrowserInstance().delay(2);
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", tablist)) {
			if (elem.getText() != null && elem.getText().trim().equals(parameters[i])) {
				String xpath = "//tr//input[@value='5' and @aria-required='true']";
				List<WebElement> xpath1 = Browser.getBrowserInstance().getDriverInstance()
						.findElements(By.xpath(xpath));
				for (WebElement xpath1_elem : xpath1) {
					xpath1_elem.clear();
					xpath1_elem.sendKeys(parameters[i + 1]);
					i = i + 2;
				}
			}
			if (i == 8) {
				break;
			}
		}
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag = 0;
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (elem.getText().contains(
					"Invalid criteria specified for Action Safe Area > Margin. Error: All margin values cannot be zero")) {
				flag++;
				break;
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Verify Baton should not accept all values as 0 for Margin for Action Safe Area.",
				1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_908 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0540");
	}
}