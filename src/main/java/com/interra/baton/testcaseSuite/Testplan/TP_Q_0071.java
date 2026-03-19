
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


public class TP_Q_0071 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that VAST specific section is added in testplan->Sections in container formats with its related checks and working properly.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0071");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0071(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0071", 1);
		int flag =0;

		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Specific");
		TestplanNew.accessTestplanNew().expandSectionTemplate("container");
		TestplanNew.accessTestplanNew().openSectionTemplate("VAST");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("SAMPLE_SECTION"));
		TLM.accessTLM().addReport("User is able to edit", 1, "EQ",SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit"), 1);	
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().openSectionTemplate("VAST");
		Browser.getBrowserInstance().delay(1);
		if(TestplanNew.accessTestplanNew().getTestPlanActionElement("Sample Section", "exporttp").isDisplayed())
			TLM.accessTLM().addReport("User is able to export", 1, "EQ",1, 1);
		else
			TLM.accessTLM().addReport("User is able to export", 1, "EQ",0, 1);
		TestplanNew.accessTestplanNew().clickOnButtonWithText("Create");
		WebElement elm = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//*[text()='Name:']//following::input[@id='createSectionName']"));
		if(elm.isDisplayed())
			TLM.accessTLM().addReport("User is able to create", 1, "EQ",1, 1);
		else
			TLM.accessTLM().addReport("User is able to create", 1, "EQ",0, 1);
		elm.sendKeys("newsection");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OK");
		TLM.accessTLM().addReport("User is able to delete", 1, "EQ",WebUtility.accessWebUtility().
				clickElement(TestplanNew.accessTestplanNew().getTestPlanActionElement("newsection", "deletetemplate")), 1);		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("OK");
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0071", 1);
	}
}
