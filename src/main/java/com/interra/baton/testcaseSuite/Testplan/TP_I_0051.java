package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_I_0051 {
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify Maximum True Peak Level Timecode is reported when \"Log\" is enabled for imported testplan from previous version.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_I_0051");
		attributeMap.put("SVN_REVISION", "89688");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_I_0051(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	   /***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_I_0051 ]",1);		
		/***     Remove & Import Test Plan    ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("Global Test Plan");
		Testplan.accessTestplan().openTestplan("Global Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		/***  Validating PSE guidelines By default selected Value ( Should be ITU-R BT.1702 2018 (v1.0) )  ***/
		Browser.getBrowserInstance().delay(10);
		String Xpath = "//*[normalize-space(text())='PSE Guidelines']//following::span[text()='ITU-R BT.1702 2018 (v1.0)']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Validation Point ]: ITU-R BT.1702 2018 (v1.0) is by default in PSE guidelines",1, "EQ", ele.isDisplayed() ? 1 : 0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_I_0051", 1);
	}
}
