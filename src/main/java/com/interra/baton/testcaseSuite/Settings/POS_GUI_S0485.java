package com.interra.baton.testcaseSuite.Settings;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0485 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	
	String old_RT = "POS_GUI_S0485_RT";
	String new_RT = "POS_GUI_S0485_Report_Tenplate";

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to rename the Report Template Name after creating a new template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0485");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0485 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0485.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("off");
		
		/**
		 * Create new Template using admin credentials 
		 */
		ReportTemplates.accessReportTemplates().addNewReportTemplate(old_RT);
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		/**
		 * Verify whether new report exists or not 
		 */
		boolean rt_exists = ReportTemplates.accessReportTemplates().IsReportTemplateExists(old_RT);
		
		int rt_renamed = 0;
		if(rt_exists == true)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Newly created Report Templated has been created successfully........",1,"EQ",
				rt_renamed, 1);
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		/**
		 * Open newly created Report Template and Click on edit button to rename it 
		 */
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		ReportTemplates.accessReportTemplates().openReportTemplate(old_RT);
		
		Browser.getBrowserInstance().delay(10);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button to rename Report Template........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*","Edit",new_RT,"Forward");
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button after renaming Report Template........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		Browser.getBrowserInstance().delay(10);
		
		ReportTemplates.accessReportTemplates().gotoReportTemplatePage();
		
		WebUtility.accessWebUtility().refreshBrowser();
		
		/**
		 * Verify again whether renamed name is appearing in the list or not 
		 */
		rt_exists = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);
				
		rt_renamed = 0;
		if(rt_exists == true)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Newly created Report Template has been renamed successfully........",1,"EQ",
				rt_renamed, 1);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0485.",1);
		
		/**
		 * Delete newly created Report Template 
		 */
		
		 ArrayList<String> RT_Delete = new ArrayList<String>();
		 RT_Delete.add(new_RT);
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(RT_Delete);
		 
		 boolean rt_exists = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);

		 int rt_renamed = 0;
		 if(rt_exists == true)
		 {
			 rt_renamed++;
		 }

		 TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Newly created Report Templated has been Deleted successfully........",1,"EQ",
				 rt_renamed, 1);
	}
}