package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0215 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that able to Import the verification settings if name of the file is in unicode, special character, long name and english name with number");
		attributeMap.put("JIRA_ID", "BTN-34075");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0215");
		attributeMap.put("SVN_REVISION","93073");	
	}
	public TP_J_0215(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0215", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Navigator.navigateTo("Verification Settings");
		List<String> list = new ArrayList<String>();
		list.add("شكلة جديدة");
		list.add("@#$%&");
		list.add("setting_123");
		list.add("verification settings verification settings verification settings verification setting");
		String FilePath = null;
		for(String itr : list) {
			FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"batonDump"+File.separator+"Verification Settings"+File.separator+""+itr+".xml";
			TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
			Browser.getBrowserInstance().delay(3);
			TLM.accessTLM().addReport("Verification settings "+itr+" has been successfully imported ", 1, "EQ", verifyWarningError(),1);
		}
		list.clear();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0215 ..... ",1); 		 
	}
	/***  Verify warning   ***/
	public int  verifyWarningError() {
		String message2 = "Instructions have been imported successfully.";
		int flag = 0;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		Browser.getBrowserInstance().delay(3);
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("li", webelementpop)) {
			if(elem.getText()!=null) {
				if(elem.getText().trim().contains(message2))
					flag ++;
			}
		}
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Import Verification Settings");
		return flag;
	}
}