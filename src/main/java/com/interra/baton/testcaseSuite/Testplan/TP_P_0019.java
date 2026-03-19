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

public class TP_P_0019 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in testplan Audit logs able to search component name.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_P_0019");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0019(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0019", 1);
		int flag =0;
		int result =0;
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
				
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("LoudnessMismatchInTracks");
		TestplanNew.accessTestplanNew().setLogForFeature("LoudnessMismatchInTracks");
		TestplanNew.accessTestplanNew().setTestPlanCheckValue("AllowedMismatch", "3.6");
		
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
	
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Audit Logs", 0);
		Browser.getBrowserInstance().delay(2);
		
		result = WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("ADVANCED_SEARCH_EXPAND"));
		TLM.accessTLM().addReport("Expanding advanced search ", 1, "EQ", result,1);
		
		result= WebUtilityNew.accessWebUtilityNew().setElementText((TestplanSettingsOR.getElement("ADVANCED_SEARCH_COMPONENTNAME")),"Mismatch");
		TLM.accessTLM().addReport("Setting value for component name. ", 1, "EQ", result,1);
		
		TestplanSettingsOR.getElement("ADVANCED_SEARCH_COMPONENTNAME").sendKeys(Keys.ENTER);
		
		Browser.getBrowserInstance().delay(1);
		result = WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("ADVANCED_SEARCHBUTTON"));
		TLM.accessTLM().addReport("Clicking on search ", 1, "EQ", result,1);
		
		Browser.getBrowserInstance().delay(1);
		System.out.println(TestplanOR.getElement("ALL_AUDIT_LOGS").getText());
		// As  per 9x only mismatch will also search 
		if(TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item check enabled: Container Description > Container > Loudness Mismatch in Audio Tracks") &&
			TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item log enabled: Container Description > Container > Loudness Mismatch in Audio Tracks") &&
			TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Component restriction changed from (v > 2.0) to (v > 3.6): Container Description > Container > Loudness Mismatch in Audio Tracks > 0 (item index) > Mismatch"))
			flag++;
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs being updated for advanced search using component name ", 1, "EQ", flag,1);	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0019.",1); 

	}
}
