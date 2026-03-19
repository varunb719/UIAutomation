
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

public class TP_I_0032 {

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
				"Verify that in an Imported  Test Plan from some previous version of Baton, below  options should be therein the Video Description >  “Active Format” Check ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_I_0032");
		attributeMap.put("SVN_REVISION", "76983");
	}

	public TP_I_0032(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_I_0032", 1);

		List<String> Golden = new ArrayList<String>();
		Golden.add("Reserved");
		Golden.add("[0000]");
		Golden.add("[0010]");
		Golden.add("[0011]");
		Golden.add("[0100]");
		Golden.add("[1000]");
		Golden.add("[1001]");
		Golden.add("[1010]");
		Golden.add("[1011]");
		Golden.add("[1101]");
		Golden.add("[1110]");
		Golden.add("[1111]");

		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Browser.getBrowserInstance().delay(5);

		Testplan.accessTestplan().openTestplan("Video Test Plan");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();			
		value.add("Check");
		map.put("Active Format", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		Browser.getBrowserInstance().delay(3);

		List<String> ActiveFormatValues = new ArrayList<String>();
		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement wb = tabparser.getElementObj();

		List<WebElement> list_2 = new ArrayList<WebElement>();
		list_2 = ElementParser.accessParser().getListOfElements("option", wb);
		for (WebElement e : list_2) {
			ActiveFormatValues.add(e.getText());

		}

		if (Golden.equals(ActiveFormatValues)) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : All the values are there in Active Format Check >> Video Description", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : All the values are there in Active Format Check >> Video Description", 1,
					"EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0032", 1);

	}
}