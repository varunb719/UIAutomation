package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.MonitorTaskOR;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.VerificationReportOR;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0808 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify navigation of thumbnails for each video in case of multiple videos for package streams.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0808"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0808 (Browser browser) {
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
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_08068.", 1);
		/** Copy report Template. **/
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Detailed Report", "New Detailed Template", "okButton");
		ReportTemplates.accessReportTemplates().openReportTemplate("New Detailed Template");
		List<String> DefaulCurrentColumns = new ArrayList<String>();
		List<String> Golden = new ArrayList<String>();
		Golden.add("Error");
		Golden.add("Severity");
		Golden.add("Error Type");
		Golden.add("Synopsis");
		Golden.add("Description");
		Golden.add("Duration");
		Golden.add("Start TimeCode");
		Golden.add("End TimeCode");
		Golden.add("EBU Code");
		Golden.add("Item");
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Errors");
		Browser.getBrowserInstance().delay(5);
		List<WebElement> colName = getColumnsVal("Current Columns");
		for(WebElement e : colName) {
			DefaulCurrentColumns.add(e.getText());
		}
		System.out.println(Golden);
		System.out.println(DefaulCurrentColumns);
		if (Golden.equals(DefaulCurrentColumns)) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : All the values are present in Current Columns", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : All the values are present in Current Columns", 1,
					"EQ", 0, 1);
		}
		TreeMap<String, TreeMap<String, ArrayList<String>>> map = new TreeMap<String, TreeMap<String, ArrayList<String>>>();
		TreeMap<String, ArrayList<String>> insidemap = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> List = new ArrayList<String>();
		ArrayList<String> List1 = new ArrayList<String>();
		List.add("End TimeCode");
		List.add("Start TimeCode");		
		insidemap.put("Available Columns",List);		
		map.put("Errors",insidemap);
		ReportTemplates.accessReportTemplates().EditReportTemplate("New Detailed Template", map); 
		Browser.getBrowserInstance().delay(10);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Errors");	
		Browser.getBrowserInstance().delay(5);
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("edit");
		Browser.getBrowserInstance().delay(10);		
		List<WebElement> AvailcolName = getColumnsVal("Available Columns");
		List<String> AvailableColumns = new ArrayList<String>();
		List<String> GoldenAvailableCol = new ArrayList<String>();
		GoldenAvailableCol.add("Start TimeCode");
		GoldenAvailableCol.add("End TimeCode");
		for(WebElement e : AvailcolName) {
			AvailableColumns.add(e.getText());
		}
		if (GoldenAvailableCol.equals(AvailableColumns)) {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : All the values are present in Available Columns", 1,
					"EQ", 1, 1);
		} else {
			TLM.accessTLM().addReport(
					" [ REPORT | Testcase ] : All the values are present in Available Columns", 1,
					"EQ", 0, 1);
		}
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0806.",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("New Detailed Template");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
	}
	
	
	/***
	 * This function is used for check column text available in Monitor Page 
	 *  @param class  : contains class variable 
	 * Author:Garima
	 */
	public List<WebElement> getColumnsVal(String colName) {
		String xPath = "//p[text()='"+colName+"']/parent::div/following-sibling::ul/li/span/p";
		List<WebElement> elem = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xPath));
		return elem;
		
	}
}
