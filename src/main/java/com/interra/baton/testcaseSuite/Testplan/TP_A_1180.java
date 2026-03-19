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
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1180 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;
	

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that If a restriction of test plan setting is modified and is saved then it should be displayed correctly after saving the test plan and refreshing or reopening the test plan edit page");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1180");
		
	}

	public TP_A_1180(Browser browser) {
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
		try{
			this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_1180 ", 1);	
		
			Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
			Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan","TP_A_1180");
			Testplan.accessTestplan().openTestplan("TP_A_1180");	
			Testplan.accessTestplan().selectTestplanSection("Video Quality");
			HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
			ArrayList<String> value = new ArrayList<String>();
			value.add("Check");
			value.add("Log");
			map.put("Color Bar", value);
			Testplan.accessTestplan().selectFeturesLogAndCheck(map);
			TestplanNew.accessTestplanNew().clickOnSaveChanges();
			
			TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
			Browser.getBrowserInstance().delay(1.5);		
			SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
			
			SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis"), 1);
			SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 6);
			SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Color Bars");
			SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:001");
			SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:001");
			TestplanNew.accessTestplanNew().clickOnSaveChanges();
			WebUtility.accessWebUtility().refreshBrowser();
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
			
			WebElement getCheckVal = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
			System.out.println("Value = "  + getCheckVal.isSelected());
			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : Selective Analysis check box value .. ",
					1, "EQ", getCheckVal.isSelected() ? 1 : 0, 1);
			WebElement getStartTimeVal = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Start Time");
			String StartTime = getStartTimeVal.getAttribute("value");
			System.out.println(getStartTimeVal.getAttribute("value"));
			
	
			WebElement getEndTimeVal = SuiteUtility.accessSuiteUtility().getInputElementAfterText("End Time");
			String EndTime = getEndTimeVal.getAttribute("value");
			System.out.println(getEndTimeVal.getAttribute("value"));
			TLM.accessTLM().addReport(" [ REPORT | testplanSettingsSection ] : After refreshing and revisiting the page, Changes made should be displayed properly ",
					1, "EQ", StartTime.equals("02:20:09:001") && EndTime.equals("10:03:04:001") ? 1 : 0, 1);
		}
			catch (Exception e) {
		        objBrowser.objTLM.addReport("[ERROR | executeTestcase] : Exception occurred - " + e.getMessage(), 0);
		        e.printStackTrace();
		    }
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try {
	        objBrowser.objTLM.addReport("[CLEANUP] Cleaning state for TP_A_1180", 1);
	        RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1180", null);
	    } catch (Exception e) {
	        objBrowser.objTLM.addReport("[CLEANUP ERROR] Failed to delete test plan: " + e.getMessage(), 0);
	    }
	}

}
