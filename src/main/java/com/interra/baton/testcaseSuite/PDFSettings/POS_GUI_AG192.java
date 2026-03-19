package com.interra.baton.testcaseSuite.PDFSettings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_AG192 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	TreeMap<String, String[]> map1;
	WebDriver driver = null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "POS_GUI_AG192 : Verify new setting 'Maximum Number of Errors in a Track/Program' under PDF setting does not takes wrong values." + 
									 "POS_GUI_AG193 : Verify new setting 'Maximum Number of Errors in a Track/Program' , user is not able to give empty value.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_AG192,POS_GUI_AG193");
		attributeMap.put("SVN_REVISION", "95026");
	}

	public POS_GUI_AG192(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_AG192,POS_GUI_AG193", 1);
		/**Copy the Report Template***/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Container Errors Report", "Copy Baton Container ReportAG192", "okButton");

		Browser.getBrowserInstance().delay(9);
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Baton Container ReportAG192");

		Browser.getBrowserInstance().delay(3);
		/**Navigate to PDF Settings.***/
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		/**Click on Edit button**/
		Browser.getBrowserInstance().delay(3);
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on EDIT Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		/**Set value as BLANK**/
		WebElement textboxElem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Select maximum number of errors in a track/program");
		if(textboxElem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Textbox to edit maximuim number of errors. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(textboxElem), 1);
			Browser.getBrowserInstance().delay(2);
			textboxElem.clear();
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting maximum number of errors as BLANK.", 1);
		}
		/**Clicking on Save Button***/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().contains("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Save Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
				ElementParser.accessParser().processElementAsForm("TABLIST").getElementObj())) {
			if(null != elem.getAttribute("class") && elem.getAttribute("class").contains("tabLabel") && elem.getText().trim().contains("PDF Options")) {
				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on PDF Options. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
				Browser.getBrowserInstance().delay(3);
				break;
			} 
		}
		/**Click on Edit button**/
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(null != elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").contains("containerNode") && elem.getText().trim().contains("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on EDIT Button. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				Browser.getBrowserInstance().delay(2);
//				break;
//			}
//		}
		Browser.getBrowserInstance().delay(10);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		WebElement defaultText = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Select maximum number of errors in a track/program");
		String ElemText = defaultText.getAttribute("value").trim();
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Maximum number of Errors cannot be set as BLANK. By Default 100 value is set. ", 1, "EQ", ElemText.contains("100")?1:0, 1);
		/**Now setting the value as negative -50****/
		textboxElem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Select maximum number of errors in a track/program");
		if(textboxElem != null) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicking on Textbox to edit maximuim number of errors. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(textboxElem), 1);
			Browser.getBrowserInstance().delay(2);
			textboxElem.clear();
			textboxElem.sendKeys("-50");
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Setting maximum number of errors as Negative value.", 1);
		}
		int tooltip = SuiteUtility.accessSuiteUtility().verifyToolTipText("This value is out of range.");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Correct Tooltip Message appears. ", 1, "EQ", tooltip, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {

		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_AG192. ", 1);
		/***Delete the existing Report Template**/
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy Baton Container ReportAG192");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}

}
