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


public class POS_GUI_S0210 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that the each user is able to see the report templates created by him/her.>");
		attributeMap.put("JIRA_ID", "NEED JIRA");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0210");
		attributeMap.put("SVN_REVISION","63638");	
	}
	
	public POS_GUI_S0210(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0210 ] : Execution initiated for POS_GUI_S0210.",1);
		//Comment : right now  working only for  admin 
		TreeMap<String, String> logindetailsMap = new TreeMap<String, String>();
		logindetailsMap.put("admin", "admin");
		logindetailsMap.put("planner", "planner");
		logindetailsMap.put("user", "user");
		
		for(String LoginId : logindetailsMap.keySet()){	
			this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0210 ] : Login from "+LoginId+"..... ",1);
			Home.accessHome().batonLogout(1);
			Home.accessHome().batonLogin(LoginId,logindetailsMap.get(LoginId),1);
			ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
			ReportTemplates.accessReportTemplates().addNewReportTemplate(LoginId);
			ReportTemplates.accessReportTemplates().IsReportTemplateExists(LoginId);
			ArrayList<String> array = new ArrayList<String>();
			array.add(LoginId);
			ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		}		
	}
	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{	this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0210.",1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);	
     }
}


