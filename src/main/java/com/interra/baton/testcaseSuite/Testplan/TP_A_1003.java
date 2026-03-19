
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

 

public class TP_A_1003 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that when user save with empty Kantar Server URL, then pop up is shown ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1003");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1003(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1003", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		TestplanNew.accessTestplanNew().openTestplan("Audio Test Plan");

		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
//		TLM.accessTLM().addReport("VERIFICATION OF BVS WATERMARK BEING PRESENT ", 1, "EQ",SuiteUtility.accessSuiteUtility().clickOnTdWithText("BVS Watermark"),1);
		TestplanNew.accessTestplanNew().setCheckForFeature("BVSWatermarks");
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		WebElement inputfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Kantar Server URL");

		flag =0;
		inputfield.sendKeys("OOPS");
		inputfield.clear();
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(1);
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		if(popup.getText().contains("Invalid criteria specified for BVS Watermark > Kantar Server URL. Error: Invalid value:"))
			flag =1;
		 
		TLM.accessTLM().addReport("TP_A_1003 VERIFICATION OF ERROR POPUP BEING SHOWN FOR EMPTY INPUT FIELD FOR BVS WATERMARK URL", 1, "EQ", flag, 1);
		flag =0;
		Browser.getBrowserInstance().delay(1);
		//close popup operation
		popup = CommonUtility.getDisplayedElement("POPUP_CLOSE_BUTTON");
		TLM.accessTLM().addReport("Closing popup",1,"EQ",WebUtilityNew.accessWebUtilityNew().clickElement(popup),1);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1003", 1);
		
	}
}
