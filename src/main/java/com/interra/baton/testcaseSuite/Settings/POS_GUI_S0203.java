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
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;


public class POS_GUI_S0203 {
	
	
	private int flag=0	;
	private Browser objBrowser;
	public HashMap<String,String> attributeMap;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check that if a newly created report template is deleted, it cannot be restored by the Restore button.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0203");
		attributeMap.put("SVN_REVISION","63157");	
	}
	
	public POS_GUI_S0203(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
		
	}
/************************
 ** Execute the Testcase *
************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ Testcase | POS_GUI_S0203 ] : Execution initiated for POS_GUI_S0203 ..... ",1);
		 ReportTemplates.accessReportTemplates().addNewReportTemplate("New Report template");
		ArrayList<String> array = new ArrayList<String>();
		array.add("New Report template");
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(array);
		/** **/
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		Browser.getBrowserInstance().delay(2);
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON");
		WebElement wb = elementparser.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Restore");
		/************************ Validate with toaster message.***********************/
		String msgNewTemplate = null;
		msgNewTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
	    if(msgNewTemplate.equals("Unable to find any deleted default templates to restore."))
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : New Email Alert Template is added successfully. (Toaster) ",1,"EQ",1, 1);
	    else
	    	TLM.accessTLM().addReport("[REPORT | Testcase] : New Email Alert Template is added successfully. "
	    			+ "(Toaster) " + msgNewTemplate,1,"EQ",0, 1);
		
		
		}
			
	
	
   /*******************
	 * Clean the State *
	 *******************/
	public final void cleanState()
	{
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for POS_GUI_S0203 ..... ",1);	
     }
}


