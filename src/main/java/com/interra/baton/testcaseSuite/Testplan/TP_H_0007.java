package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Accounts;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
public class TP_H_0007 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Ent only: Verify that Baton cannot export all the test plans at the desired locations with viewer credentials...>");
		attributeMap.put("JIRA_ID", "BTN-22385");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_H_0007");
		attributeMap.put("SVN_REVISION","<66506>");	
	}
	public TP_H_0007 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}
/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		/** step 0 : login through viewer credentials*/
		TreeMap<String,String> map = new TreeMap<String, String>(); 
		map.put("Name *","Viewer_H007");
		map.put("Login ID *","Viewer_H007");
		map.put("Password *","Viewer_H007");
		map.put("Confirm Password *","Viewer_H007");
		Accounts.accessAccounts().registerUser(map,1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("Viewer_H007","Viewer_H007",1);
		Testplan.accessTestplan().gotoTestplanPage();
		/** step 1 : checking for import button */
		Testplan.accessTestplan().gotoTestplanPage();
		ElementParser elementparser=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb=elementparser.getElementObj();
		for (WebElement Elem : ElementParser.accessParser().getListOfElements("button", wb)) {
			if(Elem.getText().trim().equals("Export")){
				TLM.accessTLM().addReport(" [ REPORT | TP_H_0007 ] :Export button is present through viewer credentials....",
						1, "EQ", 0, 1);
				return;
			}	
		}
		TLM.accessTLM().addReport(" [ REPORT | TP_H_0007 ] :Export button is not present through viewer credentials....",1, "EQ", 1, 1);
		/**step3 : login through admin */
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin","admin",1);
		
		String [] account1={map.get("Name *")};
		Accounts.accessAccounts().deleteAccounts(account1,"Users", 1);
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_H_0007 ..... ",1);
     }
}