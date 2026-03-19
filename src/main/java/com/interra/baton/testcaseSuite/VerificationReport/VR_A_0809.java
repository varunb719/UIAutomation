package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0809 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	String token = RestApiCaller.accessRestApiCaller().getBatonTokenID("admin", "admin");

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that on new created report template “Item” should be available in Available column");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0809");
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0809(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_08068.", 1);
		/** add report Template. **/
		ReportTemplates.accessReportTemplates().AddReportTemplateUsingRestAPI("New Report Template");
		Browser.getBrowserInstance().delay(5);
		// Open new report Template
		ReportTemplates.accessReportTemplates().openReportTemplate("New Report Template");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		// Navigate to error
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Errors");
		// Validate Item value is dded in new report Template
		List<WebElement> colName = getColumnsVal("Available Columns");
		int count = 0;
		for (WebElement coulmnname : colName) {
			System.out.println(coulmnname.getText());
			if (coulmnname.getText().contains("Item")) {
				count = 1;
			}
		}
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Item value is present in Current Columns", 1, "EQ", count, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0806.", 1);
		RestApiCaller.accessRestApiCaller().deleteGivenReportTemplate("New Report Template", token);
	}

	public List<WebElement> getColumnsVal(String colName) {
		String xPath = "//p[text()='" + colName + "']/parent::div/following-sibling::ul/li/span/p";
		List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
		return elem;

	}
}
