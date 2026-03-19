package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0569 {
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that if the check of show complete Media file path is "
				+ "enabled/disabled then after copy also the same check is enabled/disabled");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0569");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0569 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ REPORT | TestCase ] : Execution initiated for VR_A_0569",1);
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Compact Report");
		/** Make changes on Report Template. **/
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		/**Navigate to PDF Options.***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show complete Media File path");
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable.", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
		} else {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Checkbox is already enabled. ", 1);
		}
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on checkbox to enable ONCE AGAIN.", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
		}
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		/** Copy Report Template. **/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Baton Compact Report", "Copy Baton Compact Report", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Baton Compact Report");
		/** Validate the checkbox. **/
		wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		/**Navigate to PDF Options.***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		int result =0;
		chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Show complete Media File path");
		if(chkbox.isSelected()) {
			result =1;
		}
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : check of show complete Media file path is "
				+ "enabled/disabled then after copy also the same check is enabled/disabled", 1, "EQ",result, 1);
		}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for VR_A_0569.",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy Baton Compact Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}
