package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0153 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that the pattern applied for  'Analyze Sidecar Captions/Subtitles' is correctly displayed in Test plan PDF");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0153");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_J_0153(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0153 .", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0153");
		Testplan.accessTestplan().openTestplan("TP_J_0153");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Data settings");
		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Browser.getBrowserInstance().delay(5);
		/**Click on Checkbox after text 'Analyze Sidebar Captions/Subtitles' to disable.***/
		WebElement chkbox = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Analyze Sidecar Captions/Subtitles");
		if(!chkbox.isSelected()) {
			TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Checkbox .", 1, "EQ", WebUtility.accessWebUtility().clickElement(chkbox), 1);
			Browser.getBrowserInstance().delay(2);
			
		}
		
		outer: for (WebElement elem : ElementParser.accessParser().getListOfElements("td",
				ElementParser.accessParser().processElementAsForm("MAPPING_TABLE").getElementObj())) {
			if (null != elem.getAttribute("id")
					&& elem.getAttribute("id").contains("AnalyzeSubtitlesWithMedia_Pattern")) {
				for (WebElement ele : ElementParser.accessParser().getListOfDescendantElements(elem)) {
					if (ele.getTagName().contains("input") && ele.getAttribute("name").contains("Pattern")) {
						TLM.accessTLM().addReport("[REPORT | executeTestcase] : Pattern input textbox element found. ",
								1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
						Browser.getBrowserInstance().delay(2);
						ele.sendKeys(".*.stl");
						Browser.getBrowserInstance().delay(2);
						break outer;
					}
				}
			}
		}
		/***Click on Save changes**/
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		String pdfFilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "PDFREPORT" ;  		
		File newPDFFilePath  =  new File(pdfFilePath);
		if (newPDFFilePath.isDirectory()) {
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is already exist.", 1);
		} else {
			newPDFFilePath.mkdir();
			this.objBrowser.objTLM.addReport("[TP :: TestCases] : PDF FILE PATH   is created.", 1);
		}
		RestApiCaller.accessRestApiCaller().getpdfOfTestplan("TP_J_0153",pdfFilePath , null);			
		String pdfPath = pdfFilePath + File.separator + "TP_J_0153.pdf";
		String pdfdata = null;
		try {
			pdfdata = SuiteUtility.accessSuiteUtility().readPdfToJson(pdfPath);
		} catch (IOException e) {
			e.printStackTrace();
		}
		TLM.accessTLM().addReport(  "[TP_Q_0108] Validate pattern  values exist in PDF", 1,  "EQ",
				pdfdata.contains(".*.stl") ? 1 : 0, 1);


		}


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0153 .", 1);
			try {
				RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_J_0153", null);
				String FolderName = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator+ "XMLREPORT";
				SuiteUtility.accessSuiteUtility().deleteFileAndFolder(FolderName);
				
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in clean state- TP_J_0153. ", 1);
		}
	}
}
