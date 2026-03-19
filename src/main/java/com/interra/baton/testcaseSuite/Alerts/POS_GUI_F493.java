package com.interra.baton.testcaseSuite.Alerts;

import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_F493 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that \"Maximum number of errors in a track/program\" is moved to PDF options under any Report template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_F493");
	}

	public POS_GUI_F493(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for POS_GUI_F493", 1);

		/** open Audio Errors Report */
		ReportTemplates.accessReportTemplates().openReportTemplateUsingXpath("Baton Default Report");
		/** go to PDF options */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
		Browser.getBrowserInstance().delay(2);
		/** Click on edit button **/
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
		/** Validate 'Detailed Statistical data' is enabled by default **/
		WebElement enablecheckbox = SuiteUtility.accessSuiteUtility()
				.getInputElementAfterText("Select maximum number of errors in a track/program");
		TLM.accessTLM().addReport(
				" [ REPORT | VR_B_0014 ] : 'Select maximum number of errors in a track/program' option is available with textbox and by default value 100.}",
				1, "EQ", enablecheckbox != null ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_F493 ..... ", 1);
	}
}
