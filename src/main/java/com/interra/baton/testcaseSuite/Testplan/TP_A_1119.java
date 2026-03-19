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
import org.openqa.selenium.JavascriptExecutor;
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

 

public class TP_A_1119 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Cross Browser: To verify that user is able to access the functionallity of “Detect dialects” on all browser.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1119");
		attributeMap.put("SVN_REVISION", "79402");
	}

	public TP_A_1119(Browser browser) {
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
		int flag =0;
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("AudioLanguage");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		
		//check all these elements
		Browser.getBrowserInstance().delay(3);
		WebElement el =TestplanNew.accessTestplanNew().getRestrictionElementByName("DetectDialect");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("English");
		el =SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Languages from Track/Program Layout");
		SuiteUtility.accessSuiteUtility().setCheckBox(el, 1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		
		TLM.accessTLM().addReport(" SET CHECKBOX FOR THE VALUE LANGUAGES FROM TRACK/PROG LAYOUT AND CHECKED DETECT DIALECT IN RELATED SETTINGS. ", 1);
		
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Audio settings");
		
		JavascriptExecutor js = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
		
		WebElement we = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//tr[@nameofnode='OverrideAudioTrackLayout']"));
		
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Audio Track Layout");
		//SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Add Audio Track Layout");
		WebUtility.accessWebUtility().selectFormButton(null, "Add Audio Track Layout" );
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
		el = SuiteUtility.accessSuiteUtility().getBatonPopup("Specify languages");		
	
		if(el.findElements(By.xpath(".//span[text()='Spanish_LA']")).size()>0)
				flag++;
		
		TLM.accessTLM().addReport("VALIDATION OF Spanish_LA COMING UP AS A SUB OPTION FOR SPANISH", 1, "EQ", flag,1);
		flag = 0;
		if(el.findElements(By.xpath(".//span[text()='Spanish_Castilian']")).size()>0)
			flag++;
	
		TLM.accessTLM().addReport("VALIDATION OF Spanish_Castilian COMING UP AS A SUB OPTION FOR SPANISH", 1, "EQ", flag,1);
	
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1119", 1);
		
	}
}
