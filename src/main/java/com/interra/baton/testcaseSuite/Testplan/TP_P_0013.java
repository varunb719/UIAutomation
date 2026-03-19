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
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.Home;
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

public class TP_P_0013 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in Testplan Audit logs able to Advanced search Modified By (admin, planner, new user).");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_P_0013");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0013(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0013", 1);
		int flag =0;
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(1);
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("planner", "planner", 1);
			
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().setCheckForFeature("AverageLevel");	
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Home.accessHome().batonLogout(1);
		Home.accessHome().batonLogin("admin", "admin", 1);
		
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().setCheckForFeature("Defective Pixel");	
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Audit Logs", 0);
		
		Browser.getBrowserInstance().delay(2);
		int result = WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("ADVANCED_SEARCH_EXPAND"));
		TLM.accessTLM().addReport("Expanding advanced search ", 1, "EQ", result,1);
		
		Browser.getBrowserInstance().delay(1);
		result= SuiteUtility.accessSuiteUtility().expandDropdownForLabel("Modified By:");
		TLM.accessTLM().addReport("Expanding modified by. ", 1, "EQ", result,1);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("Test Plan Manager");
		Browser.getBrowserInstance().delay(2);
		result = WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("ADVANCED_SEARCHBUTTON"));
		TLM.accessTLM().addReport("Clicking on search ", 1, "EQ", result,1);
		
		Browser.getBrowserInstance().delay(1);
		System.out.println(TestplanOR.getElement("ALL_AUDIT_LOGS").getText());
		if(TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item variant check enabled: Audio Quality > Audio Quality > Level > Average Level") &&
			!TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item check enabled: Video Quality > Video Quality > Defective Pixel"))
			flag++;
		
		TLM.accessTLM().addReport("TP_P_0013 Verification of tab Audit Logs being updated  for Advanced search Modified By (admin, planner, new user). FLAG ="+ flag, 1, "EQ", flag,1);	
	
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0013.",1); 
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
	}
}
