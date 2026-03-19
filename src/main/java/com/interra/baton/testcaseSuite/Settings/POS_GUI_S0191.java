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
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0191 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that a newly created report template can be edited successfully..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0191");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0191(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0191 ..... ",1);
		ReportTemplates.accessReportTemplates().addNewReportTemplate("User report template");
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();	
		this.EditAndVerifyEachReporttemplate("User report template","template1");	
	}	
private void EditAndVerifyEachReporttemplate(String ReportTemplateName,String description){
	ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	WebElement wb = elementparser.getElementObj();
	List<WebElement> ReportNames = wb.findElements(By.tagName("a"));
	for(WebElement Name : ReportNames){
		if(Name.getText().equals(ReportTemplateName)){
			TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Clicking done on the "+ ReportTemplateName + " .. ",1,"EQ",WebUtility.accessWebUtility().clickElement(Name) == 1 ? 1 : 0, 1);
			break;
		}}
	
	elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb = elementparser.getElementObj();
	WebUtility.accessWebUtility().selectFormButton(null, "Edit");
	elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
	wb = elementparser.getElementObj();
	WebUtility.accessWebUtility().editFormElementForLabel(wb,"Description","Edit",description,"Forward");
	WebUtility.accessWebUtility().selectFormButton(null, "Save");
//	for(WebElement elem : ElementParser.accessParser().getListOfElements("span", wb)){
//		if(elem.getText().equals("Save")){
//			WebUtility.accessWebUtility().clickElement(elem);
//			break;
//		}}
	ReportTemplates.accessReportTemplates().gotoReportTemplatePage();	
	for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
	{
		Table objTable = new Table(elem);
		int Row =objTable.getRowCount();
		int flag=0;
		for(int row=0;row<Row;row++){
			if(objTable.getCellInstance(row,2).getText().equals(ReportTemplateName) && objTable.getCellInstance(row,3).getText().equals(description)){
				flag+=1;
				TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] :Check that a newly created report template can be edited successfully... ",1,"EQ",1, 1);
				return;
			}
	}}
	if(flag!=1){
		TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Check that a newly created report template can be edited successfully.. ",1,"EQ",0, 1);
		return;
	}
	
}
private TreeMap<String, String> Converter(String Map){
	String MainKey=null;
	TreeMap<String, String> FormatTable1 = new TreeMap<String, String>();
	String[] keyset=Map.split("},");
	for(String Key1 :keyset){
		if(Key1.contains("=") && !Key1.contains("{}")){
			String[] value=Key1.split("=");
			FormatTable1.put(value[0].replace("{",""),value[1].trim());
		}
	}
return FormatTable1;
}	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0191 ..... ",1);
		ArrayList<String> array = new ArrayList<String>();
		 array.add("User report template");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}


