package com.interra.baton.testcaseSuite.Settings;

import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0512 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;
	TreeMap<String, String> map;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that there is a new setting 'Show EBU Codes' is present in Settings->My settings page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0512");
		attributeMap.put("SVN_REVISION", "67051");
	}

	public POS_GUI_S0512(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0512 ..... ", 1);

		clickDropdown("My Preferences");

		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		String disabled = null;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", popup)) {
			if (elem.getText().contains("Show EBU Codes")) {
				for (WebElement wb : ElementParser.accessParser().getListOfElements("div", elem)) {
					disabled = wb.getAttribute("class");
					break;
				}
			}
		}

		TLM.accessTLM().addReport(" [ Report | TestCase ] : Show EBU code successfully found disabled in the preferences ", 1, "EQ", disabled.contains("dijitDisabled") ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0512 ..... ",
				1);
	}

	private void clickDropdown(String dropDownElement) {
		/*
		 * Require:DropDown Element Parameter(logout,Change Password)
		 * 
		 * This function is used to go on Drop down button Present on right side
		 * of the Header Section
		 *
		 */
		for (WebElement element : ElementParser.accessParser().getListOfElements("div",
				ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())) {
			if (null != element.getAttribute("data-dojo-attach-point")
					&& element.getAttribute("data-dojo-attach-point").equals("dropDownButton")) {
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section",
						1);
			}
		}
		WebElement alertpopup = SuiteUtility.accessSuiteUtility().getAlertPopup();
		List<WebElement> alertelement = ElementParser.accessParser().getListOfElements("ALL", alertpopup);
		for (WebElement element : alertelement) {
			if (element.getText().equals(dropDownElement)) {
				element.click();
				this.objBrowser.objTLM.addReport("MESS : Home | Clicked on " + dropDownElement + " from Drop Down", 1);
				break;
			}
		}

	}
}
