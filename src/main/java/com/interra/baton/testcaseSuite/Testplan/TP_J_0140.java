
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
import org.junit.runners.Suite;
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

public class TP_J_0140 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int rows, cols;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify new LID language shown in Audio Track Layout and Audio Track Layout");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0140");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_J_0140(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		
		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='OverrideAudioTrackLayout']"));
		js.executeScript("arguments[0].scrollIntoView();", we);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Track Layout");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
//		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);

		
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0140] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		// step 2 :Click to select override option
		Browser.getBrowserInstance().delay(2);
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);

		for (WebElement elem : list1) {
			
			if (elem.getText()!= null && elem.getText().trim().equals("8")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0140] :Channel with " + elem.getText()
						+ " tracks found and is clicked", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		//Click on plus button
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").trim().contains("plusDijitButton")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0140] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "8", "Forward", 2);

		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for (WebElement elem : ElementParser.accessParser().getListOfElements("div",popup)) {
			if (elem.getAttribute("class")!=null && elem.getAttribute("class").contains("languageLayout")) {
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}	
		}
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");
		
		
		
		String content= null;
		if(popup.getText()!= null)
		{	content =popup.getText();
			System.out.println(content);
		if(content.contains("Italian") && content.contains("Swedish") && content.contains("Portuguese") && content.contains("Arabic"))
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 3 Languages verified in the audio track layout", 1,"EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 3 Languages verified in the audio track layout", 1,"EQ", 0, 1);
		}else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : 3 Languages verified in the audio track layout", 1,"EQ", 0, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0140 ..... ", 1);
		
	}
}