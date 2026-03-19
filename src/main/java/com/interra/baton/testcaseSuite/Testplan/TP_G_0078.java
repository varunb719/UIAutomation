package com.interra.baton.testcaseSuite.Testplan;
import java.time.Duration;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0078 {
	WebDriverWait wait = new WebDriverWait(Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(10));
    	
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that ITU-R BT.1702 2018 (v1.0) is selected by default on creating new testplan");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0078");
		attributeMap.put("SVN_REVISION", "89677");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_G_0078(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	    /***   Start Here   ***/
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_G_0078 ]",1);		
		/***  Open Test Plan  ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_AllFormatTestPlan1");
		Testplan.accessTestplan().openTestplan("TP_A_AllFormatTestPlan1");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Testplan.accessTestplan().ClickOnTestPlanCheck("PSE Video Flash");
		TestplanNew.accessTestplanNew().setCheckForFeature("Flashy Video");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(10);
		String Xpath = "//*[normalize-space(text())='PSE Guidelines']//following::span[contains(text(),'ITU-R BT.1702 2018 (v1.0)')]";
		wait.until(ExpectedConditions.elementToBeClickable(By.xpath(Xpath)));
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[Validation Point ]: ITU-R BT.1702 2018 (v1.0) should be selected By default in Pse Guidelines", 1, "EQ", ele.isDisplayed()?1:0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0078", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_AllFormatTestPlan1");
	}
}
