package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0007 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Check the behavior when user clicks on �Copy test plan� and a test plan with name �copy of test plan� already exists.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0007");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0007(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {	
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0007..... ",1); 
		Testplan.accessTestplan().selectTestplanAction("Global Test Plan","copy");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");	
		this.objBrowser.delay(5);
		boolean TestplanName=Testplan.accessTestplan().isTestplanExists("Copy of Global Test Plan");
		if(TestplanName==true){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0007 ] :  Baton suggest test plan name while Test Plan Copy operation.  .. ",1, "EQ",1, 1);
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0007 ] : Baton suggest test plan name while Test Plan Copy operation.  .. ",1, "EQ",0, 1);
		}
		Testplan.accessTestplan().selectTestplanAction("Global Test Plan","copy");
		Browser.getBrowserInstance().delay(5);
		String msgImportTemplate = null;
		webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();		
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Name","Edit","Copy of Global Test Plan","Forward");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");			
		 msgImportTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		if(msgImportTemplate.contains("Test Plan Copy of Global Test Plan already exists"))
		    	TLM.accessTLM().addReport("[REPORT | Testcase] :Check the behavior when user clicks on Copy test plan and a test plan with name copy of test plan already exists.",1,"EQ",1, 1);
		else
		    	TLM.accessTLM().addReport("[REPORT | Testcase] : Check the behavior when user clicks on Copy test plan and a test plan with name copy of test plan already exists. "
		    			+ "(Toaster)" + msgImportTemplate ,1,"EQ",0, 1);		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0007..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("Copy of Global Test Plan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	  }
}