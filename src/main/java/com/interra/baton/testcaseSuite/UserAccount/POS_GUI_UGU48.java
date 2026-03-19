package com.interra.baton.testcaseSuite.UserAccount;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Dashboard;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_UGU48 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if user is logged-in in Baton with different rights than Baton health page and Help is displayed Properly\r\n" + 
				"\r\n" + 
				"Note: Check with all users (Admin, Planner, User, Viewer)");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_UGU48");
		attributeMap.put("SVN_REVISION","");
	}
	
	public POS_GUI_UGU48(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 * Author:Garima
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU48.",	1);
		Browser.getBrowserInstance().delay(2);
		String filepath = "10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1.xml";
		Testplan.accessTestplan().importTestplan(filepath);
		
		/* All User accounts */
		ArrayList<String> UserAccount  = new ArrayList<>();
		UserAccount.add("admin");
		UserAccount.add("planner");
		UserAccount.add("user");
		
		/*  Check for each user */
		for (String user : UserAccount) {
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(user, user, 1);
			TLM.accessTLM().addReport("*********************", 1);
			TLM.accessTLM().addReport(user, 1);
			TLM.accessTLM().addReport("*********************", 1);
			int flag =0;
			String previous = objBrowser.getDriverInstance().getWindowHandle();
			WebElement BatonHealth = SuiteUtility.accessSuiteUtility().getSpanWithtitle("Open Baton Diagnostics");
			TLM.accessTLM().addReport("Opening dashboard or Baton health. ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(BatonHealth), 1);
			objBrowser.delay(1);
			for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
			}
			Browser.getBrowserInstance().getDriverInstance().close();
			Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
			
			
			
//			String previous = objBrowser.getDriverInstance().getWindowHandle();
//			
//			// To get the health summary.
			Dashboard.accessDashBoards().goToBatonHealthPage("Baton Alerts");
			ArrayList<String> list1 = Dashboard.accessDashBoards().gettextfromSystemHealthSummary("System Alerts");	
			for (String str : list1) {
				if (str.contains(
						"Testplan 10gb_turner.wav__7.5_btn20966_audioquality_nielsenwatermark__tc1 is inactive")) {
					flag = 1;
					break;
				}
			}
			if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
			{
				Browser.getBrowserInstance().getDriverInstance().close();
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
			}
			
			TLM.accessTLM().addReport("Baton health page showing the current Information and Status and Alerts should be displayed.  ", 1, "EQ", flag,1);
			previous = Browser.getBrowserInstance().getDriverInstance().getWindowHandle();

			List<WebElement> verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div[text()='Baton Health']"));
			
			WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getDivElement("help"));
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Web Help");
			Browser.getBrowserInstance().delay(3);
			for (String winHandle : Browser.getBrowserInstance().getDriverInstance().getWindowHandles()) {
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(winHandle);
			}
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
			verify = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//area[contains(@href, 'WhatisNew')]"));
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Baton Web help should be open", 1, "EQ",
					verify!=null?1:0, 1);
			
			if(!previous.equals(Browser.getBrowserInstance().getDriverInstance().getWindowHandle()))
			{
				Browser.getBrowserInstance().getDriverInstance().close();
				Browser.getBrowserInstance().getDriverInstance().switchTo().window(previous);
			}
			
			
		
		}
		
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_UGU48.",	1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Alllogandcheckenabledwithrestriction_5.4");
     }
}
