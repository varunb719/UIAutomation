package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_I_0012 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent only: Verify that the user is not able to import test plans with user credentials..>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_I_0012");
		attributeMap.put("SVN_REVISION","<66506>");	
		attributeMap.put("Edition", "NotStandard");
	}
	public TP_I_0012 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/** step 0 : login through planner credentials*/
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("user","user",1);
		Testplan.accessTestplan().gotoTestplanPage();
		/** step 1 : checking for import button */
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb=elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if(Elem.getText().trim().equals("Import")){
				TLM.accessTLM().addReport(" [ REPORT | TP_I_0012 ] :Import button is present through user credentials....",
						1, "EQ", 0, 1);
				return;
			}	
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_I_0012 ] :Import button is not present through user credentials....",1, "EQ", 1, 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_I_0012 ..... ",1);
		/**step2 : login through admin */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);		
     }
}