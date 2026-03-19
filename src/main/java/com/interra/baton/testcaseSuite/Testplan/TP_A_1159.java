package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1159 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check for the newley added 4K testplans in the in-built testplan list.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1159, TP_A_1160");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1159(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1159 ..... ", 1);

		Navigator.navigateTo("Test Plans");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("BUILT_IN_BUTTON"));

		String tags = null;
		WebElement form = ElementParser.accessParser().processElementAsForm("SECTION_VIEW").getElementObj();
		outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("span", form)) {
			if (elename.getText().trim().equals("Format")) {
				Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
				actions.moveToElement(elename).perform();
				Browser.getBrowserInstance().delay(5);
				WebElement elem = ElementParser.accessParser().processElementAsForm("STANDARD_TAGS").getElementObj();
				tags = elem.getText();
				for (WebElement eleinner : ElementParser.accessParser().getListOfElements("span", elem)) {
					if (eleinner.getText().trim().equals("4K")) {
						TLM.accessTLM().addReport("Report| Testcase]: Format 4K selected in tags.", 1, "EQ",
								WebUtility.accessWebUtility().clickElement(eleinner) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}

		int flag = 0;
		/** checking all three formats in dropdown **/
		if (tags.contains("HD") && tags.contains("SD") && tags.contains("4K")) {
			flag = 1;
		}

		TLM.accessTLM().addReport(
				"[ EXPECTED RESULT | TP_A_1159 ] : While hovering over tag named \"Format\" you will see three option SD,HD,4K.",
				1, "EQ", flag == 1 ? 1 : 0, 1);

		flag = 0;
		WebElement check = SuiteUtility.accessSuiteUtility()
				.getCheckBoxBeforeText("Generic 4K Testplan with Quality Checks");
		if (check != null) {
			flag++;
		}
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility()
				.getCheckBoxBeforeText("Generic 4K Testplan with Quality Checks PSE NABJ"), 1);

		TLM.accessTLM().addReport(
				"[ EXPECTED RESULT | TP_A_1159 ] : You will be able to select from Generic 4K Testplan with Quality Checks and Generic 4K Testplan with Quality Checks PSE NABJ.",
				1, "EQ", flag == 1 ? 1 : 0, 1);

		/** click on Next button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Next");
		/** click on Next button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Next");
		/** click on Next button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Next");

		/** click on finish button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Finish");

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Stay On This Page");

		SuiteUtility.accessSuiteUtility()
				.verifyToastContent("Generic 4K Testplan with Quality Checks PSE NABJ created successfully");

		if (Testplan.accessTestplan().isTestplanExists("Generic 4K Testplan with Quality Checks PSE NABJ") == true) {
			TLM.accessTLM().addReport(
					"[ EXPECTED RESULT | TP_A_1159 ] : New testplan named Generic 4K Testplan with Quality Checks PSE NABJ has been added.",
					1, "EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					"[ EXPECTED RESULT | TP_A_1159 ] : New testplan named Generic 4K Testplan with Quality Checks PSE NABJ has been added.",
					1, "EQ", 0, 1);
		}

		flag = 0;
		String tooltip = null;
		form = ElementParser.accessParser().processElementAsForm("SECTIONS_FORM").getElementObj();
		outer: for (WebElement elename : ElementParser.accessParser().getListOfElements("tr", form)) {
			if (elename.getText().trim().contains("Generic 4K Testplan with Quality Checks PSE NABJ")) {
				try {
					for (WebElement eleid : ElementParser.accessParser().getListOfElements("span", elename)) {
						if (eleid.getAttribute("class").contains("tagimg")) {
							TLM.accessTLM().addReport("Report|Testcase]: Tag image found", 1, "EQ", 1, 1);
							Actions actions = new Actions(Browser.getBrowserInstance().getDriverInstance());
							actions.moveToElement(eleid).perform();
							Browser.getBrowserInstance().delay(3);
							tooltip = SuiteUtility.accessSuiteUtility().getToolTipMessage(true);
							break outer;
						}
					}

				} catch (Exception e) {
					TLM.accessTLM().addReport("Report|Testcase]:" + e.getMessage(), 1, "EQ", 0, 1);
				}
			}
		}

		if (tooltip.contains("Generic") && tooltip.contains("4K") && tooltip.contains("4096x216")
				&& tooltip.contains("3840x2160")) {
			flag = 1;
		}

		TLM.accessTLM().addReport("[ EXPECTED RESULT | TP_A_1159 ] :  Tags are -\r\n" + "\r\n" + "\"Generic\"\r\n"
				+ "\"4K\"\r\n" + "\"4096x2160\"\r\n" + "\"3840x2160\"", 1, "EQ", flag == 1 ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1159 ..... ", 1);

		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("Generic 4K Testplan with Quality Checks PSE NABJ",
				null);
	}
}