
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

 

public class TP_A_0982 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that all 3D related checks present in test plans are shown on enabling '3D Checks' available in 'Verification Settings' of Individual Test Plan when this check is enabled in Global Settings..");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0982");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_0982(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0982", 1);
		/******** Go to testplan page. ***********/

		Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().openTestplan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		
		
		
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		WebElement sec = sectionparser.getElementObj();

		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(sec, "3D Checks", "CheckBox", "ON", "Forward",1);

		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		SuiteUtility.accessSuiteUtility().selectMenuTab("FOLDERS", 1);
		
		Testplan.accessTestplan().openTestplan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		
		
		
		sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		sec = sectionparser.getElementObj();
		flag = 0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("td", sec))
		{
			if(sec.getText().contains("Number Of Views"))
			{	flag=1;
				break;
			}
		}
		
	
		TLM.accessTLM().addReport("VERIFICATION OF NUMBER OF VIEWS IN FEATURES VERIFIED. ", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0982", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		
	}
}
