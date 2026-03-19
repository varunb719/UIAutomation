package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0213 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that able to import verifiaction setting, if .xml is valid but any instuction is not valid, In that case correct setting should be imported with error message");
		attributeMap.put("JIRA_ID", "BTN-34075");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_J_0213");
		attributeMap.put("SVN_REVISION","93073");	
	}
	public TP_J_0213(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0213", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator+"batonDump"+File.separator+"Verification Settings"+File.separator+"TP_J_0213.xml";
		TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
		int flag = verifyWarningError();
		TLM.accessTLM().addReport("[Report : TP_J_0213] PoP Up is showing correct messages", 1, "EQ", flag, 3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0213 ..... ",1); 		 
	}
	/***  Verify warning   ***/
	public int  verifyWarningError() {
		String message1 = "(2 errors 0 warnings)";
		String message2 = "Instructions have been imported successfully.";
		String message3 = "Error: Restriction of Frame Rate -> Frame Rate could not be imported. Reason: v == abc is not a valid floating point number.";
		int flag = 0;
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("span", webelementpop)) {
			if(elem.getText()!=null) {
				if(elem.getText().trim().contains(message1))
					flag ++;
			}
		}
		webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement  elem : ElementParser.accessParser().getListOfElements("li", webelementpop)) {
			if(elem.getText()!=null) {
				if(elem.getText().trim().contains(message2))
					flag ++;
				if(elem.getText().trim().contains(message3))
					flag ++;
			}
		}
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Import Verification Settings");
		return flag;
	}
}