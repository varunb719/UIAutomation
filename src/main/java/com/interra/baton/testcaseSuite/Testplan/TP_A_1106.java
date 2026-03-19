package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1106 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to select multiple options in Container description → Location of closed cation");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1106");
		attributeMap.put("SVN_REVISION","92578");	
	}
	public TP_A_1106(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Test Case *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1106..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_1106");
		Testplan.accessTestplan().openTestplan("TP_A_1106");
		TestplanNew.accessTestplanNew().ClickOnSection("Container");
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Log");
		value.add("Check");	
		map.put("Location of Closed Captions", value);
		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
		ArrayList<String> list = new ArrayList();
		list.add("Video (ATSC A/72)");
		list.add("Container (SMPTE 436M)");
		WebElement elem11 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//select[@name='CCLocation']"));
		SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(elem11,list);
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		ArrayList<String> list1 = new ArrayList();
		list1.add("Video (ATSC A/72)");
		list1.add("Container (SMPTE 436M)");
		TLM.accessTLM().addReport(" [ REPORT | TP_A_1106 ] : Setting is same before and after saving ",1, "EQ",SuiteUtility.accessSuiteUtility().verifyMultipleValuesInSelect(elem11, list1), 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1106..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1106");
	}
}