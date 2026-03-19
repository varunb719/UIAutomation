package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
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

public class TP_O_0061 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify search of conformance checks works on basis of Check Id.");
		attributeMap.put("JIRA_ID", "BTN-32882");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_O_0061");
		attributeMap.put("SVN_REVISION","92801");	
	}
	public TP_O_0061(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {	
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_O_0061", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		WebElement ele = TestplanOR.getElement("Conformance_Search_Left");
		TLM.accessTLM().addReport("Clicking on Search Button on conformance Page ",1, "EQ",WebUtility.accessWebUtility().clickElement(ele) , 1);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check Id"),"19853");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		Browser.getBrowserInstance().delay(5);
		/*** Searching for the CheckId 19853 Which is present ***/
		TLM.accessTLM().addReport("Searching of Conformance checks on the basis of Check Id is working and is present", 1, "EQ", getCheck_Id("19853"), 1);
		/*** Searching for the CheckId 198544 Which is not present ***/
		WebUtility.accessWebUtility().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Check Id"),"198544");
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("Conformance_Search_Right"));
		TLM.accessTLM().addReport("Searching of Conformance checks on the basis of Check Id is working and is not present", 1, "NE", getCheck_Id("198544"), 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_O_0061 ..... ",1); 	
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