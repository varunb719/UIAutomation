package com.interra.baton.testcaseSuite.Negative;

import java.util.ArrayList;
import java.util.HashMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class NEG_GUI_D011 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"<Verify that user cannot rename any test plan if the original test plan name is same as renamed one.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D011");
		attributeMap.put("SVN_REVISION", "<71529>");
	}

	public NEG_GUI_D011(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D011..... ", 1);
		
		TestplanNew.accessTestplanNew().copyTestplan("Global Test Plan", "뮻호뮻호", "OK");

		Browser.getBrowserInstance().delay(5);
		

	if(Testplan.accessTestplan().isTestplanExists("뮻호뮻호")){
		TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D011 ] :  TestPlan With Unicode Name Copied",1, "EQ",1, 1);		
	}
	else{
		TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D011 ] :  TestPlan With Unicode Name Copied.... ",1, "EQ",0, 1);	
	}
	Testplan.accessTestplan().renamingTestplan("뮻호뮻호","뮻호뮻호");
	String s=SuiteUtility.accessSuiteUtility().getToasterMessage();

	int flag = SuiteUtility.accessSuiteUtility().verifyToastContent("Old testplan name and new testplan name can not be same");
		
		this.objBrowser.objTLM.addReport(" [ REPORT | Negative ] : Baton application should not allow the user to rename a Test Plan with the same name...."
				+ " .. ", 1, "EQ", flag, 1);
		return;
	
	
}
/*******************
 * Clean the State *
 *******************/

  public final void cleanState(){
	this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D011 ..... ",1); 
	ArrayList<String> array = new ArrayList<String>();
	array.add("뮻호뮻호");
	Testplan.accessTestplan().deleteTestplan(array,"OK");
	if(!Testplan.accessTestplan().isTestplanExists("뮻호뮻호")){
		TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D011 ] :  RenameTestplan is not exist after deleting it... ",1, "EQ",1, 1);		
	}
	else{
		TLM.accessTLM().addReport(" [ REPORT | NEG_GUI_D011 ] :   RenameTestplan is not exist after deleting it.... ",1, "EQ",0, 1);	
	}
 }
}