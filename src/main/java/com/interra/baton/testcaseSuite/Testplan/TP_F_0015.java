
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

 

public class TP_F_0015 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton does not show any diff between two test plans if both have different versions in them, but the draft version of test plans are same.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_F_0015");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_F_0015(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_F_0015", 1);
		/******** Go to testplan page. ***********/
		String original = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_F_0015");		
		
		Testplan.accessTestplan().copyTestPlanUsingAPI("TP_F_0015", "TP_F_0015_Copy");		
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("Disable log for all Auto QC features");
		array.add("Disable check for all Auto QC features");
		Testplan.accessTestplan().openTestplan("TP_F_0015_Copy");
		Browser.getBrowserInstance().delay(2);;
		Testplan.accessTestplan().selectTestplanAction("TP_F_0015_Copy",array,1);
		
		array.clear();
		array.add("Enable log for all Auto QC features");
		array.add("Enable check for all Auto QC features");
		Testplan.accessTestplan().openTestplan("TP_F_0015");
		Testplan.accessTestplan().selectTestplanAction("TP_F_0015",array,1);
		
		
		Testplan.accessTestplan().createTestplanVersion("TP_F_0015", "a");
		
		Testplan.accessTestplan().createTestplanVersion("TP_F_0015_Copy", "a");
		
		
		//enable version
		
		array.clear();
		array.add("Enable log for all Auto QC features");
		array.add("Enable check for all Auto QC features");
		Testplan.accessTestplan().openTestplan("TP_F_0015_Copy");
		Testplan.accessTestplan().selectTestplanAction("TP_F_0015_Copy",array,1);
		
		
		String win =Testplan.accessTestplan().compareTestPlans("TP_F_0015_Copy", "TP_F_0015");
		
		Browser.getBrowserInstance().delay(2);
		
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement sec = tabparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", sec)) {
			System.out.println(elem.getText());
			
			if (elem.getText().contains("There is no difference between selected Test Plan")){
				flag++;
				break;
			}
			
		}
		
		TLM.accessTLM().addReport(" VALIDATED THAT NO DIFF IS SHOWN FOR CLONED - VERSIONED TEST PLANS.", 1, "EQ",
				flag, 1);
		if(!original.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
		{	Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(win);
		}
		

		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_E_1482", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0015");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_F_0015_Copy");
	}
}
