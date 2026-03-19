package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0012 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that the user can rename test plan that is newly created with Some Special characters......>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0012");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0012(Browser browser) {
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
		Testplan.accessTestplan().copyTestplan("Global Test Plan","abc","OK");
		if(Testplan.accessTestplan().isTestplanExists("RenameTestplan")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0012 ] :  Renamedtestplan is not exist without using renaming any testplan... ",1, "EQ",0, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0012 ] :   Renamedtestplan is not exist without using renaming any testplan.... ",1, "EQ",1, 1);	
		}
		Testplan.accessTestplan().renamingTestplan("abc","!@#$%^&()");
		if(Testplan.accessTestplan().isTestplanExists("!@#$%^&()")){
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0012 ] :  user can rename test plan that is newly created with Some Special characters... ",1, "EQ",1, 1);		
		}
		else{
			TLM.accessTLM().addReport(" [ REPORT | TP_A_0012 ] :  user can rename test plan that is newly created with Some Special characters.. ",1, "EQ",0, 1);	
		}
	}
	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0012 ..... ",1); 
		/********************** Remove TestPlan *************************/
		ArrayList<String> array = new ArrayList<String>();
		array.add("!@#$%^&()");
		Testplan.accessTestplan().deleteTestplan(array,"OK");	
	  }		
     
}