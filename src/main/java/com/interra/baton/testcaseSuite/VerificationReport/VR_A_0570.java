package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0570 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that if we create a new report template then the check for Show complete media file path is present");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0570");
		attributeMap.put("SVN_REVISION", "72734");
	}

	public VR_A_0570 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() {

		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0570", 1);
		ReportTemplates.accessReportTemplates().addNewReportTemplate("ReportTempR0861");

		ReportTemplates.accessReportTemplates().openReportTemplate("ReportTempR0861");
		WebElement form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		form = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		int flag1 = 0;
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
		if(chkbox != null) {
			flag1 =1;
		}
		TLM.accessTLM().addReport("[ REPORT | Testcase ] : Show Complete Media File Path successfully found inside of both already created and newly created report template .... ",
				1, "EQ", flag1, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS  | cleanState ] : Execution initiated for VR_A_0570", 1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("ReportTempR0861");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
}