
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

public class TP_J_0136 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	private XmlRpcClient AdminBaton;

	WebElement wb = null;
	int rows, cols;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that support for 18 channels is added in Audio Track Layout.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0136");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0136(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// Step 1 :Go to Planner->Test Plans->Global Settings->Verification
		// // Settings->Audio Settings.
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0136");
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("TP_J_0136");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
//		Testplan.accessTestplan().OpenAddAudioTrackLayoutPop_Up(1);
		
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();

		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='OverrideAudioTrackLayout']"));
		js.executeScript("arguments[0].scrollIntoView();", we);

		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Track Layout");
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Browser.getBrowserInstance().delay(5);
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );

		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();

		for (WebElement e : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if (e.getAttribute("role") != null && e.getAttribute("role").equals("option")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0136] :Clicking on dropdown to open the dropdown", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
				break;
			}
		}
		ElementParser DropDown = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
		wb = DropDown.getElementObj();
		List<WebElement> list1 = new ArrayList<WebElement>();
		list1 = ElementParser.accessParser().getListOfElements("td", wb);
		// Click on 14
		for (WebElement elem : list1) {
			System.out.println(elem.getText());
			if (elem.getText().trim().equals("18")) {
				TLM.accessTLM().addReport(
						" [ REPORT | TP_J_0136] :Channel with " + elem.getText()
								+ " tracks found and is clicked",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				flag++;
				break;

			}
		}
		// Click on plus button
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)) {
			System.out.println(elem.getAttribute("class"));
			if (elem.getAttribute("class") != null && elem.getAttribute("class").trim().contains("plusDijitButton")) {
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0136] :Click on plus button", 1, "EQ",
						WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:",
				"DropDown", "8", "Forward", 2);

		Testplan.accessTestplan().ChangeChannelMap("L,R,C,LFE,SL,SR,BL,BR", "L,R,C,BL,BR,LC,RC,LFE");

		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		try {
			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:",
					"DropDown", "6", "Forward", 2);
		} catch (Exception e) {
			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:",
					"DropDown", "6", "Forward", 2);
		}

		Testplan.accessTestplan().ChangeChannelMap("L,R,C,LFE,SL,SR", "L,R,C,SL,SR,LFE");

		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		try {
			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:",
					"DropDown", "4", "Forward", 2);
		} catch (Exception e) {
			WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:",
					"DropDown", "4", "Forward", 2);
		}
		Testplan.accessTestplan().ChangeChannelMap("L,R,C,S", "L,R,SL,SR");
		
		
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)) {
			if (elem.getAttribute("value") != null && elem.getAttribute("value").equals("OK")) {
				elem.click();
				break;
			}
		}
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);

		/** Export Required TestPlan */
		flag = 0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null;
		Vector export = new Vector();
		export.addElement("TP_J_0136");
		try {
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
		} catch (Exception e) {
			e.printStackTrace();
		}

		String Report = TaskReport.toString();
		System.out.println(Report);
		if (Report.contains(
				"[{&quot;count&quot;:18,&quot;tracks&quot;:[{&quot;size&quot;:8,&quot;ig&quot;:false,&quot;doblye&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;L&quot;,&quot;1&quot;:&quot;R&quot;,&quot;2&quot;:&quot;C&quot;,&quot;3&quot;:&quot;BL&quot;,&quot;4&quot;:&quot;BR&quot;,&quot;5&quot;:&quot;LC&quot;,&quot;6&quot;:&quot;RC&quot;,&quot;7&quot;:&quot;LFE&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:6,&quot;ig&quot;:false,&quot;doblye&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;L&quot;,&quot;1&quot;:&quot;R&quot;,&quot;2&quot;:&quot;C&quot;,&quot;3&quot;:&quot;SL&quot;,&quot;4&quot;:&quot;SR&quot;,&quot;5&quot;:&quot;LFE&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:4,&quot;ig&quot;:false,&quot;doblye&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;L&quot;,&quot;1&quot;:&quot;R&quot;,&quot;2&quot;:&quot;SL&quot;,&quot;3&quot;:&quot;SR&quot;},&quot;languages&quot;:[]}]}]")) {
			flag++;
		}
		TLM.accessTLM().addReport(
				" [ REPORT | Testcase ] : Verify that support for 18 tracks is added in Audio Track Layout", 1, "EQ",
				flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0136 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0136");
	}
}