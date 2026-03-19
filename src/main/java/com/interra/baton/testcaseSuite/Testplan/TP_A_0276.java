package com.interra.baton.testcaseSuite.Testplan;


import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0276 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that if Avg GOP Length Values are Specified in Test Plan then it Should be Properly Displayed in PDF");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0276");
		attributeMap.put("SVN_REVISION","None");
		
	}
	public TP_A_0276 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_A_0276", 1);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "TP_A_0276");
			DescriptionValues.put("Summary:", "Test Plan From Scratch");
			DescriptionValues.put("Description:", "Test Plan Description");
			WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
			WorkflowstageAndDescription.put("Description", DescriptionValues);
			TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();		
			ArrayList<String> arr2 = new ArrayList<String>();			
			arr2.add("Elementary Video Formats");		
			ElementeryFormats.put("Elementary Video Formats",arr2);
		    Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		    
		    Testplan.accessTestplan().openTestplan("TP_A_0276");
			Testplan.accessTestplan().selectTestplanSection("Video Description");
		    
			TestplanNew.accessTestplanNew().setCheckForFeature("GOP Structure");
			TestplanNew.accessTestplanNew().setLogForFeature("GOP Structure");
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			
			String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  
		     
			
			File newPDFFilePath  =  new File(pdfFilePath);
			if (newPDFFilePath.isDirectory()) {
				this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
			} else {
				newPDFFilePath.mkdir();
				this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
			}
			
			RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_A_0276",pdfFilePath , null);			
			String pdfPath = pdfFilePath + File.separator + "TP_A_0276.pdf";
			String pdfdata = null;
			try {
				pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
			} catch (IOException e) {
				e.printStackTrace();
			}
			
			String[] gopStrings = {
				    "Log: GOP Structure",
				    "Report as Serious if",
				    "Detected GOP structure violates defined GOP structure",
				    "Max GOP Length more than 20 Frames",
				    "Min GOP Length is 0 Frames",
				    "Average GOP Length more than 15 Frames",
				    "GOP Count more than 0",
				    "GOP Length is not Half of video frame rate",
				    "Ignore Error Count",
				    "M and N"
				};
			boolean gopStructurePresent = true;
			for (String s : gopStrings) {
			    if (!pdfdata.contains(s)) {
			        gopStructurePresent = false;
			        break;
			    }
			}
			TLM.accessTLM().addReport(  "[TP_A_0276] Validate GOP Structure values exist in PDF", 1,  "EQ", gopStructurePresent ? 1 : 0,
			        1);
			
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0276.",1); 
		/**  Delete Task. */
		
		try{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_0276", null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";		
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
}