package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_A_1031 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that User is not able to save testplan if given value does not match the hh:mm:ss:ff or hh:mm:ss;ff form"
				+ "Check that User is not able to save testplan if given value does not match the hh:mm:ss:ff or hh:mm:ss;ff form"
				+ "Check that user is not able to save testplan if user select between/not beween option and the unit is different for Video duration for hh:mm:ss:ff or hh:mm:ss;ff form"
				+ "Check that user is not able to save testplan if user select between/not beween option and the unit is same but restrictions are different for Video duration for hh:mm:ss:ff or hh:mm:ss;ff form"
				+ "Check that user is not able to save testplan if user select complex restriction and the unit is different for Video duration for hh:mm:ss:ff or hh:mm:ss;ff form");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1031, TP_A_1033, TP_A_1034, TP_A_1035");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1031(Browser browser) {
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
		// Calling importing and copy testplan Api
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1031", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("Duration");
		TestplanNew.accessTestplanNew().setLogForFeature("Duration");
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
		WebElement field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "10") 
				);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(4);
		String contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: Invalid durations specified for (hh:mm:ss;ff/hh:mm:ss:ff) format"))
			flag=1;
		
		TLM.accessTLM().addReport("TP_A_1031 Verified the error in popup " + contents, 1, "EQ", 1, flag);
		flag=0;
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		
		//TP_A_1032
//		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",1);
//		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("is");
//		
//		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
//		Browser.getBrowserInstance().delay(2);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
//		WebElement field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
//				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
//		TLM.accessTLM().addReport("Setting text in the textbox", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "01:25:14;23") 
//				);
//		
//		TestplanNew.accessTestplanNew().clickOnSaveChanges();
//		String contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
//		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: Invalid duration 01:25:14;23 for format hh:mm:ss:ff provided."))
//			flag=1;
//		
//		TLM.accessTLM().addReport("TP_A_1032 Verified the error in popup " + contents, 1, "EQ", 1, flag);
//		flag=0;
//		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		
		
		//TP_A_1033
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox ofr first value ", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "00:00:00:00") 
				);
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",3);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss;ff");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(1); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox for second value ", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "00:00:00;55") 
				);
		
				
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(5);
		contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: All durations must be specified with same unit(hh:mm:ss;ff/hh:mm:ss:ff)"))
			flag=1;
		
		TLM.accessTLM().addReport("TP_A_1033 Verified the error in popup for between with different timecodes " , 1, "EQ", 1, flag);
		flag=0;
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("not between");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(5);
		contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: All durations must be specified with same unit(hh:mm:ss;ff/hh:mm:ss:ff)"))
			flag=1;
		
		TLM.accessTLM().addReport("TP_A_1033 Verified the error in popup for not between with different timecodes " , 1, "EQ", 1, flag);
		flag=0;
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		//TP_A_1034
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("between");
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox ofr first value ", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "00:00:00:00") 
				);
		Browser.getBrowserInstance().delay(3);
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",3);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(1); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox for second value ", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "10") 
				);
		
				
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(4);
		contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: SMPTE duration (10) not provided in valid format."))
			flag=1;
		
		TLM.accessTLM().addReport("TP_A_1034 Verified the error in popup for between with different timecodes " , 1, "EQ", 1, flag);
		flag=0;
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("not between");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(2);
		contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: SMPTE duration (10) not provided in valid format."))
			flag=1;
		
		TLM.accessTLM().addReport("TP_A_1034 Verified the error in popup for not between with different timecodes " , 1, "EQ", 1, flag);
		flag=0;
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		
		//TP_A_1035
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",1);
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("is");
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("msec");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "10") 
				);
		
		
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("Duration");
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",5);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
//		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(1); 
		field1 = SuiteUtility.accessSuiteUtility().getInputElementAfterText("more than");
		TLM.accessTLM().addReport("Setting text in the textbox for second value ", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "10:20:00:00") 
				);
		
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(5);
		contents = SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText();
		if(contents.contains("Invalid criteria specified for Duration > Duration. Error: All durations must be specified with same unit(hh:mm:ss;ff/hh:mm:ss:ff)"))
			flag=1;
		
		TLM.accessTLM().addReport("TP_A_1035 Verified the error in popup " + contents, 1, "EQ", 1, flag);
		flag=0;
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1031", 1);
	}
}
