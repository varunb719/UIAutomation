package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1122 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	int flag = 0;
	int chkFlg = 0;
	private XmlRpcClient AdminBaton;
	
	int featureFlg;
	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that user is not able to give value greater than related setting \"Bytes to Ignore\" for check \"DolbyE Start Offset\".");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1122");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1122(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}


	/************************
	 * Execute the Testcase
	 * Garima
	 *           *
	 ************************/
	public final void executeTestcase(){
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1122", 1);
		
		TLM.accessTLM().addReport("Copy Test Plan : Audio Test plan " , 1);
		TestplanNew.accessTestplanNew().copyTestplan("Audio Test Plan", "TP_A_1122", "OK");
		
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport("Open Test Plan : Audio Test plan " , 1);		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_1122");
		Browser.getBrowserInstance().delay(5);
		TLM.accessTLM().addReport("Open Section DolbyE Audio " , 1);		
		TestplanNew.accessTestplanNew().openSectionTemplate("Audio");
		TestplanNew.accessTestplanNew().selectTestplanSection("DolbyE Audio");
		
		TLM.accessTLM().addReport("Set Check for Feature DolbyE Audio " , 1);
		TestplanNew.accessTestplanNew().setCheckForFeature("DolbyEStartOffset");
				
		TLM.accessTLM().addReport("Set Text for DolbyEStartOffset  " , 1);		
		WebElement SC1 = TestplanNew.accessTestplanNew().getRestrictionElementByName("DolbyEStartOffset", 0);
		WebUtility.accessWebUtility().setElementText(SC1, "119000");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		if(SuiteUtility.accessSuiteUtility().getBatonPopupNew().getText().contains("Value of check DolbyE Start Offset should be less than setting Bytes to Ignore"))
			flag++;
		TLM.accessTLM().addReport("TESTPLAN ERROR IS SHOWING ", 1, "EQ", flag,1);
		
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1122", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1122");
		
	}

}
