package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0080 {
	
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "To verify that user is able to check the check box “Override Audio Level”, while creating the test plan from Built in Test Plans");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0080");
		attributeMap.put("SVN_REVISION", "89677");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0080(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0080 ]",1);		
		int flag =0;
		Navigator.navigateTo("Test Plans");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("BUILT_IN_BUTTON"));
		WebElement webelementpop = SuiteUtility.accessSuiteUtility().getBatonPopup();
		for(WebElement elem : ElementParser.accessParser().getListOfElements("option", webelementpop)){
			if(elem.getText().equals("50")){
				WebUtility.accessWebUtility().clickElement(elem);
				break;
			}
		}
//		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDisplayedInputBeforeText("ARD_ZDF_HDF 1a and 1b-v1.1"));
		SuiteUtility.accessSuiteUtility().clickOnTdWithText("ARD_ZDF_HDF 1a and 1b-v1.1");
	
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("nextButton");
		
		if(1==WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("OVERRIDE_AUDIO_LEVEL_CHKBOX")))
			flag++;
		
		TLM.accessTLM().addReport("Able to click on the checkbox while creating a new test plan from existing templates! ", 1, "EQ", 1, flag);
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("nextButton");
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("nextButton");
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("nextButton");
		
		SuiteUtility.accessSuiteUtility().verifyToastContent("created successfully");
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0080", 1);
	}
}
