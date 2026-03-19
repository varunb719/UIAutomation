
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

public class TP_J_0131 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int rows, cols;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that support for 3 tracks is added in Audio Track Layout."
				+ "Verify that checks are properly copiedusing copy checks feature");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0131, TP_J_0132");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_J_0131(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_J_0131 and TP_J_0132 ..... ",1);
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0131_1");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0131_2");
		Browser.getBrowserInstance().delay(2);
		
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0131_1", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");

		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0131] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// step 2 :Click to select override option
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 3
		for (WebElement elem : list1) {
			//System.out.println(elem.getAttribute("aria-label"));
			if (elem.getText().trim().equals("3")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0131] :Channel with " +elem.getText()
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
				break;

			}
		}
		//Click on plus button
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0131] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "2", "Forward", 2);
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		
		System.out.println("Clicking on OK button");
//		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
//			if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")) {
//				WebUtility.accessWebUtility().clickElement(elem);
//				break;
//			}	
//		}

		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		////////////////////////////////////////////////////////////////////////////COMM
		//Copy checks for this test plan 
		
		Testplan.accessTestplan().gotoTestplanPage();
		
		WebElement element = ElementParser.accessParser().processElementAsForm("TESTPLAN_CONFORMANCEBOTTOMPANEL").getElementObj();
		for(WebElement btn : ElementParser.accessParser().getListOfElements("button", element))
			if(btn.getText().equals("Copy Checks"))
				WebUtility.accessWebUtility().clickElement(btn);

		
		//Select first test plan
		
		 popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "TP_J_0131_1", "RadioButton", "ON", "Backward", 1);
		
		for(WebElement btn : ElementParser.accessParser().getListOfElements("input", popup))
			if((btn.getAttribute("value")!= null) && (btn.getAttribute("value").equals("Next")))
				WebUtility.accessWebUtility().clickElement(btn);
		
		
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "TP_J_0131_2", "CheckBox", "ON", "Backward", 1);

		
		Browser.getBrowserInstance().delay(2);
		objBrowser.delay(4);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		//Select Checks to Copy
		try{
		for(WebElement btn : ElementParser.accessParser().getListOfElements("input", popup))
			if((btn.getAttribute("value")!= null) && (btn.getAttribute("value").equals("Select Checks to Copy")))
			{	System.out.println("Clicking on the button with value " +  btn.getAttribute("value"));	
				WebUtility.accessWebUtility().clickElement(btn);
			}
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured. " + e.getMessage()  + e.getStackTrace() ,1);
		}
		
		
		objBrowser.delay(4);
		try{
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
					
		}catch(Exception e1){
		System.out.println("Exception " + e1.getMessage() + e1.getStackTrace());
		}
		objBrowser.delay(2);
		
		try{
		popup= ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Audio Track Layout", "CheckBox", "ON", "Backward", 1);
		}catch(Exception e5)
		{
			System.out.println("Exception: " + e5);
		}
		objBrowser.delay(2);
		
		System.out.println("Selected the actions. Going to click on copy checks");
		
		try{
			Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@value='Copy Checks']")).click();
		}catch(Exception e)
		{
			TLM.accessTLM().addReport("Exception occured while clicking copy checks.",1,"EQ",0,1);			 
		}
		
		objBrowser.delay(2);
		System.out.println("Clicked on the button for copy checks.");
		
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		try{
		for(WebElement btn : ElementParser.accessParser().getListOfElements("input", popup))
			if(btn.getAttribute("value")!=null && btn.getAttribute("value").equals("Go To Test Plans Page"))
			{	WebUtility.accessWebUtility().clickElement(btn);
				break;
			}	
		}catch(Exception e3)
		{
			System.out.println("Exception " + e3.getMessage() + e3.getStackTrace());
		}
		
		
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0131_2", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		
		
		flag = 0;
		 element= ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		
		for(WebElement elem : ElementParser.accessParser().getListOfElements("tr", element))
		{if(elem.getAttribute("nameofnode")!= null && elem.getAttribute("nameofnode").equals("AudioTrackLayout"))
			if(elem.getText().contains("Layout for 3 tracks :"))
			{	flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that checks are succesfully copied to another test plan. ", 1,"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_1281 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0131_2");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0131_1");
	}
}