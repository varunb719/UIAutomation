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

public class TP_P_0005 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that changes done in Testplan settings are reported properly in testplan Audit logs.");
		attributeMap.put("JIRA_ID", "BTN-30803");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_P_0005");
		attributeMap.put("SVN_REVISION", "74176");
	}

	public TP_P_0005(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_P_0005", 1);
		int flag =0;

		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().openTestplan("AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");
//		TestplanNew.accessTestplanNew().setCheckForFeature("Black Bars");
		TestplanNew.accessTestplanNew().setCheckForFeature("Configuration");
		TestplanNew.accessTestplanNew().setCheckForFeature("Width");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Common settings");

		
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("SelectiveAnalysis", 1);
		
		Browser.getBrowserInstance().delay(3);
		TLM.accessTLM().addReport("Clicking on Partial Quality analysis " , 1, "EQ", 
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanSettingsOR.getElement("RADIO_PARTIALQUALITYANALYSIS_DIV")),1);
		
		Browser.getBrowserInstance().delay(1);
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("Start Time", "00:00:00:010");
		SuiteUtility.accessSuiteUtility().setTextInFieldAfterLabel("End Time", "00:00:00:020");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		Browser.getBrowserInstance().delay(1.5);
		TestplanNew.accessTestplanNew().setTestPlanLevel("2 (Full Parsing)");
		Browser.getBrowserInstance().delay(1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		
		TestplanNew.accessTestplanNew().testplanSettingsSection("AllFormatTestPlan", "Audit Logs", 0);
		String logs = TestplanOR.getElement("ALL_AUDIT_LOGS").getText();
		System.out.println(logs);
//		if(logs.contains("Level changed from 3 to 2") && logs.contains("Instruction component restriction changed from {} to {\"mode\":\"partial-quality-analysis\",\"restriction\":{\"checks\":[{\"check\":\"Black Bars\",\"from\":{\"value\":10,\"restriction\":\"10ms\"},\"to\":{\"value\":20,\"restriction\":\"20ms\"},\"tolerance\":\"0\"}],\"UseRelativeTimecode\":false}}: Selective Analysis > Selective Analysis"))
		if(logs.contains("Level changed from 3 (Full Decoding) to 2 (Full Parsing)") && logs.contains("Instruction component restriction changed from {} to {\"mode\":\"partial-quality-analysis\",\"restriction\":{\"checks\":[{\"check\":\"Black Bars\",\"from\":{\"value\":10,\"restriction\":\"00:00:00:010\",\"unit\":\"hh:mm:ss:msec\"},\"fromUnit\":\"hh:mm:ss:msec\",\"to\":{\"value\":20,\"restriction\":\"00:00:00:020\",\"unit\":\"hh:mm:ss:msec\"},\"toUnit\":\"hh:mm:ss:msec\",\"tolerance\":\"0\"}]}}: Selective Analysis > Selective Analysis"))

			flag++;
		
		
		TLM.accessTLM().addReport("Verification of tab Audit Logs being updated ", 1, "EQ", flag,1);
		
		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState(){
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_P_0005.",1); 

	}
}
