package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1063 {
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Half Flash Detection is present and disable by default.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_A_1063");
		attributeMap.put("SVN_REVISION", "89651");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_A_1063(Browser browser){
		initializeTestcase();	
		TLM.accessTLM().setAttributes(attributeMap);
	}
		/***    Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_A_1063 ]",1);		
		/*** Open Test Plan  ***/
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		/***  Validating Report Caution as radio Button ( Warning Should be enabled) ***/
		String Xpath = "//*[normalize-space(text())='Half Flash Detection']//following::input[@name='HalfFlashDetection']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Validation Point ]: Half Flash Detection Check Box is disable" ,1,"EQ",ele.isSelected() ? 1 : 0, 0);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_A_1063", 1);
	}
}
