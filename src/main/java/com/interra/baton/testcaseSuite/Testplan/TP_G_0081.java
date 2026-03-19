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

public class TP_G_0081 {
	WebDriverWait wait = new WebDriverWait(Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(10));
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "To verfy the user is not able to access the checkbox “Override Audio Level” while selecting the Test Plan level as Eyeball");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0081");
		attributeMap.put("SVN_REVISION", "89677");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0081(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0081 ]",1);		
		int flag =0;
		Navigator.navigateTo("Test Plans");
		SuiteUtility.accessSuiteUtility().clickOnButtonWithDOJO("createTestPlanButton");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FROM_SCRATCH_BUTTON"));

		Select sel = new Select(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//select[@data-dojo-attach-point='levelSelect']")));
		sel.selectByVisibleText("0 (Only Eyeball)");
		
		WebElement el = TestplanOR.getElement("OVERRIDE_AUDIO_LEVEL_CHKBOX");
		if(null!=el.getAttribute("disabled"))
			flag++;
		
		TLM.accessTLM().addReport("Able to not click on the checkbox while creating a new test plan from scratch with Eyeball only! ", 1, "EQ", 1, flag);
		
		SuiteUtility.accessSuiteUtility().closeBatonPopupNew();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0081", 1);
	}
}
