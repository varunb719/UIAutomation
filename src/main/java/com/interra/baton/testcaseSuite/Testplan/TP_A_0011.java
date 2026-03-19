package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0011 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can rename user created Test Plan successfully.....>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0011");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0011(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		// TODO : have to add method which create testplan from scratch	
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan","abc","OK");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0011 ] :  Renamedtestplan is not exist without using renaming any testplan... ",1, "EQ",0, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0011 ] :   Renamedtestplan is not exist without using renaming any testplan.... ",1, "EQ",1, 1);	
		}
		Testplan.accessTestplan().renamingTestplan("abc","RenameTestplan");
		Navigator.navigateTo("PLANNER");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0011 ] :  rename in-build Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0011 ] :  rename in-build Test Plan successfully... ",1, "EQ",0, 1);	
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0011 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("RenameTestplan");
     }
}