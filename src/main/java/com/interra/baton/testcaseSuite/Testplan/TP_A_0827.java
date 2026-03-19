
package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Date;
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

public class TP_A_0827 {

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
		attributeMap.put("SCENARIO",
				"Verify that if any changes has been Done by Planner then it should be displayed properly");
		attributeMap.put("JIRA_ID", "none");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0827");
		attributeMap.put("SVN_REVISION", "79725");
	     attributeMap.put("Edition", "NotStandard");

	}

	public TP_A_0827(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0827",
				1);

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
		/******** Create NEw Test Plan ***********/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1354");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		Arraylist1.add("Containers");
		ElementeryFormats.put("Containers", Arraylist1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);

		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		map.put("Halfline Blanking", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		ElementParser sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_BOTTOM_BUTTON");
		WebElement sec = sectionparser.getElementObj();
		List<WebElement> List2 = ElementParser.accessParser().getListOfElements("input", sec);
		for (WebElement elem : List2) {
			try {
				if (elem.getAttribute("value").equalsIgnoreCase("Save Changes")) {
					elem.click();
					break;
				}
			} catch (Exception e) {
			}
		}
		Testplan.accessTestplan().testplanSettingsSection("TestPlanFromScratch1354", "Description", 1);
		flag = 0;
		String s = null;
		sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE");
		sec = sectionparser.getElementObj();
		for (WebElement elm1 : ElementParser.accessParser().getListOfElements("td", sec)) {
			if (elm1.getText().equals("Last updated")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] :Label Last Updated found", 1, "EQ", 1, 1);
				flag++;
				continue;
			}
			if (flag == 1) {
				s = elm1.getText();
				break;
			}
		}
		SimpleDateFormat simpleDateFormat = new SimpleDateFormat("dd MMM yy, HH:mm:ss");
		try {
			Date date = simpleDateFormat.parse(s);

			System.out.println("date : " + simpleDateFormat.format(date));
			this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : The last modified time is displayed ", 1, "EQ", 1,
					1);
		} catch (ParseException ex) {
			this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] : The date and time is displayed  ", 1, "EQ", 0, 1);
		}
		flag = 0;

		for (WebElement elm1 : ElementParser.accessParser().getListOfElements("td", sec)) {
			if (elm1.getText().equals("Last updated by")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] :Label Last Updated By found", 1, "EQ", 1, 1);
				flag++;
			}
			if (flag == 1 && elm1.getText().equals("Test Plan Manager")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] : Label Test Plan Manager found", 1, "EQ", 1, 1);
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] :Last Updated By Test Plan Manager label found", 1, "EQ", flag,
				2);

		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		Testplan.accessTestplan().testplanSettingsSection("TestPlanFromScratch1354", "Description", 1);
		flag = 0;
		s = null;
		sectionparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_SECTION_DESCRIPTION_NORMALTABLE");
		sec = sectionparser.getElementObj();
		for (WebElement elm1 : ElementParser.accessParser().getListOfElements("td", sec)) {
			if (elm1.getText().equals("Last updated")) {
				TLM.accessTLM().addReport(" [ MESS | Testcase ] :Label Last Updated found", 1, "EQ", 1, 1);
				flag++;
				continue;
			}
			if (flag == 1) {
				s = elm1.getText();
				break;
			}
		}
		simpleDateFormat = new SimpleDateFormat("dd MMM yy, HH:mm:ss");
		try {
			Date date = simpleDateFormat.parse(s);

			System.out.println("date : " + simpleDateFormat.format(date));
			this.objBrowser.objTLM.addReport(
					" [ MESS | TestCase ] : The last modified time is displayed after logging in through admin ", 1,
					"EQ", 1, 1);
		} catch (ParseException ex) {
			this.objBrowser.objTLM.addReport(
					" [ MESS | TestCase ] : The date and time is displayed after logging in through admin  ", 1, "EQ",
					0, 1);
		}
		flag = 0;

		for (WebElement elm1 : ElementParser.accessParser().getListOfElements("td", sec)) {
			if (elm1.getText().equals("Last updated by")) {
				TLM.accessTLM().addReport(
						" [ MESS | Testcase ] :Label Last Updated By found after logging in through admin", 1, "EQ", 1,
						1);
				flag++;
			}
			if (flag == 1 && elm1.getText().equals("Test Plan Manager")) {
				TLM.accessTLM().addReport(
						" [ MESS | Testcase ] : Label Test Plan Manager found after logging in through admin ", 1, "EQ",
						1, 1);
				flag++;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ MESS | Testcase ] :Last Updated By Test Plan Manager label found", 1, "EQ", flag,
				2);

	

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0827", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1354");
	}
}
