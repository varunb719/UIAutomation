package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_C_0017 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that MXF and Quick time video formats are properly dispalyed on Pdf export");
		attributeMap.put("JIRA_ID", "BTN-30869");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_C_0017");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_C_0017(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_C_0017", 1);
		int flag =0;

		int result =0;
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "TP_C_0017_MXF");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("MXF");
		ElementeryFormats.put("Containers", Arraylist1);

		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
				
		TestplanNew.accessTestplanNew().openTestplan("TP_C_0017_MXF");
		TestplanNew.accessTestplanNew().selectTestplanSection("MXF");
		TestplanNew.accessTestplanNew().setCheckForFeature("MXF Version");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().selectTestplanSection("QuickTime Video");
		TestplanNew.accessTestplanNew().setCheckForFeature("AlphaChannel");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  		
		File newPDFFilePath  =  new File(pdfFilePath);
		if (newPDFFilePath.isDirectory()) {
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
		} else {
			newPDFFilePath.mkdir();
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
		}
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_C_0017_MXF",pdfFilePath , null);			
		String pdfPath = pdfFilePath + File.separator + "TP_C_0017_MXF.pdf";
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		String reportText = "Alpha Channel is not Present OR";
		int count = pdfdata.split(reportText, -1).length - 1;
		flag = (count == 1) ? 1 : 0;
		

		reportText = "Report as Serious if: MXF Version is not 1.3";
		count = pdfdata.split(reportText, -1).length - 1;
		int flag2 = (count == 1) ? 1 : 0;
		TLM.accessTLM().addReport(  "[TP_A_0276] Validate MXF and Quick Time video check values exist in PDF", 1,  "EQ",
				pdfdata.contains("Report as Serious if: MXF Version is not 1.3") && 
				pdfdata.contains("Alpha Channel is not Present OR") && flag ==1 && flag2 ==1 ? 1 : 0, 1);
}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_C_0017.",1); 
		try {
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_C_0017_MXF", null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";
	        SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
		}catch(Exception e) {
			
		}
	}
}
