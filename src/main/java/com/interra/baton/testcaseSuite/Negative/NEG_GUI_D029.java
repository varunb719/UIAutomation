package com.interra.baton.testcaseSuite.Negative;

import java.util.HashMap;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class NEG_GUI_D029 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Baton does not send the PDF report and prompt proper error message if user gives wrong email Ids.>");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "NEG_GUI_D029");
		attributeMap.put("SVN_REVISION", "<71847>");
	}

	public NEG_GUI_D029(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {

		TLM.accessTLM().addReport(" [ MESS | executeTestcase ] : Execution initiated for NEG_GUI_D029..... ", 1);
		String testPlanName = "Global Test Plan";
		Testplan.accessTestplan().testplanSettingsSection(testPlanName,"Actions",1);
		TLM.accessTLM().addReport(" [ API | selectTestplanAction ] : selectTestplanAction API is called sucessfully............ ",1);
		Browser.getBrowserInstance().delay(5);
		ElementParser elementparser = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTION_FORM");
		WebElement wb = elementparser.getElementObj();
		for (WebElement tableElem : ElementParser.accessParser().getListOfElements("a", wb)){
			if(tableElem.getText().equals("Send Test Plan PDF")){
				WebUtility.accessWebUtility().clickElement(tableElem);
				break;
			}
		}
		WebElement elem =  SuiteUtility.accessSuiteUtility().getBatonPopup("Send PDF of Test Plan");
		WebUtility.accessWebUtility().editFormElementForLabel(elem,"Send to", "Edit","noida.interrasystems.com", "Forward");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Send");
		Browser.getBrowserInstance().delay(3);
		int flag  = SuiteUtility.accessSuiteUtility().verifyToastContent("Please enter a valid E-mail id");
		String msgDeleteALLTemplate = null;
	    msgDeleteALLTemplate = SuiteUtility.accessSuiteUtility().getToasterMessage();
		TLM.accessTLM().addReport("[ REPORT | Negative ] : Baton application should not allow the user to Send PDF when Mail Id Is wrong...", 1, "EQ", flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for NEG_GUI_D029 ..... ",1); 
	}
}