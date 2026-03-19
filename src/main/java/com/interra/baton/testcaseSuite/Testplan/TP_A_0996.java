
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
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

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

 

public class TP_A_0996 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that error message is displayed when user try to save with large value ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0996");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0996(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0996", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video settings");
		
//		TLM.accessTLM().addReport("Clicking on HDR video settings to expand it", 1, "EQ", 
//				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("HDR Video Settings"),1);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("HDR Video Settings");
		WebElement popup = TestplanOR.getElement("ALERT_MENU_POPUP");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		
		TLM.accessTLM().addReport("Expanding dropdown for verification of values", 1, "EQ",
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Perform HDR analysis using transfer characteristic"),1);
	
		flag =0;
		popup = TestplanOR.getElement("ALERT_MENU_POPUP");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("HLG");
		WebUtilityNew.accessWebUtilityNew().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Mastering Display Maximum Luminance"),"10002");
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(2);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		if(popup.getText().contains("Error: input value(10002.0) is too big. Maximum valid value is (10000.0)"))
			flag=1;
		TLM.accessTLM().addReport("VERIFICATION OF ERROR BEING REPORTED FOR VALUE 10002 HLG. ", 1, "EQ", flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
		
		WebUtilityNew.accessWebUtilityNew().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Mastering Display Maximum Luminance"),"1000");
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(2);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TLM.accessTLM().addReport("Expanding dropdown for verification of values", 1, "EQ",
				SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Perform HDR analysis using transfer characteristic"),1);
	
		
		flag =0;
		popup = TestplanOR.getElement("ALERT_MENU_POPUP");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("SMPTE-2084(PQ)");
		WebUtilityNew.accessWebUtilityNew().setElementText(SuiteUtility.accessSuiteUtility().getInputElementAfterText("Mastering Display Maximum Luminance"),"10001");
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		Browser.getBrowserInstance().delay(2);
		
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		if(popup.getText().contains("Error: input value(10001.0) is too big. Maximum valid value is (10000.0)"))
			flag=1;
		TLM.accessTLM().addReport("VERIFICATION OF ERROR BEING REPORTED FOR VALUE 10001 SMPTE-2084(PQ). ", 1, "EQ", flag, 1);
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();

		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0996", 1);
		
	}
}
