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

public class TP_A_0022 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that user can copy any Test Plan successfully with planner credentials. ...>");
		attributeMap.put("JIRA_ID", "BTN-22090");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0022");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0022 (Browser browser) {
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
		boolean TestplanName=Testplan.accessTestplan().isTestplanExists("TP_A_0022");
		if(TestplanName==false){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0022 ] :  Testplan with the name is not existed without copying it .. ",1, "EQ",1, 1);
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0022 ] :  Testplan with the name is already existed without copying it .. ",1, "EQ",0, 1);
		}
		Testplan.accessTestplan().copyTestplan("Global Test Plan","TP_A_0022","OK");
		if(Testplan.accessTestplan().isTestplanExists("TP_A_0022")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0022 ] :  copied  Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0022 ] :  copied  Test Plan successfully... ",1, "EQ",0, 1);	
		}		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0022 ..... ",1); 
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
		ArrayList<String> array = new ArrayList<String>();
		array.add("TP_A_0022");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
		if(Testplan.accessTestplan().isTestplanExists("TP_A_0022")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0022 ] :  After changing user from planner to admin Testplan is existed or not... ",1, "EQ",0,1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0022 ] :After changing user from planner to admin Testplan is existed or not ... ",1, "EQ",1,1);	
		}
		
	}
}