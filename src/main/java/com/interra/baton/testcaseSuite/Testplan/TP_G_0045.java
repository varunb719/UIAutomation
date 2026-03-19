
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

public class TP_G_0045 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that an elementary text format section is present on creating a testplan from scratch.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0045");
		attributeMap.put("SVN_REVISION", "74716");
	}

	public TP_G_0045(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_G_0045", 1);
		Testplan.accessTestplan().gotoTestplanPage();
		// Click on create button
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			System.out.println(Elem.getText());
			if (Elem.getText().equals("Create")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + Elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		// Click on Built In Test Plan
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List = new ArrayList<WebElement>();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement elem : List) {
			if (null != elem.getAttribute("data-dojo-attach-point")
					&& elem.getAttribute("data-dojo-attach-point").equals("scratchButton")) {
				TLM.accessTLM().addReport(
						" [ REPORT | Testcase ] : Clicking done on the " + elem.getText().trim() + " .. ", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		// Select values
		List.clear();
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("ALL", webelementpop);
		for (WebElement elem : List) {
			if (null != elem.getAttribute("value") && elem.getAttribute("value").contains("Next")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
		
		List.clear();
		int flag = 0, i = 0;
		String[] a = {"ANC","SCCSubtitle","Subtitle"};
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		List = ElementParser.accessParser().getListOfElements("tr", webelementpop);
		for (WebElement elem : List) {
			if(null != elem.getAttribute("container") && elem.getAttribute("container").equals("Elementary Text Formats") && elem.getAttribute("name").equals(a[i])){
				i++;
				flag++;
				
			}
			if(flag==3){
				this.objBrowser.objTLM.addReport(" [ MESS | testCase ] : elementary text format section is present on creating a testplan from scratch", 1,"EQ", flag ,3);
				return;
			}
		}
		
		this.objBrowser.objTLM.addReport(" [ MESS | testCase ] : elementary text format section is present on creating a testplan from scratch", 1,"EQ", flag==3?1:0,1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0045", 1);
		
	}
}
