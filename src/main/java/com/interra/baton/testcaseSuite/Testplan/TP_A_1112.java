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
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

 

public class TP_A_1112 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
//	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that ARD_ZDF_HDF 1a and 1b-v1.2 testplan is added in built-in testplans");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1112");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1112(Browser browser) {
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
		verifyForBuiltInTP("ARD_ZDF_HDF 1a and 1b-v1.2");
		Browser.getBrowserInstance().delay(5);
		verifyForBuiltInTP("ARD_ZDF_HDF 2a and 2b-v1.2");
		Browser.getBrowserInstance().delay(5);
		verifyForBuiltInTP("ARD_ZDF_HDF 3a and 3b-v1.2");
	}
	
	public void verifyForBuiltInTP(String tp){
		int flag = 0;
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
//		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", tp);
		
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		
		Testplan.accessTestplan().create_BuiltinTestPlan(tp, WorkflowstageAndDescription,ElementeryFormats, 0);

//		TestplanNew.accessTestplanNew().openTestplan(tp);
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("MXF settings");
		Browser.getBrowserInstance().delay(7);
		WebElement row = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='Compliance']"));
		if(row.getText().contains("ARD_ZDF_HDF v1.2 Compliance") && row.getText().contains("Compliance"))
		{
			flag++;
		}
		
		TLM.accessTLM().addReport("Verification of selection of ARD_ZDF_HDF v1.2 Compilance for testplan " + tp, 1, "EQ", 1, flag);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1112", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ARD_ZDF_HDF 1a and 1b-v1.2");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ARD_ZDF_HDF 2a and 2b-v1.2");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("ARD_ZDF_HDF 3a and 3b-v1.2");
		
	}
}
