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

public class POS_GUI_S0483 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	
	String old_RT = "Baton Default Report";
	String new_RT = "POS_GUI_S0483_Report_Tenplate";
	String unicode_RT = "watch_뮻호뮻호1";

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to rename the Report Template Name."
				+ "Check that user is able to rename the Report Template Name in Unicode");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0483");
		attributeMap.put("SVN_REVISION","72451");
	}

	public POS_GUI_S0483 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0483, POS_GUI_S484.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		SuiteUtility.accessSuiteUtility().autoRefreshSettingFromUI("off");
		
		//POS_GUI_S0483
		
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
		
		boolean new_rt = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);
				
		int rt_renamed = 0;
		if(new_rt == true)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Report Templated has been renamed successfully........",1,"EQ",
				rt_renamed, 1);
		
		
		//POS_GUI_S484
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		ReportTemplates.accessReportTemplates().openReportTemplate(new_RT);
		
		Browser.getBrowserInstance().delay(10);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button to rename Report Template into UNICODE........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*","Edit",unicode_RT,"Forward");
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button after renaming Report Template with UNICODE........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		Browser.getBrowserInstance().delay(10);
		
		new_rt = ReportTemplates.accessReportTemplates().IsReportTemplateExists(unicode_RT);
				
		rt_renamed = 0;
		if(new_rt == true)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Report Templated has been renamed successfully with UNICODE........",1,"EQ",
				rt_renamed, 1);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0483, POS_GUI_S484.",1);
		
		// Delete Renamed Report Template
		 ArrayList<String> RT_Delete = new ArrayList<String>();
		 RT_Delete.add(unicode_RT);
		 ReportTemplates.accessReportTemplates().DeleteReportTemplates(RT_Delete);
		 
		 boolean new_rt = ReportTemplates.accessReportTemplates().IsReportTemplateExists(unicode_RT);

		 System.out.println(new_rt);
		 int rt_renamed = 0;
		 if(new_rt == false)
		 {
			 rt_renamed++;
		 }

		 TLM.accessTLM().addReport(" [ REPORT | TestCase ] : < "+ old_RT + " > has been deleted successfully ........",1,"EQ",
				 rt_renamed, 1);

		 // Restore Previous Report Template
		 ArrayList<String> RT_Restore = new ArrayList<String>();
		 RT_Restore.add("ALL");
		 ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(RT_Restore);
		 
		 new_rt = ReportTemplates.accessReportTemplates().IsReportTemplateExists(old_RT);

		 rt_renamed = 0;
		 if(new_rt == true)
		 {
			 rt_renamed++;
		 }

		 TLM.accessTLM().addReport(" [ REPORT | TestCase ] : < "+ old_RT + " > has been stored successfully ........",1,"EQ",
				 rt_renamed, 1);
		
		
	}

}