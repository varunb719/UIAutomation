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


public class POS_GUI_S0225 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that the 2nd tab in any of the report template is named as errors>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0221,POS_GUI_S0225,POS_GUI_S0226");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0225(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		ReportTemplates.accessReportTemplates().openReportTemplate("Baton Default Report");
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");
		elementparser = ElementParser.accessParser().processElementAsForm("TASKACTION");
		wb = elementparser.getElementObj();
		int flag=0;
		for(WebElement elem : wb.findElements(By.tagName("span"))){
			if(elem.getAttribute("role")!=null &&elem.getAttribute("role").equals("tab"))
			{
				flag+=1;
			}
			if(flag==2 && elem.getText().equals("Errors") ){
			   TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :  Clicking on 2nd tab in any of the report template is named as errors "+ elem.getText().trim() + "  tab.. ",1,"EQ",WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);
			   break;
			}
		}
		elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	    wb = elementparser.getElementObj();
	    String[] Columns=new String [] {"Available Columns","Error Type","Synopsis","End TimeCode","EBU Code",
	    "Current Columns","Error","Severity","Description","Duration","Start TimeCode"};
		for(WebElement elem : wb.findElements(By.tagName("p"))){
			for(String val :Columns){			
				if(elem.getText().equals(val)){
					 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :"+elem.getText().trim() + " value is found in error tab.. ",1,"EQ",1, 1);
					 List<String> val1 = new ArrayList<String>();
					 val1.add(val);
					 Columns=SuiteUtility.accessSuiteUtility().removeValuesInStringArray(Columns,val1); 
				     break;
				}
			}
		}
		if(Columns.length!=0){
			 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] : Something is missing from current or available columns. "+Columns,1,"EQ",0, 1);
			 return;
		}
		elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	    wb= elementparser.getElementObj();
	    Table objTable =null;
	    Map<String,ArrayList<String>> Map = new TreeMap<String,ArrayList<String>>();
	    List<String> list1= new ArrayList<String>();
	    list1.add("Ascending Sort Order");
	    list1.add("Include Thumbnails");
	    list1.add("Show Error Comments");
	    list1.add("Show Review Results");
	    int flag1=0;
	    for (WebElement TableObj :ElementParser.accessParser().getListOfElements("table", wb)) {
				objTable = new Table(TableObj);
				 int Rows = objTable.getRowCount();
				if(Rows==6){
					for(int i=0;i<Rows;i++){
					    ArrayList<String> arr1 = new ArrayList<String>();
						try{
				    	if(objTable.getCellInstance(i,0).getText().trim().equals("Time Code Format") && objTable.getCellInstance(i,1).getText().contains("Frame Index") && objTable.getCellInstance(i,1).getText().contains("SMPTE hh:mm:ss:frame") && objTable.getCellInstance(i,1).getText().contains("hh:mm:ss:msec")){
				    		flag1+=1;
				    	    TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :Time Code Format  is present  on Errors page",1,"EQ",1, 1);
				    		}
//				    	&& objTable.getCellInstance(i,1).getText().contains("Timecode")
				    	if(objTable.getCellInstance(i,0).getText().trim().equals("Sort Errors By") && objTable.getCellInstance(i,1).getText().contains("Duration") && objTable.getCellInstance(i,1).getText().contains("Severity") && objTable.getCellInstance(i,1).getText().contains("Synopsis")
				    			 && objTable.getCellInstance(i,1).getText().contains("Start Time")
				    			&& objTable.getCellInstance(i,1).getText().contains("Type")){
				    		flag1+=1;
				    	    TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :Sort Errors By  is present  on Errors page",1,"EQ",1, 1);
				    		}	
				    	else{		
				    		List<WebElement> list= new ArrayList<WebElement>();
				    		list=ElementParser.accessParser().getListOfElements("ALL", objTable.getCellInstance(i,0));
				    		for(WebElement e:list){
				    		  for(String elem : list1){
				    			  if(elem.equals(e.getText())){
				    					 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :"+elem +" is present  on Errors page",1,"EQ",1, 1);
				    					 list1.remove(elem);
				    			  }
				    		  	}
				    		}
				    	}
				    	}	
				    catch(Exception e){
				    	
				    }
				}}}
				if(flag1==0){
						 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :Sort Errors By and Time Code Format  are present  on Errors page",1,"EQ",0, 1);
					}
				if(flag1<2){
						 TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :Sort Errors By is present  on Errors page",1,"EQ",0, 1);
					}
				if(!list1.isEmpty()){
						TLM.accessTLM().addReport(" [ REPORT | POS_GUI_S0221 ] :"+list1 +" element/elements  present  on Errors page",1,"EQ",0, 1);
					}	
				
	    }                                                                                                                                                                                                                                                                                                                                                   


	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0225 ..... ",1);
//		ArrayList<String> array = new ArrayList<String>();
//		 array.add("User report template");
//		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		
     }
}


