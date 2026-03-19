package com.interra.baton.testcaseSuite.Settings;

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

public class POS_GUI_S0540 {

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
		attributeMap.put("TESTCASE_ID", "POS_GUI_S0540, POS_GUI_S541");
		attributeMap.put("SVN_REVISION","72645");
	}

	public POS_GUI_S0540 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for POS_GUI_S0540, POS_GUI_S541.",1);

		try{
			Home.accessHome().batonLogin("admin","admin", 1);
		}
		catch(Exception e){
			TLM.accessTLM().addReport("Baton is login state",1);
		}
		
		String new_RT = "Flat View Report";
		
		/*******************
		 *POS_GUI_S0540*
		 *******************/		
		ReportTemplates.accessReportTemplates().openReportTemplate(new_RT);
		
		WebElement wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		Browser.getBrowserInstance().delay(5);
		
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "PSE Video Flash Report", "CheckBox", "ON", "Forward");
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		ReportTemplates.accessReportTemplates().openReportTemplate(new_RT);
		
		Browser.getBrowserInstance().delay(15);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
//		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Preview button for verification of PSE Video Flash Report image........",1,"EQ",
//				WebUtility.accessWebUtility().selectFormButton(null, "Preview"), 1);
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Preview button for verification of PSE Video Flash Report image........",1,"EQ",
			   SuiteUtility.accessSuiteUtility().clickOnDivWithText("Preview"), 1);
		
		
		WebElement preview = SuiteUtility.accessSuiteUtility().getBatonPopup();		
		int flash_preview = 0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("img", preview))
		{	
			if(Elem.getAttribute("src").contains("flashinessReport.jpg"))
			{
				flash_preview++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Flashiness Report is AVAILABLE under preview........",1,"EQ",
				flash_preview, 1);
		
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Preview Pop Up has been closed........",1,"EQ",
				SuiteUtility.accessSuiteUtility().closeBatonPopup(), 1);
		
		/*******************
		 *POS_GUI_S541*
		 *******************/		
		ReportTemplates.accessReportTemplates().openReportTemplate(new_RT);
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		
		Browser.getBrowserInstance().delay(5);
		
		WebUtility.accessWebUtility().editFormElementForLabel(wb, "PSE Video Flash Report", "CheckBox", "OFF", "Forward");
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........",1,"EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		
		ReportTemplates.accessReportTemplates().openReportTemplate(new_RT);
		Browser.getBrowserInstance().delay(15);
		for (WebElement element:ElementParser.accessParser().getListOfElements(
    			"div",ElementParser.accessParser().processElementAsForm("HEADER_SETTING").getElementObj())){
    		if(null !=element.getAttribute("data-dojo-attach-point") && element.getAttribute("data-dojo-attach-point").equals("dropDownButton")){
    			element.click();
    			this.objBrowser.objTLM.addReport("MESS : Home | Click on Right Side Drop Down button in header Section", 1);   
    		}
    	}
		
		wb = ElementParser.accessParser().processElementAsForm("CENTER_FORM").getElementObj();		
//		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Preview button for verification of PSE Video Flash Report image........",1,"EQ",
//				WebUtility.accessWebUtility().selectFormButton(null, "Preview"), 1);
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Preview button for verification of PSE Video Flash Report image........",1,"EQ",
				   SuiteUtility.accessSuiteUtility().clickOnDivWithText("Preview"), 1);
		
		
		preview = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		flash_preview = 0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("img", preview))
		{
			if(Elem.getAttribute("src").contains("flashinessReport.jpg"))
			{
				flash_preview++;
			}
		}
		
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Flashiness Report is NOT available under preview........",1,"EQ",
				flash_preview, 0);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for POS_GUI_S0540.",1);
		
	}
}