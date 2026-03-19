package com.interra.baton.testcaseSuite.Testplan;
import java.io.File;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0211 {
	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1=null;
	WebElement wb=null;
	int rows,cols;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Check that error is displayed if we import the other than .xml file in Verification setting");
		attributeMap.put("JIRA_ID", "BTN-34075");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0211, TP_J_0212");
		attributeMap.put("SVN_REVISION","92698");	
	}
	public TP_J_0211(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {			
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0211", 1);
		Testplan.accessTestplan().selectoptionfromDropDown("Planner/TestPlanSettings/VerificationSettings");
		Browser.getBrowserInstance().delay(5);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+File.separator+"batonDump"+File.separator+"WordList"+File.separator+"bigfile.txt";
		TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
		int  flag = SuiteUtility.accessSuiteUtility().verifyToastContent("bigfile.txt is not a valid XML file");		
		TLM.accessTLM().addReport("[Report : TP_J_0211] : Error : Txt File can't be imported ",1, "EQ",flag ,1);
		String PathafterQuadPathForTestPlan = File.separator+"batonDump"+File.separator+"Testplan"+File.separator+"DefaultTestPlan"+File.separator;
		FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+"AllFormatTestPlan.xml";
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Import Verification Settings");
		TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
		WebElement popup1 = SuiteUtility.accessSuiteUtility().getBatonPopupNew();
		Browser.getBrowserInstance().delay(2);
		flag =0;
		for(WebElement elem : ElementParser.accessParser().getListOfElements("li", popup1)) {
			System.out.println(elem.getText());
			if(elem.getText().contains("Error: Invalid element testplan found. Document root tag must be instructions")) {		
				flag =1;
				break;
			}
		}
		TLM.accessTLM().addReport("[Report : TP_J_0212] : Correct message is displayed.{ Error: Invalid element 'testplan' found.  Document root tag must be instructions }  ", 1, "EQ", flag, 1);
}
	/*******************
	 * Clean the State *
	 *******************/
	  public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0211, TP_J_0212 ..... ",1); 		 
     }
}