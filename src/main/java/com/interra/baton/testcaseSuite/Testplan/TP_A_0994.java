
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

 

public class TP_A_0994 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that this setting i.ei.HDR video setting is in disable mode in inherit is selected in HRD video settings.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0994");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0994(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0994", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video settings");
		
		TLM.accessTLM().addReport("Clicking on HDR video settings to expand it", 1, "EQ", 
				SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("HDR Video Settings"),1);

		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[normalize-space(text())='Mastering Display Maximum Luminance']//following::input[not(@readonly)]"));

		if(elem.getAttribute("aria-disabled")!= null && elem.getAttribute("aria-disabled").equals("true"))
			flag=1;
		
		if(TestplanSettingsOR.getElement("HDRVideoSettings_TransferCharacteristics").getAttribute("aria-disabled")!= null && TestplanSettingsOR.getElement("HDRVideoSettings_TransferCharacteristics").getAttribute("aria-disabled").equals("true"))
			flag++;
			
			
		TLM.accessTLM().addReport("TP_A_0994   VERIFICATION OF FIELDS BEING DISABLED IN TEST PLAN SETTINGS. ", 1, "EQ", flag, 2);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0994", 1);
		
	}
}
