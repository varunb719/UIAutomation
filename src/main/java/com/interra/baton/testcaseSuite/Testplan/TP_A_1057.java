package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1057 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Error free segments within error span allowed check is not shown by default");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1057");
		attributeMap.put("SVN_REVISION", "89774");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1057(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/***  Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1057 ]",1);	

		/*** Open Baton Settings by URL : [ http://localhost:8080/Baton/@@settings.html ]  ***/
		WebUtility.accessWebUtility().navigateToBatonSettingByURL();
//		try{
//			Home.accessHome().batonLogin("admin","admin",1);
//		}
//		catch(Exception e){
//			System.out.println("Alreay baton is logout");
//		}
//		Browser.getBrowserInstance().delay(3);

		/*** Disabling check in Baton Setting Page,  Corresponding to:  [ Hide 'Error free segments within error span allowed' setting in test plans ] Check***/
		//String Xpath = "//label[@for='id_hide_components_in_test_plan']";
		String Xpath = "//input[@name='hide_components_in_test_plan']";
		
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, 0);
		Xpath = "//input[@name='saveSettings']";
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		/*** Clicking on Save Button on Baton Setting Page ***/
		ele.click();
		/***   Jump to Planner Tab   ***/
		WebUtility.accessWebUtility().navigateToPlannerByURL();
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
//		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		/*** Open Related Settings  ***/
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(10);
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Error free segments within error span allowed')]"));
//		WebElement elem = SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Error free segments within error span allowed");
		
		int flag = 0;
		if(elem.isDisplayed())
			flag++;
		TLM.accessTLM().addReport("[ Validation Point ]: Error free segments within error span allowed check should be shown", 1, "EQ",flag, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1057", 1);
	}
}