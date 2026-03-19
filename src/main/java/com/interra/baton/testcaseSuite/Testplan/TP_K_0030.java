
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

public class TP_K_0030 {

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
		attributeMap.put("SCENARIO", "Verify Eyeball QC section not listed in Image Test Plan");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_K_0030, TP_K_0031");
		attributeMap.put("SVN_REVISION", "76844");
	}

	public TP_K_0030(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_K_0030, TC_TP_1328", 1);

		/******** Open test plan and enable check ***********/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Image Test Plan");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("Image Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");

		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		List<WebElement> list_features = new ArrayList<WebElement>();
		list_features = ElementParser.accessParser().getListOfElements("div", fe);
		flag=0;
		for (WebElement tab1 : list_features) {
			if ( tab1.getText().trim().equals("There are no applicable checks in this section for current Test Plan.")) {
				flag++;
				break;
			}
		}
		
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :  EyeBall QC Checks Are not available for Image Format Test Plans", 1, "EQ",
				flag, 1);
		
		
		Testplan.accessTestplan().selectTestplanSection("Video");
		 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		 fe = featuresparser.getElementObj();
		 list_features.clear();
		 list_features = new ArrayList<WebElement>();
		 list_features = ElementParser.accessParser().getListOfElements("div", fe);
//	
		 flag=0;
		 for (WebElement tab1 : list_features) {
				if ( tab1.getText().trim().equals("There are no applicable checks in this section for current Test Plan.")) {
					flag++;
					break;
				}
			}
			
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  EyeBall QC Checks Are not available for Image Format Test Plans", 1, "EQ",
					flag, 1);
		
		/************************
		TC_TP_1328
		 ************************/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Data Test Plan");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().openTestplan("Data Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Audio");

		 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		 fe = featuresparser.getElementObj();
		 list_features.clear();
		 list_features = ElementParser.accessParser().getListOfElements("div", fe);
		 flag=0;
		 for (WebElement tab1 : list_features) {
				if ( tab1.getText().trim().equals("There are no applicable checks in this section for current Test Plan.")) {
					flag++;
					break;
				}
			}
			
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  EyeBall QC Checks Are not available for Data Format Test Plans", 1, "EQ",
					flag, 1);
					
		 Testplan.accessTestplan().selectTestplanSection("Video");
		 featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		 fe = featuresparser.getElementObj();
		 list_features.clear();
		 list_features = new ArrayList<WebElement>();
		 list_features = ElementParser.accessParser().getListOfElements("div", fe);

		 flag=0;
		 for (WebElement tab1 : list_features) {
				if ( tab1.getText().trim().equals("There are no applicable checks in this section for current Test Plan.")) {
					flag++;
					break;
				}
			}
			
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] :  EyeBall QC Checks Are not available for Data Format Test Plans", 1, "EQ",
					flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_K_0030, TC_TP_1328", 1);
	}
}
