package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class NEG_GUI_D010 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton does not create copy of the test plan if user enter more than 80 characters in the name of the test plan.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D010");
		attributeMap.put("SVN_REVISION","<71737>");	
	}
	public NEG_GUI_D010(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {	
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D010..... ",1); 
		
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan","abcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijaaaa","OK");
	
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		// not able to get  input text 
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");	
		String s= SuiteUtility.accessSuiteUtility().getToasterMessage();
	    System.out.println("The toaster message is   "+s);
	    if(s.equals("Test Plan name is too long.")){
	    	TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D010 ] :  Baton does not allow to copy a test plan having the length of the test plan name more than 80 characters.. ",1, "EQ",1, 1);
	    }
	    else{
	    	TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D010 ] :  Baton does not allow to copy a test plan having the length of the test plan name more than 80 characters.. ",1, "EQ",0, 1);
	    }	
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D010..... ",1); 
		
	  }
}