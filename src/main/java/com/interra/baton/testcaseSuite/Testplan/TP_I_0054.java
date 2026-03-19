package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_I_0054 {

	public HashMap<String, String> attributeMap;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on importing testplan ITU-R BT.1702 2018 (v1.0) is by default in PSE guidelines");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_I_0054");
		attributeMap.put("SVN_REVISION", "89691");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_I_0054(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
		/***   Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_I_0054 ]",1);		
		/***   Remove & Import Test Plan   ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(10);
		/***   Validation Report Caution as (Warning) Radio Button  ***/
		String Xpath = "//*[normalize-space(text())='Report Caution as']//following::input[@data-dojo-attach-point='AsWarning']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Validation Point ]: Report Caution as (Warning) Radio Button is Enable", 1, "EQ", ele.isSelected() ? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_I_0054", 1);
	}
}
