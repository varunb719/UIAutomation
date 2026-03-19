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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1105 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that Info severity is added for Nielsen Watermark under Audio Quality and user is able to save it");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1105");
		attributeMap.put("SVN_REVISION","92641");	
	}
	public TP_A_1105(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Test Case *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1105..... ",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_1105");
		Testplan.accessTestplan().openTestplan("TP_A_1105");
		
		Testplan.accessTestplan().selectTestplanSection("Audio Quality");
		Testplan.accessTestplan().clickOnCheckName("Nielsen WaterMark");
		TestplanNew.accessTestplanNew().setLogForFeature("Nielsen WaterMarks");
		TestplanNew.accessTestplanNew().setCheckForFeature("Nielsen WaterMarks");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Info");
		/** To save the changes **/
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
		SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Nielsen WaterMarks");
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-checkboxname='Nielsen WaterMarks_logboxUncompressedAudioCommon']"));
		int flag1 = ele.isSelected()?1:0;
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@data-checkboxname='Nielsen WaterMarks_checkboxUncompressedAudioCommon']"));
		int flag2 = ele.isSelected()?1:0;
		TLM.accessTLM().addReport(" [ REPORT | TP_A_1105 ] : Setting is same before and after saving  ", 1, "EQ",flag1+flag2, 2);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1105..... ",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1105");
	}
}