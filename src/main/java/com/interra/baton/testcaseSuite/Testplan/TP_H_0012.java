package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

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


public class TP_H_0012 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that, 'data format' check label and setting is updated in testplan flat view.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_H_0012");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_H_0012(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_H_0012", 1);
		int flag =0;

		TestplanNew.accessTestplanNew().openTestplan("MP4 Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("MP4");
		TestplanNew.accessTestplanNew().setCheckForFeature("DataFormat");
		
		WebElement elem = TestplanNew.accessTestplanNew().getTestPlanCheckFields("format").get(0);
		
		TLM.accessTLM().addReport("Setting format value in field", 1, "EQ", 1, 
				WebUtility.accessWebUtility().setElementText(elem, "mx5n"));
		
		
		TLM.accessTLM().addReport("Expanding dropdown", 1, "EQ",1,
		TestplanNew.accessTestplanNew().expandDropdownAfterTextInThirdPane("Data Format"));

		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Present");
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TLM.accessTLM().addReport("Opening flat view for the test plan", 1, "EQ",1, 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("FLAT_VIEW")));
		
		WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EXPAND_ALL"));
		
		String bodycontents  = Browser.getBrowserInstance().getDriverInstance().findElement(By.tagName("body")).getText();
		
		if(bodycontents.contains("Data Format Report as Serious if  Data Format is in\nFormat Presence\nmx5n Present"))
			flag=1;
		
		
		TLM.accessTLM().addReport("The format mx5n verified as Present in the page in flat view.", 1, "EQ", 1, flag);
		
				
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_H_0012", 1);
	}
}
