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

import org.apache.poi.hssf.record.common.FeatFormulaErr2;
import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_G_0057 {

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
				"Verify  user should be able to create Elementry Video testplan , if user have selected Audio Quality Level while creating testplan."
						+ "Verify that progressive option is shown in field order check, if user create a new testplan. ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0057");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_G_0057(Browser browser) {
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

		this.objBrowser.objTLM.addReport(
				" [ Testcase | executeTestcase ] : Execution initiated for TP_G_0057, TP_J_0962, TP_J_0929",
				1);
		
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TestPlanFromScratch1302", null);
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();

		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
		// After discussed with PP and Luna, this code is removing as if workflow stage is given then no need to give audio quality level and audio quality level
		WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
		WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
		DescriptionValues.put("Name:", "TestPlanFromScratch1302");
		DescriptionValues.put("Summary:", "Test Plan From Scratch");
		DescriptionValues.put("Description:", "Test Plan Description");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		/************* Open TestPlan. *******************/

		/*************
		 * TP_J_0962----- Verify that progressive option is shown in field
		 * order check, if user create a new testplan.
		 * 
		 *******************/

		Testplan.accessTestplan().openTestplan("TestPlanFromScratch1302");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");

		Testplan.accessTestplan().ClickOnTestPlanCheck("Field Order");
		Testplan.accessTestplan().OpenRelatedSettings();
		flag = 0;
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
		WebElement elem = eleparser.getElementObj();

		List<WebElement> list = new ArrayList<WebElement>();
		list = ElementParser.accessParser().getListOfElements("td", elem);
		outer: for (WebElement e : list) {
			if (e.getAttribute("itemname") != null && e.getAttribute("itemname").equals("Field Order")) {
				for (WebElement desc : ElementParser.accessParser().getListOfDescendantElements(e)) {
					if (desc.getAttribute("role") != null && desc.getAttribute("role").equals("option")) {
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0962] :Clicking on dropdown to open the dropdown",
								1, "EQ", WebUtility.accessWebUtility().clickElement(desc) == 1 ? 1 : 0, 1);
						break outer;
					}
				}
			}
		}
		flag = 0;
		 ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		list.clear();
		list = ElementParser.accessParser().getListOfElements("td", DropDown.getElementObj());
		for (WebElement elem1 : list) {
			if (elem1.getText().trim().equals("Progressive")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0962] :Click to select " + elem1.getText() + "option", 1,
						"EQ", WebUtility.accessWebUtility().clickElement(elem1) == 1 ? 1 : 0, 1);
				flag++;
				break;
			}
		}

		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] :Verify that progressive option is shown in field order check, if user create a new testplan. ",
				1, "EQ", flag, 1);
//commenting in 7.5 as per sync with testlink for TP_A_0559 
//		/**
//		 * TP_J_0929------- Verify that on creating a new test plan new
//		 * components "blotches" and "slice interchange" get added under
//		 * dropout.
//		 **/
//
//		/**************************
//		 * Change Required checks
//		 ***********************************/
//		flag=0;
//		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
//		ArrayList<String> value = new ArrayList<String>();
//		value.add("Check");
//		map.put("Dropout", value);
//		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
//
//		flag = 0;
//		Browser.getBrowserInstance().delay(2);
//		ElementParser tabparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		WebElement tablist = tabparser.getElementObj();
//		for (WebElement elem1 : ElementParser.accessParser().getListOfElements("span", tablist)) {
//			try {
//				System.out.println(elem1.getText());
//				if (elem1.getText() != null && elem1.getText().equals("Configure Dropout Types")) {
//					elem1.click();
//					TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the Configure button tab", 1, "EQ", 1,
//							1);
//					break;
//				}
//
//			} catch (Exception e) {
//			}
//		}
//
//		Browser.getBrowserInstance().delay(2);
//		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		elem = eleparser.getElementObj();
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
//			System.out.println(ele.getAttribute("dropouttype"));
//			System.out.println(ele.isDisplayed());
//			if (ele.getAttribute("parentdropouttype") != null
//					&& ele.getAttribute("parentdropouttype").equals("Analog Ingest") && ele.isDisplayed()) {
//				ele.click();
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the Analog Ingest", 1, "EQ", 1, 1);
//				break;
//
//			}
//		}
//		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		elem = eleparser.getElementObj();
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("input", elem)) {
//			if (ele.getAttribute("data-dropouttype") != null
//					&& ele.getAttribute("data-dropouttype").equals("Blotches") && !ele.isSelected()) {
//				flag++;
//				TLM.accessTLM().addReport(" [ REPORT | TP_J_1095 ] : Blotches found", 1, "EQ", 1, 1);
//				break;
//			}
//		}
//
//		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		elem = eleparser.getElementObj();
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
//			System.out.println(ele.getAttribute("dropouttype"));
//			System.out.println(ele.isDisplayed());
//			if (ele.getAttribute("parentdropouttype") != null && ele.getAttribute("parentdropouttype").equals("Editing")
//					&& ele.isDisplayed()) {
//				ele.click();
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Click on the Editing", 1, "EQ", 1, 1);
//				break;
//
//			}
//		}
//
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("div", elem)) {
//			System.out.println(ele.getAttribute("dropouttype"));
//			if (ele.getAttribute("dropouttype") != null && ele.getAttribute("dropouttype").equals("LineErrors")) {
//				ele.click();
//				TLM.accessTLM().addReport(" [ REPORT | TP_J_1095 ] : Clicked On LineErrors", 1, "EQ", 1, 1);
//				break;
//			}
//		}
//		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_RESTRICTION_TAB");
//		elem = eleparser.getElementObj();
//		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
//			System.out.println(ele.getText());
//			if (ele.getText() != null && ele.getText().equals("Slice Interchange")) {
//				flag++;
//				TLM.accessTLM().addReport(" [ REPORT | TP_J_1095 ] : Slice Interchange found", 1, "EQ", 1, 1);
//				break;
//			}
//		}
//
//		TLM.accessTLM().addReport(
//				" [ REPORT | TP_J_1095 ] : new component Blotches and Slice Interchange has been added",
//				1, "EQ", flag == 2 ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0057, TP_J_0634 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch1302");

		/** Delete Task. */
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		try {
			AdminBaton.execute("Tasks.deleteAllTasks", new Vector());
		} catch (Exception e) {
			e.printStackTrace();
		}

	}
}