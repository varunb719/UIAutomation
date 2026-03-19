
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

public class TP_J_0130 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	int rows, cols;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that support for 3 tracks is added in Audio Track Layout.-for ignored program");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0130");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_J_0130(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		// Step 1 :Go to Planner->Test Plans->Global Settings->Verification
		// Settings->Audio Settings.
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Global Test Plan", "TP_J_0130");
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0130", "Settings", 1);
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
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Clicking on dropdown to open the dropdown", 1, "EQ",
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
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Channel with " + elem.getText()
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
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Click on plus button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Define new logical track with:", "DropDown", "1", "Forward", 2);
		
		Browser.getBrowserInstance().delay(5);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "Track of 1 channels:", "CheckBox", "ON", "Forward", 1);
		Browser.getBrowserInstance().delay(5);
		
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(popup, "OR", "DropDown", "2", "Forward", 1);
		
		Browser.getBrowserInstance().delay(5);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("-- Custom --");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("2");

		Browser.getBrowserInstance().delay(5);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();	
		for(WebElement elem : ElementParser.accessParser().getListOfElements("div", popup)){
			if(elem.getAttribute("class")!=null && elem.getAttribute("class").equals("btnChannelMap") && elem.getText().equals("L,R")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_1234] :Click on channel map" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup("Edit channel map");	
		//Ch1,Ch2
		for(WebElement elem : ElementParser.accessParser().getListOfElements("input", popup)){
			if(elem.getAttribute("type")!=null && elem.getAttribute("type").equals("radio") && elem.getAttribute("value").equals("Lt,Rt")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0130] :Click on radio button"+ elem.getAttribute("value")  , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		//Click on change button
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", popup)){
			if(elem.getText().equalsIgnoreCase("change")){
				TLM.accessTLM().addReport(" [ REPORT | TP_J_0130] :Click on change button" , 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				break;
			}
		}
		Browser.getBrowserInstance().delay(5);
		popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("input",popup)) {
			if (elem.getAttribute("value")!=null && elem.getAttribute("value").equals("OK")) {
				elem.click();
				break;
			}	
		}
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(3);
		
		/** Export Required TestPlan */
		flag=0;
		AdminBaton = SuiteUtility.accessSuiteUtility().GetBatonObject("admin", "admin");
		Object TaskReport = null ;
		Vector export = new Vector();
		export.addElement("TP_J_0130");
		try{
			TaskReport = AdminBaton.execute("Planner.TestPlans.xmlExport", export);
			}catch(Exception e){
				e.printStackTrace();
				}
		
		String Report = TaskReport.toString();
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Report : " + Report, 1);
//		if(Report.contains("[{&quot;count&quot;:3,&quot;tracks&quot;:[{&quot;size&quot;:2,&quot;ig&quot;:false,&quot;doblye&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;Ch1&quot;,&quot;1&quot;:&quot;Ch2&quot;},&quot;languages&quot;:[]},{&quot;size&quot;:1,&quot;ig&quot;:false,&quot;doblye&quot;:true,&quot;languages&quot;:")){
//			restriction="[{&quot;count&quot;:3,&quot;tracks&quot;:[{&quot;size&quot;:1,&quot;ig&quot;:true,&quot;doblye&quot;:false,&quot;languages&quot;:[]},{&quot;size&quot;:2,&quot;ig&quot;:false,&quot;doblye&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;Lt&quot;,&quot;1&quot;:&quot;Rt&quot;},&quot;languages&quot;:[]}]}]
		if(Report.contains("restriction=\"[{&quot;count&quot;:3,&quot;tracks&quot;:[{&quot;size&quot;:1,&quot;ig&quot;:true,&quot;doblye&quot;:false,&quot;languages&quot;:[]},{&quot;size&quot;:2,&quot;ig&quot;:false,&quot;doblye&quot;:false,&quot;channels&quot;:{&quot;0&quot;:&quot;Lt&quot;,&quot;1&quot;:&quot;Rt&quot;},&quot;languages&quot;:[]}]}]")){
			flag++;
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verify that support for 3 tracks is added in Audio Track Layout.-DolbyE track.", 1,"EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0130 ..... ", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0130");
	}
}