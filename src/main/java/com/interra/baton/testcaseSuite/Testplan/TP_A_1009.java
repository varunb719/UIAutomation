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

 

public class TP_A_1009 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that a setting related to Maximum allowed discontinuity is present in the related settings for Blockiness and when the user gives Custom inputs, then the restrictions are getting saved"
				+ "Verify that a setting related to Maximum allowed discontinuity is present in the related settings for Blockiness and the restrictions are getting saved when the user selects Auto");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1009, TP_A_1010");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1009(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1009", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Blockiness");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Maximum allowed discontinuity");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Custom");
		WebElement ipfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Maximum allowed discontinuity");
		WebUtilityNew.accessWebUtilityNew().setElementText(ipfield, "12");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Blockiness");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		ipfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Maximum allowed discontinuity");
		if(ipfield.getAttribute("value")!= null && ipfield.getAttribute("value").equals("12"))
			flag++;
			
		TLM.accessTLM().addReport("VERIFICATION OF CUSTOM VALUES BEIGN SAVED",1,"EQ",flag,1);
		flag = 0;
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Maximum allowed discontinuity");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Auto");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
				
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");

		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Blockiness");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@role='option' and text()= 'Auto']")).size() >0)
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF AUTO VALUES BEING SAVED",1,"EQ",flag,1);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1009", 1);
		
	}
}
