package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_O_0062 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify search of conformance checks works on basis of Check Id.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_O_0062");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0062(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {	
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0062", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		/*** Select Format H.264 video ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("H.264 Video");
		/*** Select Severiy Warning ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Severity");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Warning ");
		/*** Select Enabled As "No"  ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Enabled");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("No ");
		Browser.getBrowserInstance().delay(5);
	//	WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
	//	WebUtility.accessWebUtility().selectFormButton(null,"Search");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Search");
		Browser.getBrowserInstance().delay(5);
		/*** Searching On the basis of Format, Severity, Enabled   and check Id '12227' is result***/
		TLM.accessTLM().addReport("Searching On the basis of Format, Severity, Enabled   and check Id '12227' is result", 1, "EQ", getCheck_Id("12227"), 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0062 ..... ",1); 	
	}
	
	public int getCheck_Id(String check) {
		String Xpath = "//span[contains(text(),"+check+")]";
		WebElement ele1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		return ele1.isDisplayed() ?1:0;
	}
}