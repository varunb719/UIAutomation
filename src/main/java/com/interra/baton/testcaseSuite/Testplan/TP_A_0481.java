package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0481 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to add multiple severity to Upconversion check."
				+ "Verify that user is able to delete an added multiple severity section.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0481,TP_A_482");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0481(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0481.. ", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_0481");
		Testplan.accessTestplan().openTestplan("TP_A_0481");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> val_info = new ArrayList<String>();
		val_info.add("Check");
		map.put("Upconversion", val_info);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(2);
		// Add multiple severity for dropout check
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE")
				.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (ele.getAttribute("title") != null && ele.getAttribute("title").contains("Add")) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on define more checks", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);

				break;
			}
		}
		int ctr = 0;
		ArrayList<String> values = new ArrayList<String>();
		values.add("Fatal");
		values.add("between");
		values.add("Info");
		values.add("between");
		List<WebElement> list = new ArrayList<WebElement>();
		// Set values for restrictions
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("multipleSeverityBox")) {
				list.add(elem);

			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: New restrictions added on clicking + icon", 1, "EQ", list.size(),3);
		list.remove(0);
		for (WebElement ele : list) {
			for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", ele)) {
				if (eleminner.getAttribute("class") != null
						&& eleminner.getAttribute("class").trim()
								.equals("dijitReset dijitInline dijitSelectLabel dijitValidationTextBoxLabel customFormSelectLabel")
						&& eleminner.getAttribute("role") != null && eleminner.getAttribute("role").equals("option")) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on dropdown", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);

					tablist = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP").getElementObj();
					for (WebElement element : ElementParser.accessParser().getListOfElements("td", tablist)) {
						if (element.getText().trim().equals(values.get(ctr))) {
							TLM.accessTLM().addReport("Report|Testcase]: Changed value to" + element.getText(), 1, "EQ",
									WebUtility.accessWebUtility().clickElement(element) == 1 ? 1 : 0, 1);
							break;
						}

					}
					ctr++;
				}
			}
		}
		values.clear();
		ctr = 0;
		values.add("70");
		values.add("90");
		values.add("0");
		values.add("10");
		// Set the values
		list.clear();
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("multipleSeverityBox")) {
				list.add(elem);

			}
		}
		list.remove(0);
		for (WebElement ele : list) {
			for (WebElement eleminner : ElementParser.accessParser().getListOfElements("input", ele)) {
				if (eleminner.getAttribute("name").equals("MaximumPercentage") && eleminner.getAttribute("name") != null
						&& eleminner.getAttribute("type").equals("text")) {
					int res = WebUtility.accessWebUtility().setElementText(eleminner, values.get(ctr));
					if (res == 1) {
						ctr++;
					} else {
						TLM.accessTLM().addReport("Reort|Testcase]: Failed to set value", 1, "EQ", 0, 1);
					}

				}
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		list.clear();
		WebUtility.accessWebUtility().refreshBrowser();
		ArrayList<String> values_set = new ArrayList<String>();
		Browser.getBrowserInstance().delay(4);
		values.add(0, "50");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Upconversion");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("multipleSeverityBox")) {
				list.add(elem);

			}
		}

		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)) {
			if (elem.getAttribute("data-dojo-attach-point") != null
					&& elem.getAttribute("data-dojo-attach-point").trim().equals("textbox,focusNode")
					&& elem.getAttribute("type").equals("text") && elem.getAttribute("value") != null) {
				TLM.accessTLM().addReport("Report|Testcase]: Value found:" + elem.getAttribute("value"), 1);

				values_set.add(elem.getAttribute("value"));
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: multiple criteria saved successfully", 1, "EQ",
				list.size() == 3 ? 1 : 0, 1);
		TLM.accessTLM().addReport("Report|Testcase]: All values saved successfully", 1, "EQ",
				values_set.equals(values) ? 1 : 0, 1);

		/********** TP_A_482 ****************************************************/
		// Delete the last criteria
		WebElement element = list.get(2);
		for (WebElement eleinner : ElementParser.accessParser().getListOfElements("div", element)) {
			if (eleinner.getAttribute("title").contains("Delete") && eleinner.isDisplayed()) {
				TLM.accessTLM().addReport("Report|Testcase]: Clicked on delete icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		// Validate it is deleted
		list.clear();
		WebUtility.accessWebUtility().refreshBrowser();
		Browser.getBrowserInstance().delay(4);
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Upconversion");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", tablist)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("multipleSeverityBox")) {
				list.add(elem);

			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: A restriction is deleted successfully", 1, "EQ",
				list.size() == 2 ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0481.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_0481");
	}
}
