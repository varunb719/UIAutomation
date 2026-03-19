package com.interra.baton.testcaseSuite.VerificationReport;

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

public class VR_A_0778 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that “Report internal errors of Photon as” dropdown in Related settings of Photon Compliance should be available in testplan PDF");
		attributeMap.put("JIRA_ID", "BTN-35966");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0778");
		attributeMap.put("SVN_REVISION","None");
		
	}
	public VR_A_0778 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
			TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_A_0778", 1);
			SuiteUtility.accessSuiteUtility().waitForPageLoading();
		    TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "VR_A_0778");
			DescriptionValues.put("Summary:", "Test Plan From Scratch");
			DescriptionValues.put("Description:", "Test Plan Description");
			WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
			WorkflowstageAndDescription.put("Description", DescriptionValues);
			TreeMap<String, ArrayList<String>> Container = new TreeMap<String, ArrayList<String>>();		
			ArrayList<String> arr2 = new ArrayList<String>();			
			arr2.add("Containerss");		
			Container.put("Containers",arr2);
		    Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, Container, 0);
		    
		    Testplan.accessTestplan().openTestplan("VR_A_0778");
			Testplan.accessTestplan().selectTestplanSection("Container Description");
		    
			TestplanNew.accessTestplanNew().setCheckForFeature("PhotonCompliance");
			TestplanNew.accessTestplanNew().setLogForFeature("PhotonCompliance");
						
			Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			
			String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  
		     
			
			File newPDFFilePath  =  new File(pdfFilePath);
			if (newPDFFilePath.isDirectory()) {
				this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
			} else {
				newPDFFilePath.mkdir();
				this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
			}
			
			RestApiCaller.accessRestApiCaller().getpdfOfTestplan("VR_A_0778",pdfFilePath , null);			
			String pdfPath = pdfFilePath + File.separator + "VR_A_0778.pdf";
			String pdfdata = null;
			try {
				pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
			} catch (IOException e) {
				e.printStackTrace();
			}
			System.out.println(pdfdata.contains("Log: Photon Compliance"));	
			TLM.accessTLM().addReport("[VR_A_0778 ] Validate  Profile is not CAVLC444Intra Value done",	 1, "EQ",(pdfdata.contains("Log: Photon Compliance") && 
					pdfdata.contains("Report internal errors of Photon as severity") && pdfdata.contains("Report as Serious if: Photon Compliance error detected"))
					?1:0 , 1);
			
			
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_A_0778.",1); 
		/**  Delete Task. */
		
		try{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_A_0778", null);
			String PDFFolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT";		
			SuiteUtility.accessSuiteUtility().deleteFileAndFolder(PDFFolderName);
		}catch(Exception e){
			e.printStackTrace();
		}
		
	}
	
}