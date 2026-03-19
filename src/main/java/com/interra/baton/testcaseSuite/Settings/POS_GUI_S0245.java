package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0245 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that New  Node Compact Report Summary Has been Added in All Report Templates>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0245,POS_GUI_S0246,POS_GUI_S0247");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0245(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0245 ..... ",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("ABC");
     	
		if(ReportTemplates.accessReportTemplates().IsReportTemplateExists("ABC")){
			ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		}
		ReportTemplates.accessReportTemplates().addNewReportTemplate("ABC");
		//String[] ReportTemplateNames = {"Baton Default Report","Baton Compact Report","ABC"};
		
		String[] ReportTemplateNames = {"Detailed Report","Container Errors Report","Summarized View Report","Field Technician Report",
										"Video and Container Errors Report","Video Errors Report","Flat View Report","Audio Errors Report",
										"Baton Default Report","Baton Compact Report","Editor Report","Audio and Container Errors Report","ABC"
										};
		for(String ReportTemplateName :ReportTemplateNames){
			// traverse through each templates 
				this.GotoEachReporttemplate(ReportTemplateName);
		}				
	}
	

private void GotoEachReporttemplate(String ReportTemplateName){
	int flag=0;
	ReportTemplates.accessReportTemplates().openReportTemplate(ReportTemplateName);
	List<WebElement> list= ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj());	
	for(WebElement e: list){
		if(ReportTemplateName.equals("Detailed Report")||ReportTemplateName.equals("Baton Default Report")||ReportTemplateName.equals("Baton Compact Report")||ReportTemplateName.equals("ABC")){
			if(e.getAttribute("value").equals("Compact Report Summary") && e.getAttribute("aria-checked").equals("true")){
				flag+=1;
				TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0245 ] : Compact Report Summary  is present in "+ReportTemplateName+" aria-checked is "+e.getAttribute("aria-checked"),1,"EQ",1, 1);
				break;
			}
		}
		if(e.getAttribute("value").equals("Compact Report Summary") && e.getAttribute("aria-checked").equals("false")){
			flag+=1;
			TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0245 ] : Compact Report Summary  is present in "+ReportTemplateName+"aria-checked"+e.getAttribute("aria-checked"),1,"EQ",1, 1);
			break;
		}}
	if(flag==0){
		TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0245 ] : Compact Report Summary  is present in "+ReportTemplateName,1,"EQ",0, 1);
		
	}
	}


	
/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0245 ..... ",
				1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("ABC");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		
     }
}


