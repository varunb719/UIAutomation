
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

public class TP_G_0050 {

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
				"Verify that TIFF and TARGA video is present in Elementary Video formats while creating any testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0050, TP_C_0013, TP_C_0014,TP_C_0015,TP_A_0756");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_G_0050(Browser browser) {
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
				" [ MESS | executeTestcase ] : Execution initiated for TP_G_0050,TP_C_0013, TP_C_0014,TP_C_0015, TP_A_0756", 1);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch1208");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("TARGA Video");
		Arraylist2.add("TIFF Video");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		List<String> Golden = new ArrayList<String>();

		Testplan.accessTestplan().selectTestplanSection("Video Description");
		int count = 0;
		int flag = 0;
		for (WebElement spanObj : ElementParser.accessParser().getListOfElements("tr",
				ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES").getElementObj())) {
			System.out.println(spanObj.getAttribute("name"));
	
			if (spanObj.getAttribute("class") != null
					&& (spanObj.getText().equals("Bitrate") || spanObj.getText().equals("Duration")
							|| spanObj.getText().equals("Frame Rate") || spanObj.getText().equals("Resolution"))) {
				flag++;
			}
		}
		this.objBrowser.objTLM.addReport(
				" [ MESS | TestCase ] : Only 4 Video Description checks namely Resolution ,Frame Rate, Duration and Bitrate should be present",
				1, "EQ", (flag == 4) ? 1 : 0, 1);
		/*******************
		 * TP_C_0013 Verify that TIFF and TARGA video is present in Elementary
		 * Video formats in supported formats while editing any testplan.*
		 *******************/
		flag = 0;
		Testplan.accessTestplan().testplanSettingsSection("Global Test Plan", "Supported Formats", 1);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TestplanSupoortedFormats");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div", wb)) {
			if (flag == 1 && elem.getAttribute("class") != null
					&& elem.getAttribute("class").equals("dijitTitlePaneTitleFocus")
					&& elem.getAttribute("aria-pressed").equals("false")
					&& elem.getText().equals("Elementary Video Formats")) {
				elem.click();
				break;
			}
			if (elem.getAttribute("class") != null && elem.getAttribute("class").equals("dijitTitlePaneTitleFocus")
					&& elem.getAttribute("aria-pressed").equals("true")) {
				flag = 1;
				elem.click();
			}
		}
		count = 0;
		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		wb = elementparser1.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
			if (elem.getText().equals("TARGA Video") || elem.getText().equals("TIFF Video") || elem.getText().equals("Cineon Video")) {
				count++;
				this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :"+ elem.getText()+" Elementary Video format is found", 1,"EQ", 1,1);
				
			}
			if (count == 3) {
				break;
			}
		}
		this.objBrowser.objTLM
		.addReport(" [ MESS | TestCase ] : 	 TIFF,TARGA video, CINEON Video is present in Elementary Video formats in supported formats while editing any testplan", 1,"EQ", count,3);
		
		/*******************
		 * TP_A_756 Verify that a newly created test plan can be searched on the Test Plan page
		 *******************/
		Testplan.accessTestplan().gotoTestplanPage();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("input",
				ElementParser.accessParser().processElementAsForm("BREADCRUM").getElementObj());
		for (WebElement web : list1) {
			if (web.getAttribute("class") != null && web.getAttribute("class").equalsIgnoreCase("searchinput")) {
				web.clear();
				web.click();
				web.sendKeys("TestPlanFromScratch1208");
				web.sendKeys(Keys.ENTER);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		List<String> testPlanName = new ArrayList<String>();
		 elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 wb = elementparser.getElementObj();
		try {
			for (WebElement tab : ElementParser.accessParser().getListOfElements("table", wb)) {
				Table objTable = new Table(tab);
				try {
					for (WebElement ele : objTable.getElementObjListOfCell(0, 1)) {
						System.out.println("The Element in the " + ele.getText());
						testPlanName.add(ele.getText());
					}
				} catch (Exception e) {
				}
			}
		} catch (Exception e) {
		}
		System.out.println("The Test Plan found is " + testPlanName);
		if (testPlanName.contains("TestPlanFromScratch1208")) {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] :  whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection",
					1, "EQ", 1, 1);

		} else {
			this.objBrowser.objTLM.addReport(
					" [ REPORT | Testcase ] : whenever user enter any text in the Search Test Plan text box, then test plans containing those words/letters will be displayed for selection ",
					1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0050,TP_C_0013, TP_C_0014,TP_C_0015, TP_A_0756, v", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1208");

	}
}