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

public class TP_P_0010 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that changes done in Summary, description are reported properly in testplan Audit logs.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_P_0010");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0010(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0010", 1);
		int flag =0;

		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
				
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Description", 0);
		WebUtilityNew.accessWebUtilityNew().setElementText(TestplanSettingsOR.getElement("DESCRIPTION_SUMMARY"), "Video testplan");
		objBrowser.getDriverInstance().switchTo().frame("testPlanDescription_iframe");
		System.out.println("Switched to frame");
		
		TestplanOR.getElement("TESTPLAN_DESCRIPTION_COMMENTS").clear();
		TestplanOR.getElement("TESTPLAN_DESCRIPTION_COMMENTS").sendKeys("Support few MXF formats");
		Browser.getBrowserInstance().getDriverInstance().switchTo().defaultContent();
		System.out.println("Switched to default");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
	
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Audit Logs", 0);
		Browser.getBrowserInstance().delay(1);
		
		System.out.println(TestplanOR.getElement("ALL_AUDIT_LOGS").getText());
	
		if(TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Summary changed from \"All Format Test Plan\" to \"Video testplan\"") &&
			TestplanOR.getElement("ALL_AUDIT_LOGS").getText().contains("Description changed from \"All Format Test Plan\" to \"Support few MXF formats\""))
			flag++;
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs being updated for change in restrictions ", 1, "EQ", flag,1);	
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0010.",1); 

	}
}
