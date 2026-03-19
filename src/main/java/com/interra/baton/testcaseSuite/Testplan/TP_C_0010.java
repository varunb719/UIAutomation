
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

public class TP_C_0010 {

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
				"Verify that HEVC video check is displayed in supported format under container on MP4 test plan"
				+ "Verify that MVC video check is displayed in supported format under container on TS test plan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_C_0010, TP_C_0011");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_C_0010(Browser browser) {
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
		this.objBrowser.objTLM.addReport(
				" [ MESS | executeTestcase ] : Execution initiated for TP_C_0010, TP_C_0011", 1);
		int count = 0;
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Supported Formats", 1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", wb)) {
			if ((elem.getAttribute("essencename")!=null && elem.getAttribute("essencename").equals("MVCVideo"))||elem.getAttribute("essencename")!=null && elem.getAttribute("essencename").equals("HEVCVideo")) {
				count++;
				
				this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :"+ elem.getAttribute("id").toString() +" Container format is found", 1,"EQ", 1,1);
				
			}
			if (count == 2) {
				break;
			}
		}
		this.objBrowser.objTLM
		.addReport(" [ MESS | TestCase ] : 	 MVC and HEVC formats are founf and are in enable state", 1,"EQ", count,2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0010,TP_C_0011, v", 1);

	}
}