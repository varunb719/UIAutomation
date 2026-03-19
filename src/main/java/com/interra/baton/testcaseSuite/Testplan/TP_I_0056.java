package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_I_0056 {

	public HashMap<String, String> attributeMap;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify new check Essence File Size is added under IMF/CPL");
		attributeMap.put("JIRA_ID", "BTN-32397");
		attributeMap.put("TESTCASE_ID", "TP_I_0056");
		attributeMap.put("SVN_REVISION", "92964");
		attributeMap.put("PRIORITY", "2");
	}
	public TP_I_0056(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	
	public final void  executeTestcase() throws XmlRpcException{
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_I_0056 ]",1);
		/*** Open created test plan ***/
		Testplan.accessTestplan().importTestplan("TP_I_0056.xml");
		Testplan.accessTestplan().openTestplan("TP_I_0056");
		Testplan.accessTestplan().selectTestplanSection("Container Description");
		Testplan.accessTestplan().ClickOnTestPlanCheck("Essence File Size");
		String Xpath = "//td[contains(text(),'Essence File Size')]//following::span[text()='---']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[ Report ]: Verify new check Essence File Size is added under IMF/CPL", 1, "EQ", ele.isDisplayed()?1:0, 1);
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_I_0056", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_I_0056");
	}
}
