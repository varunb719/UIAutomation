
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

 

public class TP_A_1001 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that new feature is introduced  in Audio Quality as BVS Watermark and dummy URL should be present in Kantar Server URL"
				+ "Verify that user is able to save link (http://aveils.tns-mi.com/cgi-bin/verify)");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1001, TP_A_1002");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1001(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1001", 1);
		/******** Go to testplan page. ***********/
		
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		TestplanNew.accessTestplanNew().openTestplan("Audio Test Plan");

		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
//		TLM.accessTLM().addReport("VERIFICATION OF BVS WATERMARK BEING PRESENT ", 1, "EQ",SuiteUtility.accessSuiteUtility().clickOnTdWithText("BVS Watermark"),1);
		TestplanNew.accessTestplanNew().setCheckForFeature("BVSWatermarks");
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		WebElement inputfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Kantar Server URL");

		if(inputfield.getAttribute("value")!=null && inputfield.getAttribute("value").equals("www.kantar-dummy-server.com"))
			flag = 1;
			
		TLM.accessTLM().addReport("TP_A_1001 VERIFICATION OF VALUE www.kantar-dummy-server.com IN INPUT FIELD FOR BVS WATERMARK URLs", 1, "EQ", flag, 1);
		flag =0;
//		Browser.getBrowserInstance().delay(2);
//		inputfield.clear();
//		Browser.getBrowserInstance().delay(1);
//		TestplanNew.accessTestplanNew().clickOnSaveChanges();
//		
//		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
//		if(popup.getText().contains("Invalid criteria specified for BVS Watermark > Kantar Server URL. Error: Invalid value:"))
//			flag =1;
//		 
//		TLM.accessTLM().addReport("TP_A_1003 VERIFICATION OF ERROR POPUP BEING SHOWN FOR EMPTY INPUT FIELD FOR BVS WATERMARK URL", 1, "EQ", flag, 1);
//		flag =0;
//		Browser.getBrowserInstance().delay(1);
//		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
//		
		inputfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Kantar Server URL");
		
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport("Setting up another URL for bvs watermark ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().setElementText(inputfield, "http://aveils.tns-mi.com/cgi-bin/verify"),1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().openTestplan("Audio Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TLM.accessTLM().addReport("Clicking on  BVS WATERMARK ", 1, "EQ",SuiteUtility.accessSuiteUtility().clickOnTdWithText("BVS Watermark"),1);
		TestplanNew.accessTestplanNew().openRelatedSettings();
		inputfield = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Kantar Server URL");
		if(inputfield.getAttribute("value")!=null && inputfield.getAttribute("value").equals("http://aveils.tns-mi.com/cgi-bin/verify"))
			flag = 1;
			
		TLM.accessTLM().addReport("TP_A_1002 VERIFICATION OF VALUE http://aveils.tns-mi.com/cgi-bin/verify IN INPUT FIELD FOR BVS WATERMARK URLs", 1, "EQ", flag, 1);
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1001", 1);
		
	}
}
