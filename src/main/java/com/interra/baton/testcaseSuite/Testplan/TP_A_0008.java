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

public class TP_A_0008 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that user can copy any Test Plan successfully. ...>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "0");
		attributeMap.put("TESTCASE_ID", "TP_A_0008");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0008(Browser browser) {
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
		
		boolean TestplanName=Testplan.accessTestplan().isTestplanExists("abc");
		if(TestplanName==false){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0008 ] :  Testplan with the name is not existed without copying it .. ",1, "EQ",1, 1);
		}
		else{
			ArrayList<String> array = new ArrayList<String>();
			array.add("abc");
			Testplan.accessTestplan().deleteTestplan(array,"OK");	
		}
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan","abc","okButton");
		if(Testplan.accessTestplan().isTestplanExists("abc")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0008 ] :  copied  Test Plan successfully... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0008 ] :  copied  Test Plan successfully... ",1, "EQ",0, 1);	
		}		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0008 ..... ",1); 
		ArrayList<String> array = new ArrayList<String>();
		array.add("abc");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
     }
}