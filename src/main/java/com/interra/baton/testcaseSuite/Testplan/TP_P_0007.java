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

public class TP_P_0007 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that if user Add/delete Mutliple restrictions than logs are properly reported in testplan Audit logs.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_P_0007");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0007(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0007", 1);
		int flag =0;

		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
				
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
		Browser.getBrowserInstance().delay(1);
		TLM.accessTLM().addReport("Checking Pixelation ", 1, "EQ",
		TestplanNew.accessTestplanNew().setCheckForFeature("Pixelation"),1);
		Browser.getBrowserInstance().delay(1);
		
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getRestrictionElementByName("Pixelation Level(0 - 100)"),"30");
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanNew.accessTestplanNew().getRestrictionElementByName("Maximum Percentage"),"10");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
	
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Audit Logs", 0);
		Browser.getBrowserInstance().delay(1);
		
		
		if(TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Component restriction changed from v > 30 to v > 10: Video Quality > Video Quality > Pixelation > 0 (item index) > persists") &&
			TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Component restriction changed from v > 40 to v > 30: Video Quality > Video Quality > Pixelation > 0 (item index) > Pixelation Level")
				)
			flag++;
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs being updated for change in restrictions ", 1, "EQ", flag,1);	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0007.",1); 

	}
}
