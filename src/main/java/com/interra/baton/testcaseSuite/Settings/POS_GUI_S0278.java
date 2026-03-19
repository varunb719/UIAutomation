package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;


public class POS_GUI_S0278 {
	
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that 2 New Options “Table of Contents” And “Cover Page” has Been Added in other Section In Imported Previous Version Report Template And these options Should be Enabled. >");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0278");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0278(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0278 ..... ",1);
		/**
		 * Navigate to Planner and further to report template.
		 */
		Navigator.navigateTo("Report Templates");
		ReportTemplates.accessReportTemplates().ImportReportTemplate("ABC", false);
		/**
		 * Open the imported Report Template.
		 */
		ReportTemplates.accessReportTemplates().openReportTemplate("ABC");
		/**
		 * Verify for the two checks.
		 */
		WebElement elem1 = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Show table of contents");
		WebElement elem2 = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Show Report cover page");
		int flag =0;
		int flag2=0;
		if(elem1.getAttribute("aria-checked").equals("true")) {
			flag =1;
		}
		if(elem2.getAttribute("aria-checked").equals("true")) {
			flag2=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Show Table of Contents Show Report Cover Page are added and both Option are Displayed  & Enabled. ",1, "EQ", (flag==1 && flag2==1)?1:0, 1);
	}	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0278 . ", 1);
		/**
		 * Navigate to Planner and further to report template.
		 */
		ArrayList<String> array = new ArrayList<String>();
		array.add("ABC");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}


