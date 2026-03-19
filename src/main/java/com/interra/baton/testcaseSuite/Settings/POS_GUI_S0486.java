package com.interra.baton.testcaseSuite.Settings;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0486 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	
	String old_RT = "ABC";
	String new_RT = "POS_GUI_S0486_Report_Tenplate";

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that user is able to rename the Report Template Name after creating a new template");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0486");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0486 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0486.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		/***************************
		 *Import Report Template*
		 ***************************/
		
		ReportTemplates.accessReportTemplates().ImportReportTemplate("ABC", false);
		
		/*******************
		 * POS_GUI_S0486*
		 *******************/
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		ReportTemplates.accessReportTemplates().openReportTemplate(old_RT);
		
		Browser.getBrowserInstance().delay(10);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button to rename Imported Report Template........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "Name*","Edit",new_RT,"Forward");
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button after renaming Imported Report Template........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		Browser.getBrowserInstance().delay(10);
		
		boolean new_rt = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);
				
		int rt_renamed = 0;
		if(new_rt == true)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Imported Report Templated has been renamed successfully........",1,"EQ",
				rt_renamed, 1);
		

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0486, POS_GUI_S487.",1);
		
		// Delete Renamed Report Template
		ArrayList<String> RT_Delete = new ArrayList<String>();
		RT_Delete.add(new_RT);
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(RT_Delete);

		boolean new_rt = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);

		System.out.println(new_rt);
		int rt_renamed = 0;
		if(new_rt == false)
		{
			rt_renamed++;
		}

		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : < "+ old_RT + " > has been deleted successfully ........",1,"EQ",
				rt_renamed, 1);
	}
}