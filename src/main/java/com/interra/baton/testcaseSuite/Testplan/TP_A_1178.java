package com.interra.baton.testcaseSuite.Testplan;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1178 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;
	

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that If Complex restriction of a check is saved then it should be displayed correctly after saving the test plan and refreshing or reopening the test plan edit page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1178");
		
	}

	public TP_A_1178(Browser browser) {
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
	try {
	    this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_1178 ", 1);		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_1178");
		TestplanNew.accessTestplanNew().openTestplan("TP_A_1178");

		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Configure Dropout Types");
		Browser.getBrowserInstance().delay(1);
		WebElement checkelem = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Editing");
		SuiteUtility.accessSuiteUtility().setCheckBox(checkelem, 0);
		SuiteUtility.accessSuiteUtility().setCheckBox(checkelem, 1);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Editing Errors");
		
		WebElement checkelement = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Editing Errors");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Dropout Duration persist for", 2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("frame(s)");
		
		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionInputElementAfterText("Dropout Duration persist for", 1);
		SC4.getAttribute("name");
		WebUtility.accessWebUtility().setElementText(SC4, "10");	
		TestplanNew.accessTestplanNew().clickOnSaveChanges();			
		WebUtility.accessWebUtility().refreshBrowser();		

		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
		
		Testplan.accessTestplan().clickOnCheckName("Dropout");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Configure Dropout Types");
		
		WebElement checkboxEditingVal = SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Editing");
		TLM.accessTLM().addReport(" [ REPORT | TESTPLAN CHECKS RESTRICTION ] : After refreshing and revisiting the page, Changes made should be displayed properly - 1 ",
				1, "EQ", checkboxEditingVal.isSelected() ? 1 : 0, 1);
	
	    WebElement getInputElement = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Dropout Duration persist for", 1);
	    System.out.println(getInputElement.getAttribute("value"));
	    TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : After refreshing and revisiting the page, Changes made should be displayed properly - 2 ",
				1, "EQ", getInputElement.getAttribute("value").equals("10")? 1 : 0, 1);
	} catch (Exception e) {
		objBrowser.objTLM.addReport("[ERROR] Unexpected Exception: " + e.getMessage(), 0);
		e.printStackTrace();
	}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try{
			this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Clean State initiated for TP_A_1178.", 1);
		
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1178", null);
		}catch (Exception e) {
			objBrowser.objTLM.addReport("[CLEANUP ERROR] : Failed to delete test plan - " + e.getMessage(), 0);
		}
	}

}
