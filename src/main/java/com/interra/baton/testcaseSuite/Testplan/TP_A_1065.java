package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1065 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "verify that only integer and positive value is allowed in tolerance");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1065");
		attributeMap.put("SVN_REVISION", "89677");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1065(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1065 ]",1);	
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Black Frames");
		String Xpath = "//input[@name='Black Frames']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Enabling Check Corresponds to Black Frames ", 1, "EQ", WebUtility.accessWebUtility().clickElement(ele), 1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(1.5);
		TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("SelectiveAnalysis", 1);
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("Clicking on Partial Quality analysis " , 1, "EQ", 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("RADIO_PARTIALQUALITYANALYSIS_DIV")),1);
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Start Time", "10");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("End Time", "20");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Tolerance", "10");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Xpath = "//span[text()='Tolerance']//following::input[@title='Tolerance']";
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Validation Point ] Positive Value is saved in Tolerance Attribute ",1,"EQ", ele.getAttribute("value").equals("10") ? 1 : 0, 1); 
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1065", 1);
	}
}