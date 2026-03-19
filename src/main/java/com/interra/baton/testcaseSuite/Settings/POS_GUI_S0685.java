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

public class POS_GUI_S0685 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on new created task email template able to set Placement of event summary in editing mode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0685");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0685(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0685...", 1);
		
		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);
		
		Alerts.accessAlerts().addEmailAlertTemplate("POS_GUI_S0685");
		
		/** Click on email Alert Template */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem : List1) {
			System.out.println(elem.getText());
			if (elem.getText().equals("POS_GUI_S0685")) {
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click to Open the template ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);;
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		ElementParser buttonparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = buttonparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		 
		WebElement radiobutton_startemail = this.objBrowser.getDriverInstance().findElement(By.xpath("//span[contains(text(),'Start of e-mail')]/preceding-sibling::div[1]//input"));
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Clicked on radio button Start E-mail.", 1,
				"EQ", WebUtility.accessWebUtility().clickElement(radiobutton_startemail), 1);
		
		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		
		Boolean Selected = this.objBrowser.getDriverInstance().findElement(By.xpath("//span[contains(text(),'Start of e-mail')]/preceding-sibling::div[1]//input")).isSelected();
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Start of E-mail radio button get selected and is saved successfully ", 1,
				"EQ", Selected?1:0 , 1);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0685.", 1);
		List<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0685");
		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		
	}
}