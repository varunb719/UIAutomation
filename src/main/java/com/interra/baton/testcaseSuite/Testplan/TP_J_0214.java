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

public class TP_J_0214 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that able to import verifiaction setting, if .xml is valid but product version is missing, In that case setting should be imported with warning messgae");
		attributeMap.put("JIRA_ID", "BTN-34075");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0214");
		attributeMap.put("SVN_REVISION","93073");	
	}
	public TP_J_0214(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0214", 1);
//		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator+"batonDump"+File.separator+"Verification Settings"+File.separator+"TP_J_0214.xml";
		TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
		int flag = verifyWarningError();
		TLM.accessTLM().addReport("[Report : TP_J_0214] PoP Up is showing correct messages", 1, "EQ", flag, 3);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0214 ..... ",1); 		 
	}
	/***  Verify warning   ***/
	public int  verifyWarningError() {
		String message1 = "TP_J_0214 (0 errors 1 warnings)";
		String message2 = "Instructions have been imported successfully.";
		String message3 = "Warning: instructions/productionVersion node is missing in xml.";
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