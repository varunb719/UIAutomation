package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.junit.runners.Suite;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0033 {

	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the message produced on clicking Save changes without editing any fields.");
		attributeMap.put("JIRA_ID", "BTN-000");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0033");
		attributeMap.put("SVN_REVISION","<65412>");	
	}
	public TP_A_0033(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
		
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("Video Test Plan","Description",1);
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		TLM.accessTLM().addReport("VERIFYING THE TOAST CONTENTS FOR THE EXPECTED MESSAGE", 1);
		SuiteUtility.accessSuiteUtility().verifyToastContent("No Changes");
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0033 ..... ",1); 
     }
}