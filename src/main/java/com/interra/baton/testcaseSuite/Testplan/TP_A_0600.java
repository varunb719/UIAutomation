package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.IOException;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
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

public class TP_A_0600 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton shows severity level correctly in testplan flat view. For Severity=Info");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0600");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_0600(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_0600", 1);
		
		Navigator.navigateTo("PLANNER");	    
		Testplan.accessTestplan().importTestplan("DisableAllLogandCheck_Testplan.xml");
		Testplan.accessTestplan().copyTestPlanUsingAPI("DisableAllLogandCheck_Testplan", "¥«¹«§");
		
		WebUtility.accessWebUtility().refreshBrowser();
		Navigator.navigateTo("PLANNER");	    
		 	Testplan.accessTestplan().openTestplan("¥«¹«§");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Black Frames");
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Report as");
		try{
			SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Info");
		}
		catch(Exception e){
			this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Info is not Present ", 1 ,"EQ",0,1);
			
		}		
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		TLM.accessTLM().addReport("Opening flat view for the test plan", 1, "EQ",1, 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FLAT_VIEW")));
		/* Click on expand All */
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EXPAND_ALL"));
		String bodycontents  = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getText();
		System.out.println(bodycontents);
		int flag = 0;
		if(bodycontents.contains("Black Frames") && !bodycontents.contains("Log Black Frames") && bodycontents.contains("Report as Info")
				&& bodycontents.contains("Black Frames during the video more than 3 Seconds") && bodycontents.contains("Black Frames in Lead-out more than 3 Seconds")
				&& bodycontents.contains("Black Frames in Lead-in more than 3 Seconds")){
			flag=1;		
		}
		TLM.accessTLM().addReport("Duration found in FLAT VIEW.", 1, "EQ", 1, flag);
		String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  
	     		
		File newPDFFilePath  =  new File(pdfFilePath);
		if (newPDFFilePath.isDirectory()) {
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
		} else {
			newPDFFilePath.mkdir();
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
		}
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("¥«¹«§",pdfFilePath , null);			
		String pdfPath = pdfFilePath + File.separator + "¥«¹«§.pdf";
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		String reportText = "Report as";
		int count = pdfdata.split(reportText, -1).length - 1;
// No more checks- Reportt as prints when check restriction available.
		flag = (count == 1) ? 1 : 0;
				
		TLM.accessTLM().addReport(  "[TP_A_0276] Validate Duration Structure values exist in PDF", 1,  "EQ", pdfdata.contains("Black Frames") && !pdfdata.contains("Log Black Frames") && pdfdata.contains("Report as Info")
				&& pdfdata.contains("Black Frames during the video more than 3 Seconds") && pdfdata.contains("Black Frames in Lead-out more than 3 Seconds")
				&& pdfdata.contains("Black Frames in Lead-in more than 3 Seconds") ? 1 : 0, 1);


}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_0600.", 1);
		/** Delete testplan.  */
		try
		{
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("¥«¹«§", null);
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("DisableAllLogandCheck_Testplan", null);
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}
