package com.interra.baton.testcaseSuite.Settings;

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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0722 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is able to delete Auto QC Report and Eyeball QC report template "
				+ "Verify that user is able to Restore Auto QC Report and Eyeball QC report template ");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0722, POS_GUI_S0726");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0722(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0202 ] : Execution initiated for POS_GUI_S0722, POS_GUI_S0726 ..... ",1);
		String[] templatnames1={"Auto QC Report",
			    "Eyeball QC Report"};
		ArrayList<String> array = new ArrayList<>();
		array.add("Auto QC Report");
		array.add("Eyeball QC Report");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		//Validate the reports have been deleted
		int flag=0;
		for(String names :templatnames1 ){
			if(ReportTemplates.accessReportTemplates().IsReportTemplateExists(names)){
				flag++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0722 ] : Templates Auto QC Report and Eyeball QC Report have been deleted   ",1,"EQ",flag, 0);
		
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
		 flag=0;
			for(String names :templatnames1 ){
				if(ReportTemplates.accessReportTemplates().IsReportTemplateExists(names)){
					
					flag++;
				}
			}
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0722 ] : Templates Auto QC Report and Eyeball QC Report have been restored successfully   ",1,"EQ",flag, 2);
	}		
	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0722, POS_GUI_S0726 ..... ",1);	
     }
}


