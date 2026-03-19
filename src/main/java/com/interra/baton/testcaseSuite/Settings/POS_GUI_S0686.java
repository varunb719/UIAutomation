package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0686 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
						"Verify that on new created profile email template able to set Placement of event summary in editing mode."
						+ "Verify that user is able to create new profile email template "
						+ "Verify that user is able to delete profile email alert."
						+ "Verify that user is able to copy profile email template."
						+ "Verify that user is able to restore profile email template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0686, POS_GUI_S0687, POS_GUI_S0689, POS_GUI_S0690, POS_GUI_S0694");
		attributeMap.put("SVN_REVISION", "72645");
	}

	public POS_GUI_S0686(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0686, POS_GUI_S0687, POS_GUI_S0689, POS_GUI_S0690, POS_GUI_S0694...",
				1);

		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		Browser.getBrowserInstance().delay(5);

		Alerts.accessAlerts().addProfileEmailAlertTemplate("POS_GUI_S0686");

		/** Click on email Alert Template */
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement elem : List1) {
			System.out.println(elem.getText());
			if (elem.getText().equals("POS_GUI_S0686")) {
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click to Open the template ", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				;
				break;
			}
		}

		Browser.getBrowserInstance().delay(5);
		ElementParser buttonparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement Button = buttonparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		WebElement radiobutton_startemail = this.objBrowser.getDriverInstance()
				.findElement(By.xpath("//span[contains(text(),'Start of e-mail')]/preceding-sibling::div[1]//input"));
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Clicked on radio button Start E-mail.", 1,
				"EQ", WebUtility.accessWebUtility().clickElement(radiobutton_startemail), 1);

		ElementParser buttonParser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb1 = buttonParser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Save");

		Boolean Selected = this.objBrowser.getDriverInstance()
				.findElement(By.xpath("//span[contains(text(),'Start of e-mail')]/preceding-sibling::div[1]//input"))
				.isSelected();
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Start of E-mail radio button get selected and is saved successfully for profile alert template ",
				1, "EQ", Selected ? 1 : 0, 1);

		List<String> array = new ArrayList<String>();
		array.add("POS_GUI_S0686");

		Browser.getBrowserInstance().setAPIStepMark(686);

		Alerts.accessAlerts().deleteEmailAlertTemplates(array);
		int flag = 0;
		WebElement popup = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup)) {
			if (flag == 0 && elem.getText().trim().contains("OK")
					&& elem.getText().contains("The selected template might be in use.")
					&& elem.getText().trim().contains("Are you sure, you want to delete")
					&& elem.getText().contains("Cancel")) {
				flag = 1;
			}
			if (flag == 1 && elem.getText().trim().equals("OK")) {
				elem.click();
				break;
			}
		}

		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Baton shows the alert pop up before deleting any profile alert email tempalate ",
				1, "EQ", flag, 1);
		
		//Restore Profile Email Alert Template
		List<String> arr = new ArrayList<>();
		arr.add("Detailed Profile Alert E-mail");
		String Xpath = "//a[@title='Detailed Profile Alert E-mail']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		if(!ele.isDisplayed())
		Alerts.accessAlerts().restoreEmailAlertTemplates(arr);
		

		Alerts.accessAlerts().copyEmailAlertTemplate("Detailed Profile Alert E-mail",
				"Copy Of Detailed Profile Alert E-mail", "OK");
		flag = 0;
		if (Alerts.accessAlerts().isAlertEmailTemplateExists("Copy Of Detailed Profile Alert E-mail")) {
			flag=1;
		}
		
		this.objBrowser.objTLM.addReport(
				"[ Testcase | executeTestcase ] : Baton is able to copy profile alert email tempalate ",
				1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		List<String> arr = new ArrayList<>();
		arr.add("Copy Of Detailed Profile Alert E-mail");
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0686.", 1);
		Alerts.accessAlerts().deleteEmailAlertTemplates(arr);
	}
}