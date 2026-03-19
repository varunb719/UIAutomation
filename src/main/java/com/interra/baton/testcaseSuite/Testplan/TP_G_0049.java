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

public class TP_G_0049 {



	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton shows sensitivity level as High when user create a new testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_G_0049");
		attributeMap.put("SVN_REVISION", "77557");
	}

	public TP_G_0049(Browser browser) {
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
				" [ Testcase | executeTestcase ] : Execution initiated for TP_G_0049",
				1);
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();

		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		DescriptionValues.put("Name:", "TestPlanFromScratch0049");
		DescriptionValues.put("Summary:", "Test Plan From Scratch");
		DescriptionValues.put("Description:", "Test Plan Description");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		Arraylist2.add("Elementary Video Formats");
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		
		
		/************* Open TestPlan. *******************/

		/*************
		 * TP_G_0049 Verify that the default setting of "freeze frame sensitivity" is high 
		 * under "Video and image settings" > "freeze and duplicate items" in test plan created from
		 * scratch
		 *******************/
		//Open video and image settings
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Video and Image settings");
		
		Browser.getBrowserInstance().delay(2);
		ElementParser eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		WebElement elem = eleparser.getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("span", elem)) {
			if (ele.getText().trim().equals("Freeze and Duplicate Frames") ) {
				//flag = 1;
				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :The" + ele.getText() + "field clicked. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
				break;
				
			}	
		}
		
		Browser.getBrowserInstance().delay(2);
		flag = 0;
		eleparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS");
		elem = eleparser.getElementObj();
		 
		for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", elem)) {
			if (ele.getAttribute("name")!=null && ele.getAttribute("name").equals("Freeze and Duplicate Frames") && ele.getAttribute("nameofnode")!=null && ele.getAttribute("nameofnode").equals("Sensitivity")) {
				if(ele.getText().contains("High")){
					flag=1;
					break;
				}
				
			}	
		}
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Value of Freeze Frame Sensitivity found as high by default", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM
				.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0049 ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TestPlanFromScratch0049");

	}

	
}
