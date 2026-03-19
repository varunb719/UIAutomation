package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1061 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that two options are provided on reporting Caution (Warning and Error Severity ) and default state on new test plan is warning.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1061");
		attributeMap.put("SVN_REVISION", "89633");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1061(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/***   Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1061 ]",1);		
		/***     Open Test Plan   ***/
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		/***  Validating Report Caution as radio Button ( Warning Should be enabled)  ***/
		String Xpath = "//*[normalize-space(text())='Report Caution as']//following::input[@data-dojo-attach-point='AsWarning']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Validation Point ]: Report Caution as (Warning) Radio Button is Enable" ,1,"EQ",ele.isSelected() ? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1061", 1);
	}
}
