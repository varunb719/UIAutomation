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


public class POS_GUI_S0216 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that functionality of Copy report template is working fine.>");
		attributeMap.put("JIRA_ID", "BTN-23547");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0216");
		attributeMap.put("SVN_REVISION","64785");	
	}
	
	public POS_GUI_S0216(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0216 ] : Execution initiated for POS_GUI_S0216.",1);
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		boolean Report=ReportTemplates.accessReportTemplates().IsReportTemplateExists("abc");
		if(Report==false){
			TLM.accessTLM().addReport(" [ Testcase | POS_GUI_S0216 ]:Report template is not exists .... ",1,"EQ",1, 1);
		}
		ReportTemplates.accessReportTemplates().CopyReportTemplate("Baton Default Report","abc","OK");
		Browser.getBrowserInstance().delay(3);
		ReportTemplates.accessReportTemplates().IsReportTemplateExists("abc");
	}


   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0216.",1);
		 ArrayList<String> array = new ArrayList<String>();
		 array.add("abc");
     	 ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
     }
}


