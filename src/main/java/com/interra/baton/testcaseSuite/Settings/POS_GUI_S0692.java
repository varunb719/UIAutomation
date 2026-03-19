package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0692 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that proper error message should be dispalyed on importing file other than e-mail template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0692");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0692(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0692 ..... ", 1);

		String Path = SuiteUtility.accessSuiteUtility().getLocalResourcePath() + File.separator+ "doc" + File.separator+ "FTPSetting.txt";

		Alerts.accessAlerts().gotoEmailAlertTemplatePage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Import");
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem : List1) {
			if (null != Elem.getAttribute("type") && Elem.getAttribute("type").equals("file")) {
				Elem.sendKeys(Path);
				Browser.getBrowserInstance().delay(1);
				break;
			}
		}
		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", webelementpop)) {
			if (elem.getText().equals("Import")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Import Button sucessfully", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
			}
		}
		String toastermessage = null;
		toastermessage = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0692 ] :  Baton throw toaster message when user tries import email template of different format ",
				1, "EQ", toastermessage.contains("Please select a valid e-mail template file.") ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0692 ..... ",
				1);
	}
}
