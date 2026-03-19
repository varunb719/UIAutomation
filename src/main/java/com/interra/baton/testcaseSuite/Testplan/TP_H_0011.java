package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_H_0011 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that, \"data format\" check label and setting is updated in testplan pdf");
		attributeMap.put("JIRA_ID", "BTN-33100");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_H_0011");
		attributeMap.put("SVN_REVISION", "None");
	}

	public TP_H_0011(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_H_0011", 1);
		int flag =0;

		Testplan.accessTestplan().copyTestPlanUsingAPI("MP4 Test Plan", "TP_H_0011");
		TestplanNew.accessTestplanNew().openTestplan("TP_H_0011");
		TestplanNew.accessTestplanNew().selectTestplanSection("MP4");
		TestplanNew.accessTestplanNew().setCheckForFeature("DataFormat");
		
		WebElement elem = TestplanNew.accessTestplanNew().getTestPlanCheckFields("format").get(0);
		
		TLM.accessTLM().addReport("Setting format value in field", 1, "EQ", 1, 
				WebUtility.accessWebUtility().setElementText(elem, "mx5n"));
		
		
		TLM.accessTLM().addReport("Expanding dropdown", 1, "EQ",1,
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Data Format"));

		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Present");
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  		
		File newPDFFilePath  =  new File(pdfFilePath);
		if (newPDFFilePath.isDirectory()) {
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
		} else {
			newPDFFilePath.mkdir();
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
		}
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_H_0011",pdfFilePath , null);			
		String pdfPath = pdfFilePath + File.separator + "TP_H_0011.pdf";
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		String reportText = "Present";
		int count = pdfdata.split(reportText, -1).length - 1;
		flag = (count == 1) ? 1 : 0;
		TLM.accessTLM().addReport(  "[TP_A_0276] Validate Duration Structure values exist in PDF", 1,  "EQ",
				pdfdata.contains("Report as Serious if:") && 
				pdfdata.contains("mx5n") && pdfdata.contains("Present") && pdfdata.contains("Data Format") && flag ==1 ? 1 : 0, 1);

				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_H_0011", 1);
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_H_0011", null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
		}catch(Exception e) {
			
		}
	}
}
