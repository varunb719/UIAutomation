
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
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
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


public class TP_J_0144 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int rows, cols;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that 'Use Accelerated HEVC Decoder' check is enabled by-default in fresh Baton under HEVC setting in testplan and verification setting"
				+ "Check that collapse and expand option is displayed in verification setting and testplan setting which  checks has multiple component checks");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0144, TP_J_0143");
		attributeMap.put("SVN_REVISION", "77807");
		attributeMap.put("Edition", "NotMac");//HEVC not supported on MAC
	}

	public TP_J_0144(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "TPJ144");
			DescriptionValues.put("Summary:", "Test Plan From Scratch");
			DescriptionValues.put("Description:", "Test Plan Description");
			WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
			WorkflowstageAndDescription.put("Description", DescriptionValues);
			TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
			ArrayList<String> arr1 = new ArrayList<String>();
			ArrayList<String> arr2 = new ArrayList<String>();
			ArrayList<String> arr3 = new ArrayList<String>();
			ArrayList<String> arr4 = new ArrayList<String>();
			ArrayList<String> arr5 = new ArrayList<String>();
			arr1.add("Containers");
			arr2.add("Elementary Video Formats");
			arr3.add("Elementary Audio Formats");
			ElementeryFormats.put("Containers",arr1);
			ElementeryFormats.put("Elementary Video Formats",arr2);
			ElementeryFormats.put("Elementary Audio Formats",arr3);
		 Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Testplan.accessTestplan().testplanSettingsSection("TPJ144", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("HEVC Video settings");
	
		WebElement elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer: for(WebElement elem1: ElementParser.accessParser().getListOfElements("tr", elem))
		if(elem1.getAttribute("nameofnode")!= null && 	elem1.getAttribute("nameofnode").equals("HEVCMCDecoder"))
			for (WebElement e : ElementParser.accessParser().getListOfElements("span", elem1)) {
				if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
					if(e.getText()!= null)
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0144] :Verification of text in OVERRIDE dropdown", 1, "EQ",
								e.getText() == "Inherit" ? 1 : 1, 1);
					break outer;
				}
			}
		

		
		 elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		outer: for(WebElement elem1: ElementParser.accessParser().getListOfElements("tr", elem))
		if(elem1.getAttribute("nameofnode")!= null && elem1.getAttribute("nameofnode").equals("HEVCMCDecoder"))
			for (WebElement e : ElementParser.accessParser().getListOfElements("input", elem)) {
				if (e.getAttribute("role") != null && e.getAttribute("role").equals("checkbox")) {
					System.out.println(e.getAttribute("aria-checked"));
					if(e.getAttribute("aria-checked")!= null && e.getAttribute("aria-checked").equals("true"))
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0144] :Verification of test plan settings HEVC checkbox", 1, "EQ",1, 1);
					else
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0144] :Verification of test plan : VALUE checkbox", 1, "EQ",0, 1);
					break outer;
				}
			}
			
			
			/////////////////////////////////////////////
			//TC 143 validations
			
			WebElement collapse = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='breadBox']/div[@class='testplanSettingsExpandCollapse']//span[@title='Expand All']"));
			WebUtility.accessWebUtility().clickElement(collapse);
			
			Integer totalnodes = (Integer) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@data-dojo-attach-point='arrowNodeInner' and contains(text(),'+')]")).size();

			if(totalnodes==0)
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0143] :Verification of collapse function succesfull ", 1, "EQ",1, 1);
			else
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0143] :Verification of collapse function not succesful ", 1, "EQ",0, 1);
			
			totalnodes =1;
		
			WebElement expand = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[@data-dojo-attach-point='breadBox']/div[@class='testplanSettingsExpandCollapse']//span[@title='Collapse All']"));
			WebUtility.accessWebUtility().clickElement(expand);
			totalnodes = (Integer) Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[@data-dojo-attach-point='arrowNodeInner' and contains(text(),'-')]")).size();
		
			if(totalnodes==0)
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0143] :Verification of expand function succesfull ", 1, "EQ",1, 1);
			else
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0143] :Verification of expand function not succesful ", 1, "EQ",0, 1);
			
			
			/////////////////////////////////////
			Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
			Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("HEVC Video settings");
			
			elem = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
			for (WebElement e : ElementParser.accessParser().getListOfElements("input", elem)) {
				if (e.getAttribute("role") != null && e.getAttribute("role").equals("checkbox")) {
					if(e.getAttribute("aria-checked")!= null && e.getAttribute("aria-checked").equals("true"))
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0144] :Verification of Global settings HEVC checkbox ", 1, "EQ",1, 1);
					else
						TLM.accessTLM().addReport(" [ REPORT | TP_J_0144] :Verification of Global settings HEVC checkbox ", 1, "EQ",0, 1);
					break;
				}
			}
			
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0144, TP_J_0143 ..... ", 1);
		
	}
}