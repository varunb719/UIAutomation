package com.interra.baton.testcaseSuite.Settings;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class POS_GUI_S0725 {

	private int flag = 0;
	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to Import Auto QC Report and Eyeball QC report template ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0725");
		attributeMap.put("SVN_REVISION", "63638");
	}

	public POS_GUI_S0725(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 ** Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0723 ] : Execution initiated for POS_GUI_S0725 ..... ",
				1);
		String ReporttemplatePath = null;

		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ReporttemplatePath);

		flag=0;
		ReportTemplates.accessReportTemplates().ExportReportTemplate("Auto QC Report");
		ArrayList<String> array = new ArrayList<String>();
		array.add("Auto QC Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		
		File directory = new File(ReporttemplatePath);
		String s1= directory.toString();
    	System.out.println("The value of the String is  "+s1);
        File[] listFiles = new File[10];
        for(File fileName : directory.listFiles()) {
            if(fileName.isDirectory()) {
            	listFiles = fileName.listFiles();
            }
        }
            
        String path = listFiles[0].getPath();
          
        this.ImportReportTemplate(path);	
		
		if(ReportTemplates.accessReportTemplates().IsReportTemplateExists("Auto QC Report")){
			flag++;
		}
		// Validate template has been exported
		TLM.accessTLM().addReport(
				" [ Testcase | POS_GUI_S0724 ] :Reports Auto QC and Eyeball QC ahas been exported successfully ", 1,
				"EQ", flag, 1);
	}

	private void ImportReportTemplate(String path) {
		this.objBrowser.objTLM.addReport(" [ API | ImportReportTemplate ] : Inside ImportReportTemplate API............ ",1);
		String FilePath = path;
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Import");
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
		List<WebElement> List1 = ElementParser.accessParser().getListOfElements("input", webelementpop);
		for (WebElement Elem :List1){		
			if(null!=Elem.getAttribute("type")&& Elem.getAttribute("type").equals("file")){
				if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
					FilePath = FilePath.replace("/", "\\");
				}
				else{
					FilePath = FilePath.replace("\\", "/");
				}
				Elem.sendKeys(FilePath);
				Browser.getBrowserInstance().delay(1);
				break;
			}}
		for(WebElement elem : ElementParser.accessParser().getListOfElements("a", webelementpop)){
			if(elem.getText().equals("Import")){
				TLM.accessTLM().addReport(" [ REPORT | ImportReportTemplate ] : Clicking on Import report template button .. ",
						1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
				break;
			}
		}
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0723 ..... ",
				1);
		
		String ReporttemplatePath = null;

		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ReporttemplatePath);
	}
}
