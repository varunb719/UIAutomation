
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0062 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that “Rotation count for Rotating Creatives” should be inherit state if user create a testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0062");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0062(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0062", 1);
		int flag =0;
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		Browser.getBrowserInstance().delay(5);
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("VAST settings");
	
		Browser.getBrowserInstance().delay(5);
		WebElement elem = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Rotation count for Rotating Creatives");
		if(elem.getAttribute("value").equals("10"))
			flag++;
		Browser.getBrowserInstance().delay(2);
		String Xpath = "//span[text()='Rotation count for Rotating Creatives']//following::span[1]";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
//		elem =  SuiteUtility.accessSuiteUtility().getDropdownAfterText("Rotation count for Rotating Creatives", 1);
		if(elem.getText().contains("Inherit"))
			flag++;
		
		
		TLM.accessTLM().addReport("TP_Q_0062 : VERIFICATION OF CORRECT DEFAULT VALUES.", 1, "EQ", flag, 2);		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0062", 1);
	}
}
