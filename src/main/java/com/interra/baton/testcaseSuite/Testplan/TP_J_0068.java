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
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0068 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the working of buttons + , - for partial quality analysis.");
		attributeMap.put("JIRA_ID", "BTN-35527");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_J_0068"); 	
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0068(Browser browser) {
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

		// open testplan
		this.objBrowser.objTLM
				.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_J_0068", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		
		Browser.getBrowserInstance().delay(5);
		/** Select Section */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("Color Bar", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		ArrayList<String> value1= new ArrayList<String>();
		value1.add("Check");
		value1.add("Log");
		map.put("Freeze Frames", value1);
		
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Browser.getBrowserInstance().delay(2);
		/** open common setting in TestPlan setting */
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(5);
        /* Click on Selective Analysis */
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis"), 1);
		
		SuiteUtility.accessSuiteUtility().setCheckBox(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Partial Quality Analysis"), 1);
	//	SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 5);
		/** Select hh:mm:ss:ff format from drop down and pass the value */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 6);
		/** Select hh:mm:ss:ff format from drop down and pass the value */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Color Bars");
		//SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
		//SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:ff");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:001");
	//	SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
	//	SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:ff");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:001");
		//TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
		wb = elementparser1.getElementObj();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("plusIcon"))
				WebUtility.accessWebUtility().clickElement(elem);
		}
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextUsingListBox("Selective Analysis", 9);
		/** Select hh:mm:ss:ff format from drop down and pass the value */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Freeze Frames");
		//SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Start Time");
	//	SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("Start Time", "02:20:09:001");
		//SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("End Time");
		//SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("hh:mm:ss:msec");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabelNew("End Time", "10:03:04:001");
		//TestplanNew.accessTestplanNew().clickOnSaveChanges();
		//TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		
//		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
//		ArrayList<String> value = new ArrayList<String>();
//		ArrayList<String> value2 = new ArrayList<String>();
//		value.add("Check");
//		map.put("Freeze Frames", value);
//		
//		value2.add("Check");
//		map.put("Color Bar", value2);
//		Testplan.accessTestplan().selectFeaturesLogAndCheckforMultipleFeatures(map);
//		//Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
//		TestplanNew.accessTestplanNew().clickOnSaveChanges();
//		Browser.getBrowserInstance().delay(2);
//		
//		
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Test Plan Settings");
////		for (WebElement elem : Browser.getBrowserInstance().getDriverInstance().findElements(By.tagName("span"))) {
////			if (elem.getText().trim().equals("Test Plan Settings")) {
////				TLM.accessTLM()
////						.addReport(
////								" [ REPORT | testplanSettingsSection ] : Clicking done on the " + elem.getText().trim()
////										+ " .. ",
////								1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
////				break;
////			}
////		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//		wb = elementparser1.getElementObj();
//		WebElement Tableregion = null;
//		Table objTable = null;
//		List<WebElement> Divlist = ElementParser.accessParser().getListOfElements("div", wb);
//		for (WebElement div : Divlist) {
//			if (div.getAttribute("class") != null && div.getAttribute("class").equals("dijitTitlePaneContentOuter")) {
//				if (div.isDisplayed()) {
//					Tableregion = div;
//					break;
//				}
//			}
//		}
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("table", Tableregion)) {
//			try {
//				objTable = new Table(elem);
//				break;
//			} catch (Exception e) {
//				e.printStackTrace();
//			}
//		}
//		Row = objTable.getRowCount();
//		Col = objTable.getColCountOfRow(Row - 1);
//		for (int row = 0; row < Row; row++) {
//			if (flag == 1) {
//				break;
//			} else if (objTable.getCellInstance(row, 0).getText() != null
//					&& objTable.getCellInstance(row, 0).getText().equals("Selective Analysis")) {
//				flag = 1;
//				List<WebElement> list_1 = new ArrayList<WebElement>();
//				List<WebElement> list2 = new ArrayList<WebElement>();
//				list2 = ElementParser.accessParser().getListOfElements("input", objTable.getCellInstance(row, 2));
//				if (!list2.get(0).isSelected()) {
//					list2.get(0).click();
//				}
//				elementparser1 = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
//				wb = elementparser1.getElementObj();
//				list_1 = new ArrayList<WebElement>();
//				list_1 = ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(row + 1, 1));
//				for (WebElement e : list_1) {
//					if (e.getAttribute("role") != null && e.getAttribute("role").equals("radio")
//							&& e.getAttribute("value").equals("partial-quality-analysis")) {
//						TLM.accessTLM().addReport(
//								" [ REPORT | testplanSettingsSection ] : Clicking done on the partial-quality-analysis.. ",
//								1, "EQ", WebUtility.accessWebUtility().clickElement(e) == 1 ? 1 : 0, 1);
//						break;
//					}
//				}
//				elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
//				wb = elementparser1.getElementObj();
//
//				List<WebElement> list_2 = new ArrayList<WebElement>();
//				list_2 = ElementParser.accessParser().getListOfElements("table", wb);
//				for (WebElement e : list_2) {
//					if (e.getAttribute("role") != null && e.getAttribute("role").equals("listbox")) {
//						e.click();
//						break;
//					}
//				}
//				list_2.clear();
//				elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
//				wb = elementparser1.getElementObj();
//				list_2 = ElementParser.accessParser().getListOfElements("td", wb);
//				for (WebElement elem : list_2) {
//					//System.out.println(elem.getAttribute("aria-label"));
//					if (elem.getText().trim().equals("Color Bars")) {
//						TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Color Bars", 1, "EQ",
//								WebUtility.accessWebUtility().clickElement(elem), 1);
//						break;
//					}
//				}
//			}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
//		wb = elementparser1.getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Start Time", "Edit", "10", "Forward", 1);
//		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Start Time", "DropDown", "sec", "Forward",
//				//1);
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "End Time", "Edit", "20", "Forward", 1);
//		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "End Time", "DropDown", "sec", "Forward",
//			//	1);
		
		
		////////////////ADD 2nd set of values 
		
		//click add button
//		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
//		wb = elementparser1.getElementObj();
//
//		List<WebElement> list_2 = new ArrayList<WebElement>();
//		list_2 = ElementParser.accessParser().getListOfElements("table", wb);
//		for (WebElement e : list_2) {
//			if (e.getAttribute("role") != null && e.getAttribute("role").equals("listbox") && e.getText().contains("Black Bars")) {
//				WebUtility.accessWebUtility().clickElement(e);
//				break;
//			}
//		}
//		list_2.clear();
////		elementparser1 = ElementParser.accessParser().processElementAsForm("ALERT_MENU_POPUP");
//		String xpath = "//div[@dojoattachpoint='selectiveQualityAnalysisInput']//table[@role='listbox']//span[text()='Black Bars']";
////		String xpath = "//span[text()='Selective Analysis']//following::span[@role='option'][9]";
//		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
//		ele.click();
//		Browser.getBrowserInstance().delay(3);
//		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Freeze Frames");
//		wb = elementparser1.getElementObj();
//		list_2 = ElementParser.accessParser().getListOfElements("td", wb);
//		for (WebElement elem : list_2) {
//			//System.out.println(elem.getAttribute("aria-label"));
//			if (elem.getText().trim().equals("Freeze Frames")) {
//				TLM.accessTLM().addReport(" [ REPORT | Testcase ] :Clicked on Freeze Frames", 1, "EQ",
//						WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		
//		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
//		wb = elementparser1.getElementObj();
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Start Time", "Edit", "10", "Forward", 3);
//		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Start Time", "DropDown", "sec", "Forward",4);
//		
//		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "End Time", "Edit", "20", "Forward", 3);
//		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "End Time", "DropDown", "sec", "Forward",4);
		
		
		
		Home.accessHome().ClickOnLogOutDropDown();
		//Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Browser.getBrowserInstance().delay(1);
		
		String screentext = Browser.getBrowserInstance().getDriverInstance().getPageSource().toString();

		if(screentext.contains("Changes have been saved successfully"))
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Changes saved succesfully ",1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : Changes saved succesfully ",1, "EQ", 0, 1);

		
		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
		wb = elementparser1.getElementObj();
		flag = 0;
		for(WebElement elem: ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getAttribute("role")!= null && elem.getAttribute("role").equals("option"))
			{
				if(elem.getText().equals("Color Bars") || elem.getText().equals("Freeze Frames"))
					 flag++;
			}
		}
		
		if(flag == 2)
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verified that 2 values color bars and freeze frames are selected ",1, "EQ", 1, 1);
		else
			TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Values selected couldnt be verified. Flag " + flag,1, "EQ", 0, 1);
		
		
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		
		
		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
		wb = elementparser1.getElementObj();
		try{
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getAttribute("class")!= null && elem.getAttribute("class").contains("minusIcon"))
				WebUtility.accessWebUtility().clickElement(elem);
		}
		}catch(Exception e1)
		{
			System.out.println("Exception " + e1.getMessage() );
		}
		
		
		Home.accessHome().ClickOnLogOutDropDown();
		//Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		elementparser1 = ElementParser.accessParser().processElementAsForm("SELECTIVE_QUALITY_ANALYSIS_INPUT");
		wb = elementparser1.getElementObj();
		flag = 0;
		for(WebElement elem: ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getAttribute("role")!= null && elem.getAttribute("role").equals("option"))
			{
				if(elem.getText().equals("Freeze Frames"))
					flag++;
			}
		}
		
		
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Verified the functionality of - button. ",1, "EQ", flag, 1);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0068 ..... ", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
	}
}