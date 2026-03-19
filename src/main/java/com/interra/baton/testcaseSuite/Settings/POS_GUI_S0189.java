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


public class POS_GUI_S0189 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that by default 10 report templates are displayed to each user.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0189");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0189(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0189 ] : Execution initiated for POS_GUI_S0189 ..... ",1);
		TreeMap<String, String> logindetailsMap = new TreeMap<String, String>(); 
		logindetailsMap.put("admin", "admin");
		logindetailsMap.put("planner", "planner");
		logindetailsMap.put("user", "user");
		
		TreeMap<String, String> Dict1 = new  TreeMap<String, String>();
		
		Dict1.put("Detailed Report","Verification Report Template with all details selected");
		Dict1.put("Container Errors Report","All Container Errors along with Summary");
		Dict1.put("Summarized View Report","Only Summary and Information without any Error Detail");
		Dict1.put("Field Technician Report","Only Summary");
		Dict1.put("Video and Container Errors Report","All Video Errors and Container Errors along with Summary");
		Dict1.put("Video Errors Report","All Video Errors along with Summary");
		Dict1.put("Flat View Report","All Errors with Description and Thumbnails");
		Dict1.put("Audio Errors Report","All Audio Errors along with Summary");
		Dict1.put("Baton Default Report","Verification Report Template with a few error columns selected");
		Dict1.put("Baton Compact Report","Verification Report Template for Compact Report Summary");
		Dict1.put("Editor Report","All Errors except Conformance Errors");
		Dict1.put("Audio and Container Errors Report","All Audio Errors and Container Errors along with Summary");
			
		for(String LoginId : logindetailsMap.keySet()){	
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(LoginId,logindetailsMap.get(LoginId),1);
			ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0189 ] : Login from "+LoginId+"..... ",1);
			for(String ReportTemplateName :Dict1.keySet()){ 
				this.GotoEachReporttemplate(ReportTemplateName,Dict1.get(ReportTemplateName));
			}	
		}		
	}
	private void GotoEachReporttemplate(String ReportTemplateName,String description){
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement elem : ElementParser.accessParser().getListOfElements("table",ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj()))
		{
			Table objTable = new Table(elem);
			int Row =objTable.getRowCount();
			int flag=0;
			for(int row=0;row<Row;row++){
				if(objTable.getCellInstance(row,2).getText().equals(ReportTemplateName) && objTable.getCellInstance(row,3).getText().equals(description)){
					flag+=1;
					TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Template   "+ReportTemplateName+ " is present with there respective description.. ",1,"EQ",1, 1);
					return;
				}
		}}
		if(flag!=1){
			TLM.accessTLM().addReport(" [ REPORT | editReportTemplate ] : Template   "+ReportTemplateName+ " is present with there respective description.. ",1,"EQ",0, 1);
			return;
		}
	}


	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM
		.addReport(
				" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0189 ..... ",
				1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);	
     }
}


