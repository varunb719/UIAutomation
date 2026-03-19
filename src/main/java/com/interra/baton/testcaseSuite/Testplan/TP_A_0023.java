package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0023 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that user can rename Test Plan successfully with planner credentials.....>");
		attributeMap.put("JIRA_ID", "BTN-22090");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0023");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0023(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
//		Copy any built in testplan
//		OR need create or imort API 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner","planner",1);
		Testplan.accessTestplan().copyTestplan("Global Test Plan","TP_A_0023","OK");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0023 ] :  Renamedtestplan is not exist without using renaming any testplan... ",1, "EQ",0, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0023 ] :   Renamedtestplan is not exist without using renaming any testplan.... ",1, "EQ",1, 1);	
		}
		Testplan.accessTestplan().renamingTestplan("TP_A_0023","RenameTestplan");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0023 ] :  rename in-build Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0023 ] :  rename in-build Test Plan successfully... ",1, "EQ",0, 1);	
		}
		Home.accessHome().batonLogin("admin","admin",1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0023 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("RenameTestplan");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0023 ] :  After changing user from planner to admin Testplan is existed or not... ",1, "EQ",0,1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0023 ] :After changing user from planner to admin Testplan is existed or not ... ",1, "EQ",1,1);	
		}
     }
}