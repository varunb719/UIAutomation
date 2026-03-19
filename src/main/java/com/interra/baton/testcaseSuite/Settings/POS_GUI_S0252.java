package com.interra.baton.testcaseSuite.Settings;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Others;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0252 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that on Restoring a Report Template  Compact Report Summary Node Should Also be Present With All Other Nodes.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0252");
		attributeMap.put("SVN_REVISION","64587");	
	}
	
	public POS_GUI_S0252(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0252 ..... ",1);
		String[] Templates={"Detailed Report, Baton Compact Report"};
		ArrayList<String>  list1 =  new ArrayList<String>();
		list1.add("Detailed Report");
		list1.add("Baton Compact Report");
		//Collections.addAll(list1,Templates); 
     	ReportTemplates.accessReportTemplates().DeleteReportTemplates(list1);
		for(String elem : Templates){
			boolean index =ReportTemplates.accessReportTemplates().IsReportTemplateExists(elem);
			if(index==false){
				TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0252 ] :"+elem+" is not existed after deleting it",1,"EQ",1, 1);
			}
			else{
				TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0252 ] :"+elem+" is not existed after deleting it",1,"EQ",0, 1);
			}	
		}
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(list1);
		for(String elem : list1){
			boolean index =ReportTemplates.accessReportTemplates().IsReportTemplateExists(elem);
			if(index==false){
				TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0252 ] :"+elem+" is existed after restoring it",1,"EQ",0, 1);
			}
			else{
				TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0252 ] :"+elem+" is existed after restoring it",1,"EQ",1, 1);
			}	
		}
 		ReportTemplates.accessReportTemplates().openReportTemplate("Detailed Report");
		List<WebElement> list= ElementParser.accessParser().getListOfElements("input", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj());	
		for(WebElement e: list){
				if(e.getAttribute("value").equals("Compact Report Summary") && e.getAttribute("aria-checked").equals("true")){
					flag+=1;
					TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0252 ] : Compact Report Summary  is present in Detailed Report aria-checked is "+e.getAttribute("aria-checked"),1,"EQ",1, 1);
					break;
				}
			}
		if(flag!=1){
			TLM.accessTLM().addReport(" [ Testcase | Task POS_GUI_S0252 ] : Compact Report Summary  is present in Detailed Report aria-checked is true",1,"EQ",0, 1);
		}
		String[] str={"Summary Page","Comments","Content Layout","Timeline","Statistics","Container","Conformance Errors","Container Errors",
			      "Format Specific Errors","Container Information","Video","Video Conformance Errors","Video Description Errors",
			      "Video Format Specific Errors","Video Quality Errors","Video Information","Video Preview","Audio",
			      "Audio Conformance Errors","Audio Description Errors","Audio Format Specific Errors","Audio Quality Errors",
			      "Audio Information","Data","Data Errors","Data Information","Image","Image Conformance Errors",
			      "Image Description Errors","Image Format Specific Errors","Image Quality Errors","Image Information",
			      "Image Preview","PSE Video Flash Report"};
  	List<String> list2 =  new ArrayList<String>();
     Collections.addAll(list2,str); 
	int flag1=0;
	for(WebElement e: list){
			for(String elem : str){
				if(e.getAttribute("value").equals(elem)){
						 flag1+=1;
				    	 list2.remove(elem);
				    	 break;
				}
			}
		}
		if(list2.isEmpty() && flag1==34){
			 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0252 ] :Every Node in Compact Report Summary Should be Disabled Except Compact Report Summary ",1,"EQ",1, 1);
		}
		else{
			 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0252 ] :Every Node in Compact Report Summary Should be Disabled Except Compact Report Summary ",1,"EQ",0, 1);
		}						
	}	

   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0252 ..... ",1);
     }
}


