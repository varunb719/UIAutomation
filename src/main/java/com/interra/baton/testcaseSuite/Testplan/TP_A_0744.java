package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.ArrayList;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;

public class TP_A_0744 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that test plan template with the name Cable Labs is displayed.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0744,TP_A_0745,TP_A_0747");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_A_0744(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}//

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/

	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0744", 1);
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@title='Getting Started']")));
//		WebElement elem = ElementParser.accessParser().processElementAsForm("HEADER").getElementObj();
//		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("img", elem)) {
//			if (eleminner.getAttribute("data-dojo-attach-point") != null
//					&& eleminner.getAttribute("data-dojo-attach-point").trim().equals("gettingStarted")) {
//				TLM.accessTLM().addReport(" Clicking done on the " + eleminner.getAttribute("title") + "..... ", 1,
//						"EQ", WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
//				break;
//			}
//		}
		// To click on the sub tab.
		WebElement form = ElementParser.accessParser().processElementAsForm("BASE_ACTION").getElementObj();
	for (WebElement elm : ElementParser.accessParser().getListOfElements("div", form)) {
			if (elm.getAttribute("class") != null
					&& elm.getAttribute("class").trim().equals("setupWizardIcon loadTestPlanIcon")) {
				TLM.accessTLM().addReport("[Report|Testcase]: Clicked on Install testplans", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elm) == 1 ? 1 : 0, 1);
				break;
			}
		}

		WebElement pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", pop)) {
			if (ele.getAttribute("class") != null && ele.getAttribute("class").equals("locIcon templateIcon")) {
				TLM.accessTLM().addReport("[Report|Testcase]: Clicked on Install Built in testplans", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		form = ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj();
		outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("span", form)) {
			if (elename.getText().trim().equals("Standards")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elename).perform();
				Browser.getBrowserInstance().delay(5);
				WebElement elem = ElementParser.accessParser().processElementAsForm("STANDARD_TAGS").getElementObj();
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
					if (eleinner.getText().trim().equals("Cable Labs")) {
						TLM.accessTLM().addReport("Report| Testcase]: Testplan template Cable Labs is displayed", 1,
								"EQ", WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		/** Testcase TP_A_0745 starts**/
		form = ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("label", form)) {
			if (elename.getText().contains("Tags")) {
				WebUtility.accessWebUtility().clickElement(elename);
				break;
			}
		}
		WebUtility.accessWebUtility().editFormElementForLabel(form, "Cable labs", "CheckBox", "ON", "Backward");

		WebElement button = ElementParser.accessParser().processElementAsForm("BATON_POP_UP").getElementObj();
		for (WebElement elename : ElementParser.accessParser().getListOfElements("input", button)) {

			if (elename.getAttribute("value") != null && elename.getAttribute("value").equals("Finish")) {
				TLM.accessTLM().addReport("Report| Testcase]: Clicked on save button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elename) == 1 ? 1 : 0, 1);
				break;
			}
		}

		ArrayList<String> array = new ArrayList<String>();
		array.add("Cable labs");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan found", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 1);
		array.remove(0);

		/** Testcase TP_A_747 starts **/

		// Validate it can be copied
		array.add("Copy_cable");
		TestplanNew.accessTestplanNew().copyTestplan("Cable labs", "Copy_cable", "OK");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan can be copied", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 1);

		array.remove(0);
		// Validate it can be deleted
		array.add("Cable labs");
		Testplan.accessTestplan().deleteTestplan(array, "OK");
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Test plan can be deleted", 1, "EQ",
				Testplan.accessTestplan().isTestplanExists(array) ? 1 : 0, 0);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0744", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copy_cable");

	}

}
