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


public class POS_GUI_S0277 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that 2 New Options Table of Contents And Cover Page has Been Added in other Section in Newly Created Report Template And these Should be Enabled>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0277");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0277(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		
		ReportTemplates.accessReportTemplates().addNewReportTemplate("New Report Template1");	
		int flag=0;
		ReportTemplates.accessReportTemplates().openReportTemplate("New Report Template1");
		
		
		/**
		 * Verify for the two checks.
		 */
		WebElement elem1 = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Show table of contents");
		WebElement elem2 = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Show Report cover page");
		int flag1 =0;
		int flag2=0;
		if(elem1.getAttribute("aria-checked").equals("true")) {
			flag1=1;
		}
		if(elem2.getAttribute("aria-checked").equals("true")) {
			flag2=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Show Table of Contents Show Report Cover Page are added and both Option are Displayed  & Enabled. ",1, "EQ", flag1+flag2, 2);
	
		
		
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
//		String Xpath = "//*[normalize-space(text())='Show table of contents']//following::input[1]";
//		WebElement el = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		TLM.accessTLM().addReport("Show table of contents is Enabled", 1, "EQ", el.isSelected()?1:0, 1);
//		
//		Xpath = "//*[normalize-space(text())='Show Report cover page']//following::input[1]";
//		WebElement el1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		TLM.accessTLM().addReport("Show Report cover page is Enabled", 1, "EQ", el1.isSelected()?1:0, 1);
//		
//		if(el.isSelected()) flag++;
//		if(el1.isSelected()) flag++;
//		TLM.accessTLM().addReport("Both checks for Show table of contents and Show Report cover page is enabled", 1, "EQ", flag, 2);
//		for(WebElement 	TableObj: ElementParser.accessParser().getListOfElements("table", ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj())){
//			if(flag==2){
//				break;
//			}
//			Table objTable = new Table(TableObj);
//			int Row=objTable.getRowCount();
//			String Header=objTable.getHeaderText(0);
//			if(Header.equals("Set Report display options")){
//				for(int row=1;row<Row;row++){
//					
//					List<WebElement> list= new ArrayList<WebElement>();
//			    	list=ElementParser.accessParser().getListOfElements("input", objTable.getCellInstance(row,1));
//			    	for(WebElement elem:list){
//						if(objTable.getCellInstance(row,0).getText().trim().equals("Show table of contents") && elem.getAttribute("aria-checked").equals("true")){
//							flag+=1;
//							TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0277 ] : Show Table of Contents  is present in New Report Template in enabled state",1,"EQ",1, 1);
//						}
//						if(objTable.getCellInstance(row,0).getText().equals("Show Report cover page") && elem.getAttribute("aria-checked").equals("true")){
//							flag+=1;
//							TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0277 ] : Show Report Cover Page  is present in New Report Template",1,"EQ",1, 1);
//						}
//			    	}
//				}	
//			}		
//		}
//		if(flag!=2){
//			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0277 ] : Show Report Cover Page  is present in New Report Template",1,"EQ",0, 1);
//		}
}


	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0277 ..... ",1);
		ArrayList<String> array = new ArrayList<String>();
		array.add("New Report Template1");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		
     }
}


