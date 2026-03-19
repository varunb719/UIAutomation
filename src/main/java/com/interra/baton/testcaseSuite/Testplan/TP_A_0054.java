package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;

import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
public class TP_A_0054 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify the error message if users sends the testplan PDF without giving any mail ID.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_A_0054");
		attributeMap.put("SVN_REVISION","<63489>");	
	}
	public TP_A_0054(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase 
 * @throws XmlRpcException *
 ************************/
	public final void executeTestcase() throws XmlRpcException {
//		Copy any built in testplan 
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0054.",1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		TestplanNew.accessTestplanNew().testplanSettingsSection("Video Test Plan","Actions",1);
		objBrowser.delay(2);
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Send Test Plan PDF");
		//SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Send");
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Send");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Please enter a valid E-mail id");
	}
	  public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_0054 ..... ",1); 
     }
}