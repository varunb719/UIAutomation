package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1192 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that only the selected criteria are displayed in the testplan PDF");
		attributeMap.put("JIRA_ID", "BTN-52458");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1192");
		
	}

	public TP_A_1192(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_1192 ", 1);		
		ArrayList <String> tpList = new ArrayList<>();
		String filepath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump/TestPlan/TestPlan_A1192.xml";
		tpList.add(filepath);
		RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
		Testplan.accessTestplan().selectTestplanAction("TestPlan_A1192","PDF");
		Browser.getBrowserInstance().delay(15);
		String path = Browser.getBrowserInstance().getDownloadFolderPath();
		HashMap<String, String>  dataMap = SuiteUtility.accessSuiteUtility().readPdfToMap(path+File.separator+"TestPlan_A1192.pdf");
		String pdfData = dataMap.get("text");
		String [] pdfDataArr = pdfData.split("Section Criteria");
		String [] pdfDataList = pdfDataArr[1].split("Features Criteria");
		String dataCriteria = pdfDataList[0].replaceAll("[\\n\\r\\t]+", " ");

		System.out.println(dataCriteria);
		String compareArr = " Name Criteria saurabh Use Section Video Description if: Container is in MXF AND Resolution is in 1920x1080";
		TLM.accessTLM().addReport(" [REPORT | TP Criteria] : Criteria should be deleted successfully without error.....", 1, "EQ", dataCriteria.trim().equals(compareArr) ? 1 : 0, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Clean State initiated for TP_A_1192.", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("CopiedAllFormatTestPlan", null);
	}

}
