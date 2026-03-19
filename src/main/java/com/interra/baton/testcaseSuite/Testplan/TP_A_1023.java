package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1023 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	

	/***********************
 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can give n number of restrictions by using the '+” button and '-' button for the component level check 'Independent Slice Segment Count'");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1023");
		attributeMap.put("SVN_REVISION","");
	
	}

	public TP_A_1023 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author-Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_1023.",1);
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] :  Open Video test plan .",1);		
		Navigator.navigateTo("PLANNER");
		TestplanNew.accessTestplanNew().openTestplan("Video Test Plan");
	
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Open Feature HEVC Video.",1);		
		TestplanNew.accessTestplanNew().selectTestplanSection("HEVC Video");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Enable Log/Check for Slice Count.",1);		
		TestplanNew.accessTestplanNew().setLogForFeature("Slice Count");
		TestplanNew.accessTestplanNew().setCheckForFeature("Slice Count");
		
		
//		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Move to Third Pane .",1);		
//		ArrayList<WebElement> restrictions = new ArrayList<WebElement>();
//		restrictions =  TestplanOR.getListOfElements("MULTI_SEVERITY_BOX");
//		
//		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click on Check TAB .",1);		
//		TestplanOR.getElement("CHECK_TAB").click();
//		
//			
//		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click Add button 5-6 times .",1);		
//		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count -1.",1, "EQ",1,1);

		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Slice Count", 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		
		WebElement SC1 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Slice Count", 0);
		WebUtility.accessWebUtility().setElementText(SC1, "4");
	//SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Slice Count", "4");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-2.",1, "EQ",1,1);	
		
//		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1("Slice Count");
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Slice Count", 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("less than");
		WebElement SC2 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Slice Count", 1);
		WebUtility.accessWebUtility().setElementText(SC2, "");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-3.",1, "EQ",1,1);
		CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE").click();
		
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1("Slice Count");		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Slice Count", 0);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		WebElement SC3 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Slice Count", 1);
		WebUtility.accessWebUtility().setElementText(SC3, "5");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-4.",1, "EQ",1,1);
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1("Slice Count");		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Slice Count", 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("less than");
		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Slice Count", 1);
		WebUtility.accessWebUtility().setElementText(SC4, "2");
		
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Add Restrictions on each slice Count-5.",1, "EQ",1,1);
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterTextV1("Slice Count");		
		TestplanNew.accessTestplanNew().expandRestrictionDropdownInThirdPane("Slice Count", 1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("less than");

		WebElement SC5 = TestplanNew.accessTestplanNew().getRestrictionElementByName("Slice Count", 1);
		WebUtility.accessWebUtility().setElementText(SC5, "12");
		if(TestplanNew.accessTestplanNew().getSizeofDropDown("Slice Count") == 5){
			this.objBrowser.objTLM.addReport("'+' SIGN OF SLICE COUNT WORKING FINE", 1,"EQ", 1, 1);
		}
		else {
			this.objBrowser.objTLM.addReport(" ISSUE ON '-' SIGN OF SLICE COUNT ", 1,"EQ", 0, 1);
			
		}
	
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click on '-' button 5 times .",1);
		
		TestplanNew.accessTestplanNew().clickOnMinusButtonAfterText("Slice Count");
		TestplanNew.accessTestplanNew().clickOnMinusButtonAfterText("Slice Count");
		TestplanNew.accessTestplanNew().clickOnMinusButtonAfterText("Slice Count");
		TestplanNew.accessTestplanNew().clickOnMinusButtonAfterText("Slice Count");
		TestplanNew.accessTestplanNew().clickOnMinusButtonAfterText("Slice Count");
	
		if(TestplanNew.accessTestplanNew().getSizeofDropDown("Slice Count") == 1){
			this.objBrowser.objTLM.addReport(" '+' SIGN OF SLICE COUNT WORKING FINE", 1,"EQ", 1, 1);
		}
		else {
			this.objBrowser.objTLM.addReport("ISSUE ON '-' SIGN OF SLICE COUNT ", 1,"EQ", 0, 1);
			
		}
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Click on Save Changes .",1);		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
	
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1023", 1);
	}
}
