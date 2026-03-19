package com.interra.baton.testcaseSuite.Testplan;
import java.time.Duration;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_G_0082 {
	WebDriverWait wait = new WebDriverWait(Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(10));
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "To verify that verify that user is able select Override audio level checks in tesplans with various audio levels");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0082");
		attributeMap.put("SVN_REVISION", "89677");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0082(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0082 ]",1);		
		int flag =0;
		Navigator.navigateTo("Test Plans");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FROM_SCRATCH_BUTTON"));

		
		if(1==WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("OVERRIDE_AUDIO_LEVEL_CHKBOX")))
			flag++;
		
		TLM.accessTLM().addReport("CLICKED ON CHECKBOX TO OVERRIDE AUDIO LEVEL ", 1, "EQ", 1, flag);
		
		//validation of all 3 options being available
		Select sel = new Select(TestplanOR.getElement("AUDIO_QUALITY_LEVEL_DROPDOWN"));
		sel.selectByVisibleText("High Quality");
		sel.selectByVisibleText("Medium Quality");
		sel.selectByVisibleText("Low Quality");
		
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("nextButton");
		WebUtilityNew.accessWebUtilityNew().clickElement(SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Containers"));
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
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0082", 1);
	}
}
