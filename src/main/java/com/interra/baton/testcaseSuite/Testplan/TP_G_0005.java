package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
public class TP_G_0005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private WebDriver driver;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton gives error message if user does not select any file format in Select container for this test plan and then click on Next...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_G_0005");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_G_0005(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		 List<WebElement> List = new ArrayList<WebElement>();
		 Testplan.accessTestplan().gotoTestplanPage();
		// Click on create button
		 Browser.getBrowserInstance().delay(5);
		 ElementParser  elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		 WebElement wb=elementparser.getElementObj();
		 for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			 if(Elem.getText().equals("Create")){
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +Elem.getText().trim() + " .. ",1, "EQ", WebUtility.accessWebUtility().clickElement(Elem) == 1 ? 1 :0, 1);		 
			 break;
			 }
			 }
			 Browser.getBrowserInstance().delay(5);
			 // Click on Built In Test Plan
			 WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("ALL",webelementpop);
			 for(WebElement elem:List){
			 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("scratchButton")){		 
			 TLM.accessTLM().addReport(" [ REPORT | Testcase ] : Clicking done on the " +elem.getText().trim() + " .. ",	 1, "EQ", WebUtility.accessWebUtility().clickElement(elem) == 1 ? 1 : 0, 1);	
			 break;
			 }
			 }
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
			 }
			 String msgImportTemplate = null;
			 webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();
			 List=ElementParser.accessParser().getListOfElements("input",webelementpop);
			 for(WebElement elem:List){
				 if(null!=elem.getAttribute("data-dojo-attach-point") && elem.getAttribute("data-dojo-attach-point").equals("nextButton")){
					 elem.click();
					 break;
				 }
			 }		
			msgImportTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
			if(msgImportTemplate.contains("Please select at least one Format"))
				    	TLM.accessTLM().addReport("[REPORT | Testcase] :Baton gives error message if user does not select any file format in Select container for this test plan and then click on Next",1,"EQ",1, 1);
				else
				    	TLM.accessTLM().addReport("[REPORT | Testcase] : Baton gives error message if user does not select any file format in Select container for this test plan and then click on Next "+ "(Toaster)" + msgImportTemplate ,1,"EQ",0, 1);
				    				
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_G_0005 ..... ",1); 
 
	
	  }
	  
}
