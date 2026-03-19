package com.interra.baton.testcaseSuite.Testplan;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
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
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_1101 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify 'Verify user can enable/disable \"Show Advanced Options\" for GOP structure check.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1101");
		attributeMap.put("SVN_REVISION", "92584");
	}

	public TP_A_1101(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase
	 * @throws XmlRpcException
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1101", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_A_1101");
		Testplan.accessTestplan().openTestplan("TP_A_1101");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		Testplan.accessTestplan().clickOnCheckName("GOP Structure");
		TestplanNew.accessTestplanNew().setCheckForFeature("GOP Structure");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		int flag = 0;
		WebElement tablist = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB").getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("tr", tablist)) {
			if (elem.getText().contains("M and N") || elem.getText().contains("Ignore Error Count")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport("[ REPORT | TP_A_1101 ] : 2 Related Setting Feature are shown before enabling check for 'Show Advanced Options  '", 1, "EQ", flag, 2);
	    flag = 0;
	    SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show Advanced Options"),1);
	   // TestplanNew.accessTestplanNew().enableShowAdvancedOptions();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", tablist)) {
			//System.out.println("Elemet  == " + elem.getText());
			if (elem.getText().contains("Ignore Error Count") || elem.getText().contains("Number of GOPs in initial GOP set")) {
				flag++;
			}
			if (elem.getText().contains("Number of GOPs in last GOP set") || elem.getText().contains("M and N for initial GOP set")) {
				flag++;
			}
			if (elem.getText().contains("M and N for last GOP set") || elem.getText().contains("M and N")) {
				flag++;
			}
		}
		flag--;
		TLM.accessTLM().addReport("[ REPORT | TP_A_1101 ] : 6 Related Setting Feature are shown after enabling check for 'Show Advanced Options  '", 1, "EQ", flag, 6);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1101", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1101");
	}
}
