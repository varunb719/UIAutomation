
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
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_F_0033 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that diffs are not displayed while comparing the testplans for combination check if both the testplan has same check and setting");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_F_0033");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_F_0033(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_F_0033", 1);
		/******** Go to testplan page. ***********/
		
		String original = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TC_TP1482");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TC_TP1482_1");
		
		Testplan.accessTestplan().openTestplan("TC_TP1482");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Black Frames", "Silence");
			
		Testplan.accessTestplan().openTestplan("TC_TP1482_1");
		Testplan.accessTestplan().selectTestplanSection("Combination of Quality Checks");
		
		Testplan.accessTestplan().CreateCombinationsOfChecks("Black Frames", "Silence");
		
		
		Testplan.accessTestplan().gotoTestplanPage();
        ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement sec = sectionparser.getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "TC_TP1482", "CheckBox", "ON", "Backward");
		WebUtility.accessWebUtility().editFormElementForLabel(sec, "TC_TP1482_1", "CheckBox", "ON", "Backward");

		
    	String previous =  objBrowser.getDriverInstance().getWindowHandle();
    	
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL");
		sec = tabparser.getElementObj();

		for (WebElement elem : ElementParser.accessParser().getListOfElements("a", sec)) {
			if (elem.getText().equals("Compare")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_F_0033  ] : Clicked on Compare button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(3);
		for (String winHandle : objBrowser.getDriverInstance().getWindowHandles()) {
			objBrowser.getDriverInstance().switchTo().window(winHandle);
		}
		
		Browser.getBrowserInstance().delay(5);
		
		tabparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		sec = tabparser.getElementObj();
		flag = 0;
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", sec)) {
			System.out.println(elem.getText());
			
			if (elem.getText().contains("There is no difference between selected Test Plans.")){
				flag++;
				break;
			}
			
		}
		
		TLM.accessTLM().addReport(" diffs are not displayed while comparing the testplans for combination check if both the testplan has same check and setting", 1, "EQ",
				flag, 1);
		
		if(!original.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{Browser.getBrowserInstance().getDriverInstance().close();
		Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
		}
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_F_0033", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TC_TP1482");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TC_TP1482_1");
		
	}
}
