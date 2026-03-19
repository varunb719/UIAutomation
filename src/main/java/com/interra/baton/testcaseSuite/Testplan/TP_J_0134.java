
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0134 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int rows, cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that support for 18 channels is added in Audio  Program Configuration"
				+"Verify that option for 3 channels is added in the dropdown of 'Audio Program Configuration' in test plan settings ");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0134, TP_J_125");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_J_0134(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// Step 1 :Go to Planner->Test Plans->Global Settings->Verification
		// Settings->Audio Settings.
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0134");
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0134", "Settings", 1);
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		int flag0 = 0;
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		WebElement Tableregion = null;
		Table objTable = null;
		List<WebElement> Divlist = ElementParser.accessParser().getListOfElements("div", wb);
		for (WebElement div : Divlist) {
			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
				if (div.isDisplayed()) {
					Tableregion = div;
					break;
				}
			}
		}
		int flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Tableregion)) {
			try {
				objTable = new Table(elem);
				break;
			} catch (Exception e) {
				e.printStackTrace();
			}
		}
		int Row = objTable.getRowCount();
		int Col = objTable.getColCountOfRow(Row - 1);
		for (int row = 0; row < Row; row++) {
			if (flag0 == 1) {
				break;
			}
			if (objTable.getCellInstance(row, 0).getText() != null
					&& objTable.getCellInstance(row, 0).getText().equals("Audio Program Configuration")) {
				flag0 = 1;
				List<WebElement> list = new ArrayList<WebElement>();
				list = ElementParser.accessParser().getListOfElements("span", objTable.getCellInstance(row, 1));
				for (WebElement e : list) {
					if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TP_J_0134] :Clicking on dropdown to open the dropdown", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
						break;
					}
				}
				// step 2 :Click to select override option
				ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				List<WebElement> list1 = new ArrayList<WebElement>();
				list1 = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
				for (WebElement elem1 : list1) {
					if (elem1.getText().trim().equals("Override")) {
						TLM.accessTLM().addReport(
								" [ REPORT | TP_J_0134] :Click to select override option  " + elem1.getText(), 1,
								"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
						break;
					}
				}
				for (WebElement e : ElementParser.accessParser().getListOfChildElements(objTable.getRowInstance(row))) {
					if(e.getText().contains("Define program configuration")){
						for(WebElement el : ElementParser.accessParser().getListOfElements("span",e)){
							if (el.getAttribute("role") != null && el.getAttribute("role").equals("option")) {
								TLM.accessTLM().addReport(
										" [ REPORT | TP_J_0134] :Clicking on dropdown to open the dropdown", 1, "EQ",
										WebUtility.accessWebUtility().clickElement(el) == 1 ? 1 : 0, 1);
								break;
							}
						}
					}
				}
				
				flag=0;
				 
				DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
				 wb = DropDown.getElementObj();
				 list1.clear();
					list1 = ElementParser.accessParser().getListOfElements("table", wb);
					for (WebElement elem : list1) {
						System.out.println(elem.getText());
						if (elem.getText().contains("18") && elem.getText().contains("3")) {
							flag++;
							break;
						}
					}
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TP_J_0134] :Verify that support for 18 and 3  channels is added in Audio Program Configuration" , 1,
				"EQ", flag, 1);
}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0134 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0134");
	}
}