package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0675 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that in Imported Email Alert Template Custom Information section, Option to report Destination file path has been added");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0675");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0675(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0675...", 1);
		
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
	    Alerts.accessAlerts().importEmailALertTemplate("Email_Templates_For_Testing", true);
		Browser.getBrowserInstance().delay(5);
		
		/** Click on email Alert Template */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem : List1) {
			System.out.println(elem.getText());
			if (elem.getText().equals("Email_Templates_For_Testing")) {
				
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click to Open the template ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);;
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
		int flag = 0;
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", region)) {
			if (elm.getText().contains("Task Information")) {
				elm.click();
				break;
			}
		}
		

		// To add video quality status.
		WebElement region1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
		for (WebElement elm : ElementParser.accessParser().getListOfElements("td", region1)) {
			if (elm.getText().contains("Destination File Path")) {
				flag++;
				break;
			}
		}

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : In Imported Email Alert Template Custom Information section, Option to report Destination file path has been added", 1,
				"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0605.", 1);
		List<String> array = new ArrayList<String>();
		array.add("Email_Templates_For_Testing");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		
	}
}