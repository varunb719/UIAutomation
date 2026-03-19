package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0193 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that report templates can be sorted according to the template name and description>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0193, POS_GUI_S718");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0193(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0193 ..... ",1);	
		
		// 8.0 Release : New Report Template Format Specefic Report added : Garima
		String[] templatnames1 = {"Audio And Container Errors Report", "Audio Errors Report","Auto QC Report",  "Baton Compact Report", 
				"Baton Default Report", "Container Errors Report", "Detailed Report", "Editor Report","Eyeball QC Report", "Field Technician Report", 
				"Flat View Report", "Format Specific Report","PSE Video Flash Report", "Scene Change Detection Report", "Summarized View Report", "Video And Container Errors Report", "Video Errors Report"};
		
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0193 ] : Sorting  template reports through Arrays ..... ",1);
		Arrays.sort(templatnames1);
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		String[] templatnames2=this.GotoEachReporttemplate("Template",templatnames1);
		int flag=0;
		for(int i=0;i<templatnames1.length;i++)
		{
		  if(templatnames1[i].equalsIgnoreCase(templatnames2[i])){
					flag+=1;
					
				}
		}
		if(flag==templatnames1.length){
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0193 ] : templates can be sorted according to the template name. ",1,"EQ",1, 1);
				}
		else{
			TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0193 ] : templates can be sorted according to the template name. ",1,"EQ",0, 1);
		    }
		String[] Descnames1={"Verification Report Template with all details selected",
				"All Container Errors along with Summary",
				"Only Summary and Information without any Error Detail",
				"Only Summary",
				"All Video Errors and Container Errors along with Summary",
				"All Video Errors along with Summary",
				"All Errors with Description and Thumbnails",
				"All Audio Errors along with Summary",
				"Verification Report Template with a few error columns selected",
				"Verification Report Template for Compact Report Summary",
				"All Errors except Conformance Errors",
				"Verification Report Template with format specific report representation",
				"PSE Video Flash detailed report only",
				"Video Scene Change Detection report only",
				"All Audio Errors and Container Errors along with Summary",	
				"Verification Report Template to view Auto QC Errors only",
				"Verification Report Template to view Eyeball QC Errors only"
		};
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0193 ] : Sorting  description names of  reports through Arrays ..... ",1);
		Arrays.sort(Descnames1);
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		String[] Descnames2=this.GotoEachReporttemplate("Desc",Descnames1);
		int descrption=0;
		for(int i=0;i<Descnames1.length;i++)
		{
			System.out.println(Descnames1[i]);
			System.out.println(Descnames2[i]);
			if(Descnames1[i].equals(Descnames2[i])){
				descrption+=1;
				
			}
			
			
		}
		
		if(descrption==Descnames1.length){
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0193 ] : templates can be sorted according to Description name. ",1,"EQ",1, 1);
		}
		else{
		TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0193 ] : templates can be sorted according to Description name. ",1,"EQ",0, 1);
		}		
		}
		
private String[] GotoEachReporttemplate(String templateordesc,String[] GoldenArray){
 	String[] linksText=null;
 	ArrayList<String> DescNames = new ArrayList<String>();
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	for(WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
	{
		Table objTable = new Table(elem);
		int rowCount =objTable.getRowCount();
		int NameCol = objTable.getColIdxOfHeader("Name");
		int DescCol=objTable.getColIdxOfHeader("Description");
		if(templateordesc.equals("Template")){
			 objTable.getCellInstance(0,NameCol).click();
			 TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : clicking for sort by report template names.. ",1,"EQ",1, 1);
			 elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
			 wb = elementparser.getElementObj();
			 List<WebElement> ReportNames = wb.findElements(By.tagName("a"));
			 linksText = new String[ReportNames.size()];
			 int index = 0;
			 for(WebElement element : ReportNames){  
			 linksText[index++] = element.getText();
			 }
			break;
		}
		if(templateordesc.equals("Desc")){
				 objTable.getCellInstance(0,DescCol).click();
				 TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : clicking for sort by description.. ",1,"EQ",1, 1);
				 
				 for (WebElement elemObj : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())) {
						objTable = new Table(elemObj);
						if(!objTable.getCellInstance(0,DescCol).getText().trim().equals("Description")){	
							DescNames.add(objTable.getCellInstance(0,DescCol).getText());		
						}			
						}
				 linksText = new String[DescNames.size()];
				 int index = 0;
				 for(String element : DescNames){  
				 linksText[index++] = element;
				 }
				 break;
				}		
	}
	return linksText;	
	}	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0193 ..... ",1);
		
     }
}


