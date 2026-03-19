package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1080 {


	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Deletion of  a Test plan  named in UNICODE");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1080");
		attributeMap.put("SVN_REVISION","92538");	
	}
	public TP_A_1080(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TestplanNew.accessTestplanNew().copyTestplan("AllFormatTestPlan", "뮻ㅇㄷㄹ호", "OK");
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport("VERification of tp existence before deletion", 1, "EQ", TestplanNew.accessTestplanNew().verifyTestplanExits("뮻ㅇㄷㄹ호"), 1);
//		TestplanNew.accessTestplanNew().deleteTestPlan("");
		SuiteUtility.accessSuiteUtility().setCheckBoxBeforeText("뮻ㅇㄷㄹ호");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithText("Delete");
		
		int flag = 0;
		if(SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText().contains("Are you sure that you want to delete 1 Test Plan(s) permanently?"))
			flag++;
		
		TLM.accessTLM().addReport("VERIFICATION OF TOAST MESSAGE ON TEST PLAN DELETION", 1, "EQ", flag,1);
		
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("OK");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Testplan(s) deleted successfully");
		
		TLM.accessTLM().addReport("VERIFICATION OF THE FINAL DELETION OF THE UNICODE TESTPLAN. ", 1, "EQ", TestplanNew.accessTestplanNew().verifyTestplanExits("뮻ㅇㄷㄹ호"), 0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1080..... ",1);
	}
}