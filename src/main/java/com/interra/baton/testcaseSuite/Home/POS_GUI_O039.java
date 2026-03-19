package com.interra.baton.testcaseSuite.Home;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_O039 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that 'Context Sensitive' help Pop-up gets closed on pressing 'Esc' key.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_O039");
		attributeMap.put("SVN_REVISION", "73964");
	}

	public POS_GUI_O039(Browser browser) {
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
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_O039", 1);
//		Testplan.accessTestplan().gotoTestplanPage();
		// To get the test plan.
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Description");
		HashMap<String, ArrayList<String>> map1 = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value1 = new ArrayList<String>();
		value1.add("Check");
		map1.put("Bit Rate", value1);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map1);
		/**
		 * Click on Help Icon such that new popup appears.
		 */
		for (WebElement elem : ElementParser.accessParser().getListOfElements("img",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj())) {
			if (elem.getAttribute("src") != null && elem.getAttribute("src").contains("contextSensitiveHelp.png")) {
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :  Clicked on Help Icon.", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
			}
		}
		Browser.getBrowserInstance().delay(2);
		int flag = 0;
		WebElement help_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		if (help_pop != null) {
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Help Popup has been opened successfully!!.", 1, "EQ",
				flag, 1);
		/** Type ESCAPE Button. **/
		Actions action = new Actions(Browser.getBrowserInstance().getDriverInstance());
		action.sendKeys(Keys.ESCAPE).build().perform();
		Browser.getBrowserInstance().delay(2);
		/** Check for Help Pop-Up again. **/
		help_pop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Help Popup has been close successfully after pressing < ESC key > !!.",
				1, "EQ", (null == help_pop ? 1 : 0), 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for POS_GUI_O039", 1);
	}
}