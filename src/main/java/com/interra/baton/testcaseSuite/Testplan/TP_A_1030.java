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

 

public class TP_A_1030 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that User is able to save testplan if we give value in hh:mm:ss:ff or hh:mm:ss;ff form for Video duration");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1030");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1030(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1030", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("Duration");
		TestplanNew.accessTestplanNew().setLogForFeature("Duration");
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss:ff");
		
		WebElement field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
				SuiteUtility.accessSuiteUtility().getInputElementAfterText("Duration");
		TLM.accessTLM().addReport("Setting text in the textbox", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "01:25:14:23") 
				);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		
		//verify the value saved
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Duration");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0);
		
		String time = field1.getAttribute("value");
		if(time.equals("01:25:14:23"))
			flag=1;
		
		TLM.accessTLM().addReport("Verified the saved value: 01:25:14:23", 1, "EQ", 1, flag);
		
		
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Duration",2);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("hh:mm:ss;ff");
		
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
		TLM.accessTLM().addReport("Setting text in the textbox", 1, "EQ", 1, WebUtility.accessWebUtility().setElementText(field1, "01:45:14;44") 
				);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		flag=0;
		
		//verify the value saved
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Duration");
		field1 = TestplanNew.accessTestplanNew().getTestPlanCheckFields("Duration").get(0); 
		
		time = field1.getAttribute("value");
		if(time.equals("01:45:14;44"))
			flag=1;
		
		TLM.accessTLM().addReport("Verified the saved value: 01:45:14;44", 1, "EQ", 1, flag);
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1030", 1);
	}
}
