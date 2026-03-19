package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_0030 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent Only: Verify that user cannot delete a test plan  with user credentials..>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_0030");
		attributeMap.put("SVN_REVISION","<65412>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_A_0030(Browser browser) {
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
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		Testplan.accessTestplan().gotoTestplanPage();
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb=elementparser.getElementObj();
		int flag=0;
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if(Elem.getText().trim().equals("Delete")){
				flag+=1;
			}			
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_A_0030 ] :  user cannot delete a test plan  with user credentials.. ",1, "EQ",flag==1?0:1,1);		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0030 ..... ",1); 
		Browser.getBrowserInstance().delay(5);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
     }
}