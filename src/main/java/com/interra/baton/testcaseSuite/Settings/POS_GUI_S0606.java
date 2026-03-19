package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0606 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that Option to Add Quality check is Displayed in Newly created Email Templates");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0606");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0606(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0606...",
				1);
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();

		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("comboBtnSpan")) {
				if (elem.getText().trim().equals("Add Email Template")) {
					WebUtility.accessWebUtility().clickElement(elem);
					break;
				}
			}
		}
		ElementParser elementparser2 = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb2 = elementparser2.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", wb2)) {
			if (elem.getText().trim().equals("Task Email Template")) {
				TLM.accessTLM().addReport(
						" Clicked on Task Email Template Button sucessfully",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
			}
		}
		WebElement PopUpParser2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		

		for (WebElement elm : ElementParser.accessParser().getListOfElements("span", PopUpParser2)) {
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

		PopUpParser2 = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("iframe", PopUpParser2)) {
			try {
				if (elem.getAttribute("class").equals("dijitEditorIFrame")) {
					Browser.getBrowserInstance().getDriverInstance().switchTo().frame(elem);
				}
			} catch (Exception e) {
			}
		}

		String text = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getText();
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : In add  email template video quality status check successfully found ... ", 1,
				"EQ", (text.contains("Field Dominance Error")) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0606.", 1);

	}
}