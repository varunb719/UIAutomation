
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0302 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can add multiple DID SDID pairs using the '+' icon."
				+ "Verify that user can delete a DID SDID pair by using '-' icon."
				+ "Verify the error message if user enters duplicate DID SDID pair."
				+ "Verify the error message if user leaves the DID field empty."
				+ "Verify the error message if user leaves the SDID field empty.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0302, TP_A_0300, TP_A_0301,TP_A_0303, TP_A_0304");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0302(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0302", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TCTP0302");
		Testplan.accessTestplan().openTestplan("TCTP0302");
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("DID SDID", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);
		int flag = 0;
		/************************
		 * TP_A_0303 - Verify the error message if user leaves the DID field
		 * empty.
		 ************************/
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement tablist = tabparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "2","Forward", 2);
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (tab1.getText().equals(
					"Invalid criteria specified for DID SDID > DID SDID value. Error: DID is not an integer.")) {
				flag++;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases0627 ] : Baton Throws Error message if user enters only SDID value.", 1, "EQ",
				flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		/************************
		 * TP_A_0304 - Verify the error message if user leaves the SDID field
		 * empty.
		 * 
		 ************************/
		flag = 0;
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "2",
				"Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "",
				"Forward", 2);
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (tab1.getText().equals(
					"Invalid criteria specified for DID SDID > DID SDID value. Error: SDID is not an integer.")) {
				flag++;
				break;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ Report | Testcases0628 ] : Baton Throws Error message if user enters only DID value.", 1, "EQ",
				flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		/************************
		 * TP_A_0302 - Verify the error message if user enters duplicate values.
		 * 
		 ************************/
		flag = 0;
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("span",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj())) {
			if (tab1.getAttribute("class") != null
					&& tab1.getAttribute("class").equals("dijitReset dijitInline dijitIcon plusIcon")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] :  Clicked on Plus icon", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(tab1), 1);
				break;
			}
		}
		// Validate new input fields are displayed
		flag = 0;
		tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		tablist = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", tablist)) {
			if (elem.isDisplayed() && elem.getAttribute("type") != null && elem.getAttribute("type").equals("text")
					&& elem.getAttribute("class") != null
					&& elem.getAttribute("class").equals("dijitReset dijitInputInner")) {
				flag++;
			}
			if (flag == 4)
				break;
		}
		TLM.accessTLM().addReport("Report|Testcase]: New fields are added", 1, "EQ", flag, 4);
		flag = 0;
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "2",
				"Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "6",
				"Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "2",
				"Forward", 3);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "6",
				"Forward", 4);

		/** Save Changes */
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		flag = 0;
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement tab1 : ElementParser.accessParser().getListOfElements("div", popup)) {
			if (tab1.getText().equals(
					"Invalid criteria specified for DID SDID > DID SDID value. Error: Duplicate DID-SDID pairs.")) {
				flag++;
				break;
			}
		}
		
		this.objBrowser.objTLM.addReport("Baton Throws Error message if user enters duplicate DID SDID pair.", 1, "EQ",flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		// TP_A_0300
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "2",
				"Forward", 1);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "6",
				"Forward", 2);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "5",
				"Forward", 3);
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(tablist, "DID SDID value", "Edit", "10",
				"Forward", 4);

		/** Save Changes */
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();

		// Validate changes saved
		WebUtility.accessWebUtility().refreshBrowser();
		flag = 0;
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("DID SDID");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		outer: for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", tablist)) {
			if (eleminner.getText().contains("DID SDID value")) {
				for (WebElement el : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (el.getAttribute("class") != null
							&& el.getAttribute("class").equals("dijitReset dijitInputInner")
							&& el.getAttribute("value") != null && el.getAttribute("value").equals("5")
							|| el.getAttribute("value").equals("2") || el.getAttribute("value").equals("6")
							|| el.getAttribute("value").equals("10")) {

						flag++;
					}
					if (flag == 4)
						break outer;
				}
			}
		}
		TLM.accessTLM().addReport("Report|Testcase]: Value entered is saved successfully", 1, "EQ", flag, 4);
		/** TP_A_301 **/
		int ctr = 0;
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("span", tablist)) {

			if (eleminner.getAttribute("class") != null
					&& eleminner.getAttribute("class").equals("dijitReset dijitInline dijitIcon minusIcon")
					&& eleminner.getAttribute("data-dojo-attach-point") != null
					&& eleminner.getAttribute("data-dojo-attach-point").equals("iconNode")) {
				ctr++;
				if (ctr == 2) {
					TLM.accessTLM().addReport("Report|Testcase]: Clicked on Remove icon", 1, "EQ",
							WebUtility.accessWebUtility().clickElement(eleminner) == 1 ? 1 : 0, 1);
					break;
				}
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		ctr = 0;
		// Validate second pair is removed
		WebUtility.accessWebUtility().refreshBrowser();
		flag = 0;
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("DID SDID");
		tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_PANE").getElementObj();
		for (WebElement eleminner : ElementParser.accessParser().getListOfElements("tr", tablist)) {
			if (eleminner.getText().contains("DID SDID value")) {
				ctr = 1;
				for (WebElement el : ElementParser.accessParser().getListOfElements("input", eleminner)) {
					if (el.getAttribute("class") != null
							&& el.getAttribute("class").equals("dijitReset dijitInputInner")
							&& el.getAttribute("value") != null && el.getAttribute("value").equals("5")
							|| el.getAttribute("value").equals("10")) {

						flag++;
						break;
					}
				}
				if (ctr == 1)
					break;
			}
		}
		TLM.accessTLM().addReport("Value deleted successfully", 1, "EQ", flag, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0302", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TCTP0302");
	}
}