
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_A_1074 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user can edit changes in the Testplan settings tab if testplan name is in Unicode."
				+ "Verify that user can modify a test plan according to level 1, level 2, level 3 if testplan name is in Unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1074, TP_A_1075");
		attributeMap.put("SVN_REVISION","<75897>");	
	}
	public TP_A_1074(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1074 ..... ",1);
		int flag =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("Material eXchange Format (MXF) Test Plan");
		Testplan.accessTestplan().copyTestplan("Material eXchange Format (MXF) Test Plan", "«à«¥«à«§«","OK");
		TestplanNew.accessTestplanNew().openTestplan("«à«¥«à«§«");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
		//saving and revalidation of levels covered in another tc with validations. checking for options and toaster in this tc
		TestplanNew.accessTestplanNew().setTestPlanLevel("0 (Only Eyeball)");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		TestplanNew.accessTestplanNew().setTestPlanLevel("1 (Only Headers)");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		TestplanNew.accessTestplanNew().setTestPlanLevel("2 (Full Parsing)");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		TestplanNew.accessTestplanNew().setTestPlanLevel("3 (Full Decoding)");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
//		TLM.accessTLM().addReport("[ TP_E_0043 | TestCase ] VERIFICATION OF NO CHECKS BEING SELECTED", 1, "EQ", flag, 0);		
		
			
		}		
	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1074 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("«à«¥«à«§«");
     }
}