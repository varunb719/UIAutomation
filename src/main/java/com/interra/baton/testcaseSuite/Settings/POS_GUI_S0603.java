package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0603 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that now from 6.4 In Alert Email User Also has Option to check Status of any audio or video quality check if the Same is Enabled in Selected Email Template and test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0603");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0603(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0603...",
				1);

		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		/** Click on email Alert Template */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem : List1) {
			System.out.println(elem.getText());
			if (elem.getText().equals("Detailed Alert E-mail")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		ElementParser buttonparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = buttonparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();

		for (WebElement elm : ElementParser.accessParser().getListOfElements("span", form)) {
			if (null != elm.getAttribute("title") && elm.getAttribute("title").contains("Insert custom information")) {
				elm.click();
				break;
			}
		}
		WebElement region = ElementParser.accessParser().processElementAsForm("TESTPLAN_REGION").getElementObj();

		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", region)) {
			if (elm.getText().contains("Task Information")) {
				elm.click();
				break;
			}
		}

		// To add video quality status.
		WebElement region1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", region1)) {
			if (elm.getText().contains("Video Quality Status")) {
				elm.click();
				break;
			}
		}

		if (Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@id='videoqualityChecks_dropdown']")).isDisplayed()) {
			WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//div[@id='videoqualityChecks_dropdown']"));
			for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", elm)) {
				if (elem.getText().contains("Field Dominance Error")) {
					elem.click();
					break;
				}
			}
		}

		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", form)) {
			try {
				if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
					Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
				}
			} catch (Exception e) {
			}
		}

		String text = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getText();

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : In select email template video quality status check successfully found ... ", 1,
				"EQ", (text.contains("Field Dominance Error")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0603.", 1);

	}
}