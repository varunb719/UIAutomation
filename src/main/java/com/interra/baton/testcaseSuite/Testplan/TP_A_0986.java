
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

 

public class TP_A_0986 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verif that a new option Living Hold has been added in Content layout under Container Description -> Content Layout Check and user can select/save this option.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0986");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0986(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0986", 1);
		/******** Go to testplan page. ***********/
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		
		TLM.accessTLM().addReport("Setting check for content layout", 1, "EQ", 1, 
		TestplanNew.accessTestplanNew().setCheckForFeature("ContentLayout"));
		
		TLM.accessTLM().addReport("Setting log for content layout", 1, "EQ", 1, 
				TestplanNew.accessTestplanNew().setLogForFeature("ContentLayout"));
		
		TLM.accessTLM().addReport("Clicking to expland dropdown for selecting video", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Define", 1));
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Video");
		
		
		TLM.accessTLM().addReport("Clicking on add button", 1, "EQ", 1,
				WebUtilityNew.accessWebUtilityNew().clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@class='addActionButtonSpan']"))));
		TLM.accessTLM().addReport("Clicking to expland dropdown for selecting TRack Ids in dropdown", 1, "EQ", 1,
				TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("For Track IDs", 1));
		
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Living Hold");
		 
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("HHr").get(0),"00");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("MMr").get(0),"02");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("SSr").get(0),"00");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("MSECr").get(0),"000");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getTestPlanCheckFields("Tolerancer").get(0),"0");
		
		TLM.accessTLM().addReport("The values have been set.", 1);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("ContentLayout");
		
		//*[@dojoattachpoint='ContentLayoutTable']
		String fieldvalues = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[@dojoattachpoint='ContentLayoutTable']")).getText();
		
		System.out.println(fieldvalues);
		if(fieldvalues.contains("Living Hold"))
			flag =1;
		
		TLM.accessTLM().addReport("The value Living Hold verified.", 1, "EQ" , 1, flag);
		flag=0;
		if (TestplanNew.accessTestplanNew().getTestPlanCheckFields("HHr").get(0).getAttribute("value").equals("00") &&
			TestplanNew.accessTestplanNew().getTestPlanCheckFields("MMr").get(0).getAttribute("value").equals("02") &&
			TestplanNew.accessTestplanNew().getTestPlanCheckFields("SSr").get(0).getAttribute("value").equals("00") &&
			TestplanNew.accessTestplanNew().getTestPlanCheckFields("MSECr").get(0).getAttribute("value").equals("000") &&
			TestplanNew.accessTestplanNew().getTestPlanCheckFields("Tolerancer").get(0).getAttribute("value").equals("0"))
			flag =1;
		
		
		TLM.accessTLM().addReport("Verification of the rest of the values of timecode and tolerance", 1, "EQ" , 1, flag);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0986", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		
	}
}
