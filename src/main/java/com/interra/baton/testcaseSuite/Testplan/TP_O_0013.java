package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_O_0013 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Ent only: Verify that user having user rights does not make any modification in the Conformance Check page.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0013,TP_O_0014,TP_O_0015");
		attributeMap.put("SVN_REVISION", "63489");
	}

	public TP_O_0013(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user", "user", 1);
		this.verifyQuickEditButton("user");
		/** TP_O_0014 **/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("viewer", "viewer", 1);
		this.verifyQuickEditButton("viewer");
		/********** TP_O_0015 **********************/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser parser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = parser.getElementObj();
		WebUtilityNew.accessWebUtilityNew().clickOnLink("DV Video");
		Browser.getBrowserInstance().delay(5);
		parser = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		wb = parser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "11556", "CheckBox", "ON", "Backward");
		// Disable the check
		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", wb)) {
			if (ele.getAttribute("data-dojo-attach-point") != null
					&& ele.getAttribute("data-dojo-attach-point").equals("arrowBtnDom")) {
				TLM.accessTLM().addReport("Report| Testcase]: Clicked on dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}
		}
		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("a", wb)) {
			if (ele.getText().trim().equals("Disable")) {
				TLM.accessTLM().addReport("Report| Testcase]: Check disabled", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(ele) == 1 ? 1 : 0, 1);
				break;
			}

		}
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("1 check disabled for the format");
		TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Conformance check disabled  ", 1, "EQ",flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public void verifyQuickEditButton(String user)
	{ int flag =0;
	Testplan.accessTestplan().gotoConformanceChecks();	
	//		Navigator.navigateTo("Conformance Checks");
	WebUtilityNew.accessWebUtilityNew().clickOnLink("ASF");
	Browser.getBrowserInstance().delay(5);
	if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Edit Severity']")).size()==0)
		flag++;
	TLM.accessTLM().addReport("Verified the non-existence of Quick Edit button for " + user, 1,"EQ",flag,1);

	}

	public final void cleanState() {
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0013 ..... ", 1);
		// Enable it again
		Testplan.accessTestplan().gotoConformanceChecks();
		WebUtilityNew.accessWebUtilityNew().clickOnLink("DV Video");
		Browser.getBrowserInstance().delay(5);
		ElementParser parser = ElementParser.accessParser().processElementAsForm("MAPPING_TABLE");
		WebElement wb = parser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "11556", "CheckBox", "ON", "Backward");
		TLM.accessTLM().addReport("Clicking on Enable button ", 1);
		WebUtility.accessWebUtility().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='enableBtnDom']")));
		int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("1 check enabled for the format");
		TLM.accessTLM().addReport("[[ REPORT | Testcase ] : Conformance check Enabled  ", 1, "EQ",flag, 1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
}