package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0214 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check for the functionality of import button.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0214");
		attributeMap.put("SVN_REVISION","64785");	
	}
	
	public POS_GUI_S0214(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0214 ] : Execution initiated for POS_GUI_S0214 ..... ",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("ABC");
     	
		String ReporttemplatePath = null;
		if (SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")) {
			ReporttemplatePath = "C:\\Baton\\api_server\\var\\backup";
		} else {
			ReporttemplatePath = "/Volumes/batonSites/VerificationManager/backup/";
		}
		SuiteUtility.accessSuiteUtility().deleteFileAndFolder(ReporttemplatePath);
		
		if(ReportTemplates.accessReportTemplates().IsReportTemplateExists("ABC")){
			ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		}
		ReportTemplates.accessReportTemplates().addNewReportTemplate("ABC");
		Browser.getBrowserInstance().delay(5);
		ReportTemplates.accessReportTemplates().ExportReportTemplate("ABC");
		
     	ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		ReportTemplates.accessReportTemplates().ImportReportTemplate("ABC",false);
		ReportTemplates.accessReportTemplates().IsReportTemplateExists("ABC");
	}


   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0214 ..... ",1);
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("ABC");
     	 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}


