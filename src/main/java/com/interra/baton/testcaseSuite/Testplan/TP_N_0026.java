package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_N_0026 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to remove and add word in list.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_N_0026");
		attributeMap.put("SVN_REVISION", "230016");
	}

	public TP_N_0026(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_N_0026", 1);

		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/WordLists");
		Browser.getBrowserInstance().delay(3);

		ElementParser elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser1.getElementObj();
		List<WebElement> SettingName = ElementParser.accessParser().getListOfElements("a", wb);
		for (WebElement Name : SettingName) {
			if (Name.getText().equals("All")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}

		Browser.getBrowserInstance().delay(2);

		elementparser1 = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		wb = elementparser1.getElementObj();
		SettingName.clear();
//		 SettingName = ElementParser.accessParser().getListOfElements("div", wb);
		SettingName = ElementParser.accessParser().getListOfElements("button", wb);
		// Click on Edit Button
		for (WebElement Name : SettingName) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("edit")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}

		// click on del icon corresponding to label
		WebElement master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for (WebElement we : ElementParser.accessParser().getListOfElements("div", master)) {
			if (we.getAttribute("class") != null && we.getAttribute("word") != null
					&& we.getAttribute("class").equals("delIcon") && we.getAttribute("word").equals("ho")) {
				WebUtility.accessWebUtility().clickElement(we);
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicked on cross to remove word from wordlist ", 1,
						"EQ", 1, 1);
				break;
			}
		}

		int flag = 0;
		// verification of word being removed
		master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for (WebElement we : ElementParser.accessParser().getListOfElements("div", master)) {
			if (we.getText() != null && we.getText().equals("ho")) {
				flag = 1;
				break;
			}
		}

		if (flag == 0)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Removal of word verified in list.", 1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Removal of word couldnt be verified.", 1, "EQ", 0, 1);

//			 SettingName = ElementParser.accessParser().getListOfElements("div", wb);
		SettingName = ElementParser.accessParser().getListOfElements("button", wb);
		for (WebElement Name : SettingName) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("add")) {
				WebUtility.accessWebUtility().clickElement(Name);
				break;
			}
		}

		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement Name : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (Name.getAttribute("data-dojo-attach-point") != null
					&& Name.getAttribute("data-dojo-attach-point").equals("wordText")) {
				Name.clear();
				WebUtility.accessWebUtility().clickElement(Name);
				Name.sendKeys("ho");
				break;
			}
		}

		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement Name : ElementParser.accessParser().getListOfElements("a", popup)) {
			if (Name.getText().equalsIgnoreCase("Add")) {
				WebUtility.accessWebUtility().clickElement(Name);

				TLM.accessTLM().addReport(
						" [ REPORT | Testplan ] : Clicked on the Add button on popup for adding word to list. ", 1,
						"EQ", 1, 1);
				break;
			}
		}

		// verify added word
		master = ElementParser.accessParser().processElementAsForm("DICT_WORDCONTAINER").getElementObj();
		for (WebElement we : ElementParser.accessParser().getListOfElements("div", master)) {
			if (we.getText() != null && we.getText().equals("ho")) {
				flag = 1;
				break;
			}
		}

		if (flag == 1)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word verified in list.", 1, "EQ",
					1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Addition of new added word couldnt be verified.", 1,
					"EQ", 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | TP_N_0026 ] : Execution initiated for TP_N_0026 ", 1);
	}
}