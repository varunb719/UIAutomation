package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0251 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that When a Same Version Report Template is Imported then Compact Report Summary Node Should be Available in the Template>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0251");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0251(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0251 ] : Execution initiated for POS_GUI_S0251 ..... ",1);
		ReportTemplates.accessReportTemplates().ExportReportTemplate("Detailed Report");
		ArrayList<String> array = new ArrayList<String>();
		array.add("Detailed Report");
     	ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		ReportTemplates.accessReportTemplates().ImportReportTemplate("Detailed Report",false);
		ReportTemplates.accessReportTemplates().IsReportTemplateExists("Detailed Report");
		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		List<WebElement> list= ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj());	
		for(WebElement e: list){
				if(e.getAttribute("value").equals("Compact Report Summary") && e.getAttribute("aria-checked").equals("true")){
					flag+=1;
					TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0251 ] : Compact Report Summary  is present in Detailed Report aria-checked is "+e.getAttribute("aria-checked"),1,"EQ",1, 1);
					break;
				}
			}
		if(flag!=1){
			TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0251 ] : Compact Report Summary  is present in Detailed Report aria-checked is true",1,"EQ",0, 1);
		}
}                                                                                                                                                                                                                                                                                                                                                   
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0251 ..... ",1);
     }
}


