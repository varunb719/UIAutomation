package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.junit.runners.Suite;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0188 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that import the testplan with override �Check enabled but not performed� in another Baton.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0188");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_J_0188(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_J_0188", 1);
		int flag =0;
		int result =0;
		Testplan.accessTestplan().importTestplan("TP_J_0188.xml");
				
		TestplanNew.accessTestplanNew().openTestplan("TP_J_0188");
	
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");
		Browser.getBrowserInstance().delay(1);
		
		String xpath = "//tr[@nameofnode='Errors']//span[@role='option']";
		if(objBrowser.getDriverInstance().findElement(By.xpath(xpath)).getText().equals("Override"))
			flag++;
		System.out.println(" >>> "+flag);
		xpath = "//tr[@nameofnode='CheckNotPerformed']//span[@role='option']";
		if(objBrowser.getDriverInstance().findElement(By.xpath(xpath)).getText().equals("Error"))
			flag++;
		
		
		TLM.accessTLM().addReport("Verification of retention of values in field Check enabled but not performed after tp import ", 1, "EQ", flag,2);	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0188.",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0188");

	}
}
