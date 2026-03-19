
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


public class TP_Q_0072 {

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
//				+ "Verify that error message will show on saving '-5' value in “Select maximum number of Attempts to be shown for VAST” under any Report template.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0072");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0072(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0072", 1);
		int flag =0;

		Navigator.navigateTo("Report Templates");
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Baton Default Report");
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Edit");	
		WebElement elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Select maximum number of Attempts to be shown for VAST");
		WebUtilityNew.accessWebUtilityNew().setElementText(elem, "0");
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");		
		TLM.accessTLM().addReport("TP_Q_0072 : VERIFICATION OF ERROR MESSAGE ON ENTERING 0 IN MAX REATTMEPTS FOR VAST.", 1, "EQ",SuiteUtility.accessSuiteUtility().verifyToastContent("Invalid input for Attempt number. Template could not be saved."), 1);		
	
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PDF Options");
//		elem = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Select maximum number of Attempts to be shown for VAST.");
//		WebUtilityNew.accessWebUtilityNew().setElementText(elem, "0");
//		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");		
//		TLM.accessTLM().addReport("TP_Q_0073 : VERIFICATION OF ERROR MESSAGE ON ENTERING -5 IN MAX REATTMEPTS FOR VAST.", 1, "EQ",SuiteUtility.accessSuiteUtility().verifyToastContent("Invalid input for Attempt number. Template could not be saved."), 1);		
//	
	
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0072", 1);
	}
}
