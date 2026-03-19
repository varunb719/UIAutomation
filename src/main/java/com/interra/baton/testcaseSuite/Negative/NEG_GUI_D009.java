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

public class NEG_GUI_D009 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that when user enter blank name in the Copy Test plan operation.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D009");
		attributeMap.put("SVN_REVISION","<71737>");	
	}
	public NEG_GUI_D009(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {	
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D009..... ",1); 
		
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan","","OK");
	
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		// not able to get  input text 
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");	
		WebElement webelement=SuiteUtility.accessSuiteUtility().getBatonPopup();
		String s= SuiteUtility.accessSuiteUtility().getToolTipMessage(webelement);
	    System.out.println("The tool tip is   "+s);
	    if(s.equals("This value is required.")){
	    	TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D010 ] :  Baton does not allow to copy a test plan when the name field is left empty ",1, "EQ",1, 1);
	    }
	    else{
	    	TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D010 ] : Baton does not allow to copy a test plan when the name field is left empty  ",1, "EQ",0, 1);
	    }	
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D009..... ",1); 
		
	  }
}