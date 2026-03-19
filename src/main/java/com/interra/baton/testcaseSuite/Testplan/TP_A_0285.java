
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
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0285 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that from 5.1 User Can Input Multiple Values of M & N Pairs in GOP Structure");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0285");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0285(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0285", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		
		
		
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement sec = sectionparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "GOP Structure", "CheckBox", "ON", "Forward", 2);
		
		TestplanNew.accessTestplanNew().setCheckForFeature("GOP Structure");
		
//		sec = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
//		
//		
//	
//		
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", sec))
//		{
//			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
//			{
//				TLM.accessTLM().addReport("Clicking on add button", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		TestplanNew.accessTestplanNew().openRelatedSettings();
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("M and N");
		sec = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		flag =0;
		int m =0;
		int n =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", sec))
		{
			if(elem.getAttribute("name")!= null)
			{
				if(elem.getAttribute("name").equals("M"))
				{	if(m==0)
						TLM.accessTLM().addReport("SEtting value for M 1", 1, "EQ", WebUtility.accessWebUtility().setElementText(elem,"4"), 1);
					else
						TLM.accessTLM().addReport("SEtting value for M 2", 1, "EQ", WebUtility.accessWebUtility().setElementText(elem,"44"), 1);
				
					flag++;
					m++;
					
				}if(elem.getAttribute("name").equals("N"))
				{	if(n==0)
						TLM.accessTLM().addReport("SEtting value for N 1", 1, "EQ", WebUtility.accessWebUtility().setElementText(elem,"6"), 1);
					else
						TLM.accessTLM().addReport("SEtting value for N 2", 1, "EQ", WebUtility.accessWebUtility().setElementText(elem,"66"), 1);
				
					flag++;
					n++;
				}
			}
			if(flag==4)
				break;
		}
		
		
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		Testplan.accessTestplan().gotoTestplanPage();
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("GOP Structure");
		
		TestplanNew.accessTestplanNew().openRelatedSettings();
		sec = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", sec))
		{
			if(elem.getAttribute("name")!= null)
			{
				if(elem.getAttribute("name").equals("M"))
				{flag++;
				}
				if(elem.getAttribute("name").equals("N"))
				{flag++;
				}
			}
		}
		
		System.out.println("Flag " + flag);
		TLM.accessTLM().addReport("VERIFICATION OF 2 M and 2 N fields ", 1, "EQ", flag, 4);
		

		TLM.accessTLM().addReport("VERIFICATION OF 2 M and 2 N fields through hidden element set value ", 1, "EQ",
		Browser.getBrowserInstance().getDriverInstance().findElements(
				By.xpath("//*[@value='[{\"M\":\"v == 4\",\"N\":\"v == 6\"},{\"M\":\"v == 44\",\"N\":\"v == 66\"}]']")
				).size(),1);
		
			
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0285", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		
	}
}
