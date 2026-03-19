package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_G_0044 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "<Verify that user is able to create new image format testplan.>, VErify functionality of the button staty on this page.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_G_0044, TP_G_0042");
		attributeMap.put("SVN_REVISION", "71589");
	}

	public TP_G_0044(Browser browser) {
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
		List<String> ImageQualityList = new ArrayList<String>();
		List<String> ImageDescriptionList = new ArrayList<String>();
		ImageQualityList.add("Blockiness");
		ImageQualityList.add("Blurriness");
		ImageQualityList.add("Brightness");
		ImageQualityList.add("Contrast");
		ImageQualityList.add("Black Bars");
		ImageQualityList.add("Black Frames");
		ImageQualityList.add("Freeze Frames");
		ImageQualityList.add("RGB Color Gamut");
		ImageQualityList.add("Video Signal Levels");

		ImageDescriptionList.add("FileSize");
		ImageDescriptionList.add("Frame Count");
		ImageDescriptionList.add("Loop Count");
		ImageDescriptionList.add("Resolution");
		ImageDescriptionList.add("RichMedia");

		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TestPlanFromScratch668");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		Arraylist4.add("Elementary Image Formats");
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 1);
		//TP_G_0042
		
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[text()='Recently Viewed']")).size()>0)
		{
			 flag++;
		}
			
			
		TLM.accessTLM().addReport(" TP_G_0042 | Verification of BAton being on the planner page on clicking on the stay on this page button", 1, "EQ" , flag, 1);
		
		
		Testplan.accessTestplan().openTestplan("TestPlanFromScratch668");
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Image Quality");
		/**************************
		 * Verifying the Values In Image Quality
		 ***********************************/

		ElementParser featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		WebElement fe = featuresparser.getElementObj();
		for (WebElement tab : ElementParser.accessParser().getListOfElements("tr", fe)) {
			if (tab.getAttribute("name") != null && ImageQualityList.contains(tab.getAttribute("name"))) {
				flag++;
			}
			if (flag == 9) {
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : All Quality Checks are there in the Image quality section",
				1, "EQ", flag == 9 ? 1 : 0, 1);
		flag = 0;

		Testplan.accessTestplan().selectTestplanSection("Image Description");

		featuresparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_FEATURES");
		fe = featuresparser.getElementObj();
		for (WebElement tab : ElementParser.accessParser().getListOfElements("tr", fe)) {
			if (tab.getAttribute("name") != null && ImageDescriptionList.contains(tab.getAttribute("name"))) {
				flag++;
			}
			if (flag == 5) {
				break;
			}
		}
		TLM.accessTLM().addReport(
				" [ REPORT | TestCase ] : All Quality Checks are there in the Image Description section", 1, "EQ",
				flag == 5 ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0044 ..... ", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object object = null;
		Vector para = new Vector();
		para.addElement("TestPlanFromScratch668");
		try {
			object = AdminBaton.execute("Planner.TestPlans.remove", para);
			if (object.toString().equals("true")) {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan ......", 1, "EQ",
						1, 1);
			} else {
				this.objBrowser.objTLM.addReport(" [ Report | Testcases ] : removing Global Test Plan......", 1, "EQ",
						0, 1);
			}
		} catch (Exception e) {
			e.printStackTrace();
		}
	}
}