package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_0439 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	int flag;
	int flag1;
	int flag2;
	int ffFlg;
	int bfFlg;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String,String>();
		attributeMap.put("SCENARIO", "Verify that severity Info has Been Added for Up conversion, Freeze frame , Black frame And Silence.");
		attributeMap.put("JIRA_ID" ,"None");
		attributeMap.put("PRIORITY", "1,0");
		attributeMap.put("TESTCASE_ID", "TP_A_0439");		
		attributeMap.put("SVN_REVISION","");
	}
	
	public TP_A_0439(Browser browser){
		objBrowser  = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}
	/*
	 * Execute Test Case
	 * Author- Garima
	 * Discuss with Aditya - Need to change in Test case sheet (step 7) 
	 * should be present except should not be
	 */
	
	public void executeTestcase(){
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0439", 1);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Test plan and Video Quality", 1);		
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Set check for Feature - Black Frames and Check Severity", 1);
		bfFlg = TestplanNew.accessTestplanNew().setCheckForFeature("Black Frames");		
		if(bfFlg == 0){
			this.objBrowser.objTLM.addReport("Black Frames feature is not available ", 1, "EQ", 0,1);
		}
		else{
			this.objBrowser.objTLM.addReport("Black Frames feature is available ", 1, "EQ", 1,1);			
			TestplanNew.accessTestplanNew().setCheckForFeature("Black Frames");
			ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
			restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
			
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Black Frames is  Present ", 1 ,"EQ",1,
					SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as"));	
			
			try{
				SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Info");
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Info is Present - Black Frames", 1 ,"EQ",1,1);
			}
			catch(Exception e){
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Info is not Present - Black Frames", 1 ,"EQ",0,1);
				
			}
		}
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Set check for Feature - Freeze Frames and Check Severity", 1);		
		ffFlg = TestplanNew.accessTestplanNew().setCheckForFeature("Freeze Frames");	
		if(ffFlg == 0 ){
			this.objBrowser.objTLM.addReport("Freeze Frames feature is not available ", 1, "EQ", 0,1);
		}	
		else{
			this.objBrowser.objTLM.addReport("Freeze Frames feature is available ", 1, "EQ", 1,1);			
			TestplanNew.accessTestplanNew().setCheckForFeature("Freeze Frames");
			ArrayList<WebElement> restrictions1 = new ArrayList<WebElement>();
			restrictions1 =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
			this.objBrowser.objTLM.addReport("Third Pane", 1);
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Expand Report as " ,1 ,"EQ",1,
					SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as"));	
			
	
			try{
				SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Info");
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Info is Present - Freeze Frames", 1 ,"EQ",1,1);
				
			}
			catch(Exception e){
				this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Info is not Present - Freeze Frames", 1 ,"EQ",0,1);				
			}	
		}
			
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Verify Log Disable for Black Frames", 1);		
		TestplanNew.accessTestplanNew().verifyLogDisable("Black Frames");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Verify Log Disable for Freeze Frames", 1);
		TestplanNew.accessTestplanNew().verifyLogDisable("Freeze Frames");
			
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Test Plan Settings ", 1);	
		WebUtility.accessWebUtility().clickElement(TestplanOR.getElement("TEST_PLAN_SETTINGS_LABEL"));
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Audio settings");		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Silence PRESENT", 1 ,"EQ",1,
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Silence"));	
//		
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");		
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Video and Image settings");	
		
		Browser.getBrowserInstance().delay(3);
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : BLACK FRAMES PRESENT", 1 ,"EQ",1,
				SuiteUtility.accessSuiteUtility().checkDisplayedTextInTestPlanSetting("BlackFrames"));	
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : FREEZE AND DUPLICATE FRAMES  Present - Freeze Frames", 1 ,"EQ",1,
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Freeze and Duplicate Frames"));
		}
	
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0439.", 1);
		
		
		}
	

}
