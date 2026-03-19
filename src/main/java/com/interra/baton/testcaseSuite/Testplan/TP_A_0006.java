package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0006 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton suggest the proper name  in the copy operation if user tried to copy a test plan having the length of the test plan name more than 80 characters. ...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0006");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0006(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_0006..... ",1); 
		Testplan.accessTestplan().copyTestplan("Global Test Plan","aaabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgj","OK");
		SuiteUtility.accessSuiteUtility().selectMenuTab("TASKS", 1);
		SuiteUtility.accessSuiteUtility().selectMenuTab("PLANNER", 1);
		Testplan.accessTestplan().selectTestplanAction("aaabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgj","copy");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop=SuiteUtility.accessSuiteUtility().getBatonPopup();	
		// not able to get  input text 
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"okButton");	
		int s= SuiteUtility.accessSuiteUtility().verifyToastContent("Test Plan name is too long.");
	    if(s==1){
	    	TLM.accessTLM().addReport(" [ REPORT | TP_A_0006 ] :  Baton suggest the proper name  in the copy operation if user tried to copy a test plan having the length of the test plan name more than 80 characters.. ",1, "EQ",1, 1);
	    }
	    else{
	    	TLM.accessTLM().addReport(" [ REPORT | TP_A_0006 ] :  Baton suggest the proper name  in the copy operation if user tried to copy a test plan having the length of the test plan name more than 80 characters.. ",1, "EQ",0, 1);
	    }	
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0006..... ",1);
//		ArrayList<String> array = new ArrayList<String>();
//		array.add("aaabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgj");
//		Testplan.accessTestplan().deleteTestplan(array,"OK");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("aaabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgjijabcdefgj");
	  }
}