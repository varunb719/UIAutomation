
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_O_0017 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify the error message if user enter some alphanumeric value in quick edit.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_O_0017,TP_O_0016");
		attributeMap.put("SVN_REVISION","63489");	
	}
	public TP_O_0017(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		int flag=0;
		Home.accessHome().batonLogin("admin", "admin", 1);
		Testplan.accessTestplan().gotoConformanceChecks();
		ElementParser elementparser1=ElementParser.accessParser().processElementAsForm("CENTER_FORM");
		WebElement wb= elementparser1.getElementObj();
		WebUtility.accessWebUtility().selectFormButton(null, "Quick Edit");
		Browser.getBrowserInstance().delay(5);
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		/** TP_O_0016**/
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Check ID", "Edit","1356463110","Forward");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"next");
		String toastermsg = null;
		try {
			toastermsg=SuiteUtility.accessSuiteUtility().getToasterMessage();
			//Could not load information for check ID: 1356463110
			TLM.accessTLM().addReport("[ REPORT | TP_O_0016 ] : Error Message displayed as: "+toastermsg ,1, "EQ",
					toastermsg.equals("The check ID (1356463110) isn't registered in Baton.") ? 1 : 0, 1);
			//Could not load information for check ID: 1356463110
		} catch(Exception e) {
			TLM.accessTLM().addReport("[ REPORT | TP_O_0016 ] :  Error Message displayed as: "+e.getMessage() ,1, "EQ", 0, 1);
		}
		/** TP_O_17**/
		toastermsg= null;
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		WebUtility.accessWebUtility().editFormElementForLabel(webelementpop,"Check ID", "Edit","123dfs","Forward");
		WebUtility.accessWebUtility().selectPopupFormButton(webelementpop,"next");		
		toastermsg=SuiteUtility.accessSuiteUtility().getToasterMessage();	
		if(toastermsg.equals("Check ID should be a positive number")){
			flag+=1;
			TLM.accessTLM().addReport("[ REPORT | TP_O_0017 ] :"+toastermsg +"  error message if user enter some alphanumeric value in quick edit",1, "EQ",1, 1);
			return;
		}
		if(flag==0){
			TLM.accessTLM().addReport("[ REPORT | TP_O_0017 ] :"+toastermsg +"  error message if user enter some alphanumeric value in quick edit",1, "EQ", 0, 1);
		}
	}

	/*******************
	 * Clean the State *
	 *******************/
	
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_O_0017 ..... ",1); 
		Home.accessHome().batonLogin("admin", "admin", 1);
     }
}