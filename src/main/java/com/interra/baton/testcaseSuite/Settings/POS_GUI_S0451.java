package com.interra.baton.testcaseSuite.Settings;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class POS_GUI_S0451 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	TreeMap<String, String> map;
	private XmlRpcClient AdminBaton;
	


	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that Delete and restore is working properly when flashiness report check is enabled or disabled."
				+ "Check that a new check of flashiness is present in all the report template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0451, POS_GUI_S444");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0451 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0451, POS_GUI_S444.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		String new_RT = "Flat View Report";
		
		/*******************
		 *POS_GUI_S444*
		 *******************/
	
		/**
		 * Open Report Template to verify for PSE Video Flash Report
		 */
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		ReportTemplates.accessReportTemplates().openReportTemplate(new_RT);
		
		Browser.getBrowserInstance().delay(10);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button to rename Report Template........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		
		int flash_flag = 0;
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		outerloop:
		for (WebElement elem : ElementParser.accessParser().getListOfElements("span", wb))
		{
			if(elem.getText() != null && elem.getText().equals("PSE Video Flash Report"))
			{
				flash_flag++;
				break outerloop;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : < PSE Video Flash Report > is appearing in Report Template........",1,"EQ",
				flash_flag,1);
		
		/*******************
		 *POS_GUI_S0451*
		 *******************/
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "PSE Video Flash Report", "CheckBox", "ON", "Forward");
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		ArrayList<String> RT_Delete = new ArrayList<String>();
		RT_Delete.add(new_RT);
		ReportTemplates.accessReportTemplates().DeleteReportTemplates(RT_Delete);
		
		/**
		 * Verify again whether renamed name should not appear in the list or not 
		 */
		boolean rt_exists = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);
				
		int rt_renamed = 0;
		if(rt_exists == false)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : "+ new_RT + " > has been deleted successfully........",1,"EQ",
				rt_renamed, 1);
		
		ReportTemplates.accessReportTemplates().RestoreBuiltinReportTemplates(RT_Delete);
		
		rt_exists = ReportTemplates.accessReportTemplates().IsReportTemplateExists(new_RT);
		
		rt_renamed = 0;
		if(rt_exists == true)
		{
			rt_renamed++;
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : "+ new_RT + " > has been RESTORED successfully........",1,"EQ",
				rt_renamed, 1);


	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0451, POS_GUI_S444.",1);
		
	}
}