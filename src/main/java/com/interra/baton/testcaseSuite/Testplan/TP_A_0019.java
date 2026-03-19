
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
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.WebDriver.Navigation;

import com.interra.baton.controller.TLM;

import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;

import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;



public class TP_A_0019 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Baton display tooltip for each of the following components: a) Edit b) Export c) Copy d) More options");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0019");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_A_0019(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0019", 1);
		int flag =0;
		
		
		
		String content= null;
		
		TLM.accessTLM().addReport("Navigating to test plan page", 1, "EQ", 1,Navigator.navigateTo("Test Plans"));	
		
		
		TLM.accessTLM().addReport("Navigating to test plan page", 1, "EQ", 1,Navigator.navigateTo("Test Plans"));				
		WebElement element1 = TestplanNew.accessTestplanNew().getTestPlanActionElement("Global Test Plan", "copyimg");
		Browser.getBrowserInstance().delay(2);
		//WebElement element1 = TestplanNew.accessTestplanNew().clickOnSectionAction("Global Test Plan","copyimg");
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(element1);
		Browser.getBrowserInstance().delay(2);
		String tooltip = TestplanNew.accessTestplanNew().getToolTipMessage();		
		if(tooltip.equalsIgnoreCase("Copy this Test Plan"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF TOOLIP FOR COPY", 1, "EQ", flag, 1);
				
		flag=0;
		element1 = TestplanNew.accessTestplanNew().getTestPlanActionElement("Global Test Plan", "editimg");
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(element1);
		Browser.getBrowserInstance().delay(2);
		tooltip = TestplanNew.accessTestplanNew().getToolTipMessage();		
		if(tooltip.equalsIgnoreCase("Edit this Test Plan"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF TOOLIP FOR EDIT", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(2);
		
		flag=0;
		element1 = TestplanNew.accessTestplanNew().getTestPlanActionElement("Global Test Plan", "exportimg");
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(element1);
		Browser.getBrowserInstance().delay(2);
		tooltip = TestplanNew.accessTestplanNew().getToolTipMessage();		
		if(tooltip.equalsIgnoreCase("Export this Test Plan"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF TOOLIP FOR EXPORT", 1, "EQ", flag, 1);
		
		
		flag=0;
		element1 = TestplanNew.accessTestplanNew().getTestPlanActionElement("Global Test Plan", "threeverticaldots");
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().SelectElement_MouseOver(element1);
		Browser.getBrowserInstance().delay(2);
		tooltip = TestplanNew.accessTestplanNew().getToolTipMessage();		
		if(tooltip.equalsIgnoreCase("More Options"))
			flag =1;
		
		TLM.accessTLM().addReport("VERIFICATION OF TOOLIP FOR MOREOPTIONS", 1, "EQ", flag, 1);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().clickElement(CommonUtility.getDisplayedElement("USER_ACCOUNT_IMAGE"));
		Navigator.navigateTo("PLANNER");
		flag=0;
		element1 = TestplanNew.accessTestplanNew().getTestPlanActionElement("Global Test Plan", "threeverticaldots");
		
		// Locate the element using XPath
       

        // 1. JavaScript Click
        JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
        

        js.executeScript("arguments[0].click();", element1);

		TLM.accessTLM().addReport("Clicking on more options...", 1, "EQ",WebUtilityNew.accessWebUtilityNew().clickElement(element1), 1);
		//Browser.getBrowserInstance().delay(2);
		element1 = TestplanOR.getElement("MENU_POPUP");
		content = element1.getText();
		System.out.println(content);
		
		if(content.contains("See Description") || content.contains("Rename") || content.contains("PDF"))
			flag=1;
		
		TLM.accessTLM().addReport("VERIFICATION OF OPTIONS IN MOREOPTIONS", 1, "EQ", flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0019", 1);
		
	}
}
