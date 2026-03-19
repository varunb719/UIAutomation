package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.HashMap;
import java.util.List;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_B_0019 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check On adding New Report Templates ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_B_0019");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_B_0019(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for VR_B_0019", 1);

		/** open Audio Errors Report */
		ReportTemplates.accessReportTemplates().openReportTemplateUsingXpath("Audio Errors Report");
		/** go to PDF options */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
		Browser.getBrowserInstance().delay(2);
		/** Click on edit button **/
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");
		/** Validate 'Detailed Statistical data' is enabled by default **/
		WebElement enablecheckbox = SuiteUtility.accessSuiteUtility()
				.getInputElementAfterText("Detailed Statistical data");
		TLM.accessTLM().addReport(
				" [ REPORT | VR_B_0014 ] : 'Detailed Statistical data' option is available with checkbox and by default it is enabled.}",
				1, "EQ", enablecheckbox.isEnabled() ? 1 : 0, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/

	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for VR_B_0019 ..... ", 1);
	}
}
