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

public class TP_P_0015 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that in testplan Audit logs able to select multiple Section Type.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_P_0015");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0015(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0015", 1);
		int flag =0;

		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
				
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		Browser.getBrowserInstance().delay(1);
				
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("Video Dropout");
		TestplanNew.accessTestplanNew().setCheckForFeature("Blockiness");
		
		TestplanNew.accessTestplanNew().selectTestplanSection("Audio Quality");
		TestplanNew.accessTestplanNew().setCheckForFeature("ARIB");
	
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Audit Logs", 0);
		Browser.getBrowserInstance().delay(2);
		
		int result = WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("ADVANCED_SEARCH_EXPAND"));
		TLM.accessTLM().addReport("Expanding advanced search ", 1, "EQ", result,1);
		
		Browser.getBrowserInstance().delay(1);
		result= SuiteUtility.accessSuiteUtility().expandDropdownForLabel("Section Type:");
		TLM.accessTLM().addReport("Expanding section types. ", 1, "EQ", result,1);

		TestplanNew.accessTestplanNew().selectCheckboxBeforeText("Audio Quality");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().selectCheckboxBeforeText("Video Quality");
		
		Browser.getBrowserInstance().delay(1);
		result = WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("ADVANCED_SEARCHBUTTON"));
		TLM.accessTLM().addReport("Clicked on search ", 1, "EQ", result,1);
		
		SuiteUtility.accessSuiteUtility().set200RowsPerPage();
		
		Browser.getBrowserInstance().delay(1);
		System.out.println(TestplanOR.getElement("ALL_AUDIT_LOGS").getText());
		if(TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item variant check enabled: Audio Quality > Audio Quality > Loudness > Loudness(ARIB)") &&
			TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item check enabled: Video Quality > Video Quality > Blockiness") &&
			TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Item check enabled: Video Quality > Video Quality > Dropout"))
			flag++;
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs being updated for all Video and Audio Quality checked ", 1, "EQ", flag,1);	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0015.",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("AllFormatTestPlan");
		
	}
}
