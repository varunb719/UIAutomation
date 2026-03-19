
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_O_0030 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<A conformance check added up - 3663 GOP Alignment error>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0030");
		attributeMap.put("SVN_REVISION","75109");	
	}
	public TP_O_0030(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_O_0030", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		/*** Select Format All video ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Format");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("All ");
		/*** Select Severiy All ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Severity");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("All ");
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check Id"),"3663");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		Browser.getBrowserInstance().delay(5);
		/*** A new Check is being added  [ 3663 GOP Alignment error ] ***/
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :A conformance check added up - 3663 GOP Alignment error", 1, "EQ", getCheck_Id("3663"),1);
	}
	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1103 ..... ",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
	}
	public int getCheck_Id(String check) {
		String Xpath = "//span[contains(text(),"+check+")]";
		List<WebElement>ele = new ArrayList<>(); 
		ele = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(Xpath));
		for(WebElement itr : ele) {
			if(itr.isDisplayed())
				return 1;
		}
		return 0;
	}
}