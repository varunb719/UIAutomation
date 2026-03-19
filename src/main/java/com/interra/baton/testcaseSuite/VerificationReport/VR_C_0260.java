package com.interra.baton.testcaseSuite.VerificationReport;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_C_0260 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify log for \"Shot Transition\" is visible in testplan pdf");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_C_0260");
		attributeMap.put("SVN_REVISION","");	
	}
	public VR_C_0260 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for VR_C_0260", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan","VR_C_0260");
		TestplanNew.accessTestplanNew().openTestplan("VR_C_0260");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");		
		TestplanNew.accessTestplanNew().setLogForFeature("Shot Transition");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		String folderPath = Browser.getBrowserInstance().getDownloadFolderPath();
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("VR_C_0260", folderPath, null);
		String pdfPath = folderPath + File.separator + "VR_C_0260.pdf";
		File f = new File(pdfPath);
		int flag = 0;
		if(f.exists())
			flag ++;			
		TLM.accessTLM().addReport(" [ REPORT | Testcase ] :PDF File exist in Folder", 1, "EQ", 1, flag);	
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		
		TLM.accessTLM().addReport("[VR_A_0770 ] Validate  Shot Transition exist in PDF ",	 1, "EQ",	( pdfdata.contains("Shot Transition") && 
				pdfdata.contains("Log: Shot Transition") ) ?1:0 , 1		);
		
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(folderPath);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for VR_C_0260.",1);	
		try{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("VR_C_0260", null);
		}catch(Exception e){
			e.printStackTrace();
		}
		
	
	}
}