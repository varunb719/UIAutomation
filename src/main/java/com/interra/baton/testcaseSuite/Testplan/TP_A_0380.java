package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SmartFolder;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_0380 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	int flag = 0;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that on fresh installation user is able to add multiple severity to Test tone check.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0380");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_0380 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase 
	 * Author : Garima*
	 ************************/
	public  final void executeTestcase() {
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0380.", 1);
		Navigator.navigateTo("PLANNER");		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Test Plan for Audio Test Plan.", 1);
		TestplanNew.accessTestplanNew().copyTestplan("Audio Test Plan", "Audio_Test_Plan_COPY", "OK");
		Browser.getBrowserInstance().delay(10);
		TestplanNew.accessTestplanNew().openTestplan("Audio_Test_Plan_COPY");		
		Browser.getBrowserInstance().delay(10);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click on Audio Quality.", 1);
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		Browser.getBrowserInstance().delay(10);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Check Feature for Test Plan.", 1);
		TestplanNew.accessTestplanNew().setCheckForFeature("Test Tone");			
		ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as");
		try{
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Info");
		}
		catch(Exception e){
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Info is not Present ", 1 ,"EQ",0,1);
			
		}
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Level", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC1 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Level", 0);
		WebUtility.accessWebUtility().setElementText(SC1, "-10");
		
		WebElement SC2 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Level", 1);
		WebUtility.accessWebUtility().setElementText(SC2, "-9");	
		
		
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Minimum Duration", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC3 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Minimum Duration", 0);
		WebUtility.accessWebUtility().setElementText(SC3, "1000");
		
		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Minimum Duration", 1);
		WebUtility.accessWebUtility().setElementText(SC4, "1100");	
		
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Frequency", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC5 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Frequency", 1);
		WebUtility.accessWebUtility().setElementText(SC5, "750");
		
		WebElement SC6 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Frequency", 2);
		WebUtility.accessWebUtility().setElementText(SC6, "850");
	
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALT_ADD_BUTTON"));
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as");
		try{
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Fatal");
		}
		catch(Exception e){
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Fatal is not Present ", 1 ,"EQ",0,1);
			
		}
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Level", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC7 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Level", 0);
		WebUtility.accessWebUtility().setElementText(SC7, "-9");
		
		WebElement SC8 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Level", 1);
		WebUtility.accessWebUtility().setElementText(SC8, "-8");	
		
		
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Minimum Duration", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC9 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Minimum Duration", 0);
		WebUtility.accessWebUtility().setElementText(SC9, "1100");
		
		WebElement SC10 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Minimum Duration", 1);
		WebUtility.accessWebUtility().setElementText(SC10, "1200");	
		
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Frequency", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC11 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Frequency", 1);
		
		WebUtility.accessWebUtility().setElementText(SC11, "950");
	
		WebElement SC12 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Frequency", 2);
		WebUtility.accessWebUtility().setElementText(SC12, "1050");

		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("ALT_ADD_BUTTON"));
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as");
		try{
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Warning");
		}
		catch(Exception e){
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Warning is not Present ", 1 ,"EQ",0,1);
			
		}
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Level", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC13 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Level", 0);
		WebUtility.accessWebUtility().setElementText(SC13, "-7");
		
		WebElement SC14 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Level", 1);
		WebUtility.accessWebUtility().setElementText(SC14, "-6");	
		
		
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Minimum Duration", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC15 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Minimum Duration", 0);
		WebUtility.accessWebUtility().setElementText(SC15, "1300");
		
		WebElement SC16 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Minimum Duration", 1);
		WebUtility.accessWebUtility().setElementText(SC16, "1400");	
		
		try{
			TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Frequency", 0);
		}
		catch(Exception e){
			System.out.println(e);
		}
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		WebElement SC17 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Frequency", 1);
		
		WebUtility.accessWebUtility().setElementText(SC17, "1050");
		
		WebElement SC18 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Frequency", 2);
		WebUtility.accessWebUtility().setElementText(SC18, "1150");

		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
			
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_380.", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Audio_Test_Plan_COPY");
		
	}


}

