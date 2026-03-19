
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0230 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that from 7.0 onwards a new Settings �Combinations� Has been added in Test Plan Specific Settings>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0230, TP_A_0231");
		attributeMap.put("SVN_REVISION", "74675");
	}

	public TP_A_0230(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0230, TP_A_0554", 1);
		/******** TP_A_0230, Go to testplan page. ***********/
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		/******** Verify Combinations Field has been added ***********/
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_TAB");
		WebElement tab = tabparser.getElementObj();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("div", tab);
		for (WebElement elem : List1) {
			try {
				if (elem.getText().trim().equals("Combinations")) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : A new section named Combinations has been added", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("td", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("name") != null && elem.getAttribute("name").equals("Common")) {
					TLM.accessTLM().addReport(
							" [ REPORT | Testcase ] : Clicking done on " + elem.getText() + " Section.", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(elem), 1);
					break;
				}
			} catch (Exception e) {
			}
		}
		/******** TP_A_0554 Validate checks. ***********/
		/******** Click On Add Combination Check button ***********/
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {

			if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("Add Combination Check")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on Add Combination check button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		ArrayList<String> CheckList = new ArrayList<String>();
		CheckList.add("Black Frames");
		CheckList.add("Color Bar");
		CheckList.add("Freeze Frames");
		CheckList.add("Silence");
		CheckList.add("Test Tone");
		CheckList.add("Minimum Level");
		CheckList.add("Text Dropout");
		int i = 0;
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("ALL", popup)) {
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dialogTableWithoutBorder")) {
				if (elem.getText() != null && elem.getText().contains("Select First Check")) {
					for (WebElement inner : ElementParser.accessParser().getListOfElements("option", elem)) {
						if (CheckList.contains(inner.getText())) {
							i++;
						} else {
							TLM.accessTLM().addReport(" [ REPORT | Testcase ] : " + inner.getText()
									+ "is not there in the golden created", 1, "EQ", 0, 1);
							return;
						}
					}
					if (i == 7) {
						TLM.accessTLM().addReport(" [ REPORT | Testcase ] : All checks are there in combination pop up",
								1, "EQ", 1, 1);
						break outer;
					}
				}
			}
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0230, TP_A_0554", 1);
	}
}
