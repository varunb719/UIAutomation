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


public class POS_GUI_S0202 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check the functionality of restore templates for default templates.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0202,POS_GUI_S0218,POS_GUI_S0220");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0202(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0202 ] : Execution initiated for POS_GUI_S0202 ..... ",1);
		String[] templatnames1={"Audio Errors Report",
			    "Audio and Container Errors Report", "Baton Compact Report", 
                "Baton Default Report","Container Errors Report","Detailed Report","Editor Report", 
                "Field Technician Report","Flat View Report","Summarized View Report","Video Errors Report",
			    "Video and Container Errors Report"};
		ArrayList<String> array = new ArrayList<String>();
		array.add("ALL");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(array);
		for(String elem :templatnames1 ){
			ReportTemplates.accessReportTemplates().IsReportTemplateExists(elem);
		}
	}		
	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0202 ..... ",1);	
     }
}


