package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class POS_GUI_S0200 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that proper error message is displayed if all the checks are disabled and template is saved.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0200");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0200(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0200 ..... ",1);	
		/**
		 * Copy Template	
		 */
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Container Errors Report", "Copy Baton Container Report", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("Copy Baton Container Report");
		/**
		 * Click on Edit Button.
		 */
		
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText().equals("Edit")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Edit Buttton. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		/**
		 * Click on Checkbox element before Reports.
		 */
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reports first time. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Report")), 1);
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Reports second time. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getCheckBoxBeforeText("Report")), 1);
		/**
		 * Click on Save Button.
		 */
//		for(WebElement elem : ElementParser.accessParser().getListOfElements("span", 
//				ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj())) {
//			if(elem.getText().equals("Save")) {
//				TLM.accessTLM().addReport("[REPORT | executeTestcase] : Click on Save Buttton. ", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
//				break;
//			}
//		}
		Browser.getBrowserInstance().delay(1);
		WebUtility.accessWebUtility().selectFormButton(null, "Save");
		/**
		 * Get Toaster message.
		 */
//		Browser.getBrowserInstance().delay(1);
		String message = SuiteUtility.accessSuiteUtility().getToasterMessage();
		int flag=0;
		if(message.contains("Please select an item from the template tree")) {
			flag=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Toast Message appeared. ", 1, "EQ", flag, 1);
	}	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0200 . ",1);
		/**
		 * Delete the copied Report.
		 */
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy Baton Container Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		
     }
}


