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
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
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


public class TP_A_0988 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user can give Motion Jerk -> persists percentage value in fractional numbers.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0988");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0988(Browser browser) {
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
		// Calling importing and copy testplan Pi
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0988", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		
		TLM.accessTLM().addReport("Setting check for Motion Jerk", 1, "EQ", 1, 
		TestplanNew.accessTestplanNew().setCheckForFeature("Motion Jerk"));
		
		Select jerktype = null;
		for(WebElement el : objBrowser.getDriverInstance().findElements(By.name("MotionJerkType")))
		{
			if(el.isDisplayed())
			{	jerktype = new Select(el); break;
			}
		}
				
		
		List<WebElement> options = jerktype.getOptions();
		 
		for(int i=0;i<options.size();i++)
			jerktype.selectByIndex(i);
		
		TLM.accessTLM().addReport("Clicking to expland dropdown for occurs", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("occurs", 1));

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		
		TLM.accessTLM().addReport("Clicking to expland dropdown for timeunit", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("occurs", 2));

		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Second");
		
		TLM.accessTLM().addReport("Clicking to expland dropdown for persists", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("persists", 1));
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("more than");
		 
		
		WebElement field = SuiteUtility.accessSuiteUtility().getInputElementAfterText("occurs");
		WebUtility.accessWebUtility().setElementText(field, "0");
		
		field = SuiteUtility.accessSuiteUtility().getInputElementAfterText("persists");
		WebUtility.accessWebUtility().setElementText(field, "0.1");
		
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getElement("USER_ACCOUNT_IMAGE"));
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		
//		TLM.accessTLM().addReport("Setting check for Motion Jerk", 1, "EQ", 1, 
//		TestplanNew.accessTestplanNew().setCheckForFeature("Motion Jerk"));
		Testplan.accessTestplan().clickOnCheckName("Motion Jerk");
		
		field = SuiteUtility.accessSuiteUtility().getInputElementAfterText("occurs");
		if(field.getAttribute("value").equals("0"))
			flag++;
		

		field = SuiteUtility.accessSuiteUtility().getInputElementAfterText("persists");
		if(field.getAttribute("value").equals("0.1"))
			flag++;
		
		for(WebElement el : objBrowser.getDriverInstance().findElements(By.name("MotionJerkType")))
		{
			if(el.isDisplayed())
			{	jerktype = new Select(el); break;
			}
		}
		if(jerktype.getAllSelectedOptions().size()==options.size())
		{
			flag++;
		}
		
		
		TLM.accessTLM().addReport("Verification of both setting values for Motion jerk and all values being selected from dropdown. ", 1, "EQ" , 3, flag);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0988", 1);
		
	}
}
