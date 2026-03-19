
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


public class TP_Q_0080 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to copy check in testplan from VAST sections");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0080");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0080(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0080", 1);
		int flag =0;

		Navigator.navigateTo("Sections");
		TestplanNew.accessTestplanNew().expandSectionTemplate("Format Specific");
		TestplanNew.accessTestplanNew().expandSectionTemplate("container");
		TestplanNew.accessTestplanNew().ClickOnSection("VAST");
		
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Sample Section");
		Browser.getBrowserInstance().delay(5);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Edit");
		
		TestplanNew.accessTestplanNew().setLogForFeature("AdDetail");
		TestplanNew.accessTestplanNew().setLogForFeature("CreativeDetail");
		TestplanNew.accessTestplanNew().setLogForFeature("CreativeType");
		TestplanNew.accessTestplanNew().setCheckForFeature("CreativeType");
		TestplanNew.accessTestplanNew().setLogForFeature("ImpressionCount");
		TestplanNew.accessTestplanNew().setCheckForFeature("ImpressionCount");
		TestplanNew.accessTestplanNew().setLogForFeature("VASTVersion");
		TestplanNew.accessTestplanNew().setCheckForFeature("VASTVersion");
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
//		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getDisplayedElement("SAVE_CHANGES_SECTION"));
		
		TLM.accessTLM().addReport("SAVED VALUE OF SECTION AFTER ENABLING THE CHECK", 1);
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		Browser.getBrowserInstance().delay(10);
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("COPY_FROM_BUTTON"));
		
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Sample Section");
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Copy");
//		Testplan.accessTestplan(
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
//		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		Browser.getBrowserInstance().delay(10);
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("VAST");
		
		flag = TestplanNew.accessTestplanNew().getLogState("AdDetail");
		flag += TestplanNew.accessTestplanNew().getLogState("CreativeDetail");
		flag += TestplanNew.accessTestplanNew().getLogState("CreativeType");
		flag += TestplanNew.accessTestplanNew().getCheckState("CreativeType");
		flag += TestplanNew.accessTestplanNew().getLogState("ImpressionCount");
		flag += TestplanNew.accessTestplanNew().getCheckState("ImpressionCount");
		flag += TestplanNew.accessTestplanNew().getLogState("VASTVersion");
		flag += TestplanNew.accessTestplanNew().getCheckState("VASTVersion");		
		

		TLM.accessTLM().addReport("TP_Q_0080 : VERIFICATION OF LOGS AND CHECKS BEING COPIED FROM SAMPLE SECTION.", 1, "EQ",flag,8);		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0080", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
	
	}
}
