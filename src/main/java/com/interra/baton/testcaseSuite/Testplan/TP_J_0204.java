package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0204 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify slective analysis become disable for level 1");
		attributeMap.put("JIRA_ID", "BTN-34246");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0204");
		attributeMap.put("SVN_REVISION","92698");	
	}
	public TP_J_0204(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0204", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().ClickOnSection("Test Plan Settings");
		/*** Codition 1 ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("1 (Only Headers)");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().Change_StateOf_OverrideAudioLevel(1);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("1 (Only Headers)");
		Browser.getBrowserInstance().delay(5);
		WebElement ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		TLM.accessTLM().addReport("[Report_1 ]: Selective Analysis is Disabled ",1, "EQ", ele.isDisplayed() ?0:1, 1);
		/*** Codition 2 ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2 (Full Parsing)");
		Browser.getBrowserInstance().delay(5);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("1 (Only Headers)");
		Browser.getBrowserInstance().delay(5);
		ele=null;
		ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		TLM.accessTLM().addReport("[Report_2 ]: Selective Analysis is Disabled ",1, "EQ", ele.isDisplayed() ?0:1, 1);
		/*** Codition 3 ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Test Plan Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2 (Full Parsing)");
		Browser.getBrowserInstance().delay(5);
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Level:");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2 (Full Parsing)");
		Browser.getBrowserInstance().delay(5);
		ele=null;
		ele = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Selective Analysis");
		TLM.accessTLM().addReport("[Report_3 ]: Selective Analysis is Disabled ",1, "EQ", ele.isDisplayed() ?0:1, 1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0205 ..... ",1); 		 
	}
}