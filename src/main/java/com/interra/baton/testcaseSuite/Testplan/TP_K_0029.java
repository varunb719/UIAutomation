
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
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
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

public class TP_K_0029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	TreeMap<String, String> usermap;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Audio Quality checks under Eyeball QC section.-For imported testplan.");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_K_0029");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0029(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0029, TC_TP_1325, TC_TP_1326", 1);

		/******** Open test plan and enable check ***********/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");

		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		List<WebElement> list_features = new ArrayList<WebElement>();
		list_features = ElementParser.accessParser().getListOfElements("tr", fe);
//		if(list_features.size()!=5){
//			TLM.accessTLM().addReport(
//					" [ REPORT | Testcase ] :  All the given checks are there", 1, "EQ",
//					flag, 5);
//			return;
//		}
		for (WebElement tab1 : list_features) {
			if ((tab1.getText().trim().contains("Check") && !tab1.getText().trim().contains("Log"))
					|| tab1.getText().trim().equals("AV Sync") || tab1.getText().trim().equals("Audio and CC Sync")
					|| tab1.getText().trim().equals("Hum") || tab1.getText().trim().equals("Unclear Audio")) {
				flag++;
			}
		}
		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Audio Quality checks under Eyeball QC section,For imported testplan are visible and is only checkable", 1, "EQ",
				flag, 5);
		
		
		Testplan.accessTestplan().selectTestplanSection("Video");
		 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		 fe = featuresparser.getElementObj();
		 list_features.clear();
		 list_features = new ArrayList<WebElement>();
		 list_features = ElementParser.accessParser().getListOfElements("tr", fe);
//		if(list_features.size()!=5){
//			TLM.accessTLM().addReport(
//					" [ REPORT | Testcase ] :  All the given checks are there", 1, "EQ",
//					flag, 5);
//			return;
//		}
		 flag=0;
		for (WebElement tab1 : list_features) {
			if ((tab1.getText().trim().contains("Check") && !tab1.getText().trim().contains("Log"))//ONE EYEBALL QC CHECK REMOVED IN 7.4
					|| tab1.getText().trim().equals("Aspect Ratio")
					|| tab1.getText().trim().equals("Progressive Rollers") || tab1.getText().trim().equals("Slate")|| tab1.getText().trim().equals("Spelling and Punctuation")) {
				flag++;
			}
		}
		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Video Quality checks under Eyeball QC section,For imported testplan are visible and is checkable", 1, "EQ",
				flag, 5);
		
		/************************
		TC_TP_1325
		 ************************/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Audio Test Plan");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("Audio Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");

		 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		 fe = featuresparser.getElementObj();
		 list_features.clear();
		 list_features = ElementParser.accessParser().getListOfElements("tr", fe);
		 flag=0;
		for (WebElement tab1 : list_features) {
			if ((tab1.getText().trim().contains("Check") && !tab1.getText().trim().contains("Log"))
					|| tab1.getText().trim().equals("AV Sync") || tab1.getText().trim().equals("Audio and CC Sync")
					|| tab1.getText().trim().equals("Hum") || tab1.getText().trim().equals("Unclear Audio")) {
				flag++;
			}
		}
		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Audio Quality checks under Eyeball QC section,For imported testplan..", 1, "EQ",
				flag, 5);

		/************************
		TC_TP_1326
		 ************************/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("Video Test Plan");
		 Testplan.accessTestplan().selectTestplanSection("Video");
		 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		 fe = featuresparser.getElementObj();
		 list_features.clear();
		 list_features = new ArrayList<WebElement>();
		 list_features = ElementParser.accessParser().getListOfElements("tr", fe);

		 flag=0;
		for (WebElement tab1 : list_features) {//ONE EYEBALL QC CHECK REMOVED IN 7.4
			if ((tab1.getText().trim().contains("Check") && !tab1.getText().trim().contains("Log"))
					|| tab1.getText().trim().equals("Aspect Ratio")
					|| tab1.getText().trim().equals("Progressive Rollers") || tab1.getText().trim().equals("Slate")|| tab1.getText().trim().equals("Spelling and Punctuation")) {
				flag++;
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  Video Quality checks under Eyeball QC section,For imported testplan are visible and is checkable", 1, "EQ",
				flag, 5);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0029, TC_TP_1325, TC_TP_1326", 1);
	}
}
