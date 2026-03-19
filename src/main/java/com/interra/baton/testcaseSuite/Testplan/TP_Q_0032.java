
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0032 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that correct error is reported if user clicks on upload without selecting any file."
				+ "Verify that correct error is reported if user uploads any other format file except csv.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0032, TP_Q_0033");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0032(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0032", 1);
		int flag =0;

		String PathafterQuadPathForTestPlan;
		if(SuiteUtility.accessSuiteUtility().getMachinePlatform().equals("Win")){
			PathafterQuadPathForTestPlan = "batonDump\\Testplan\\";
		}
		else{
			PathafterQuadPathForTestPlan = "batonDump/Testplan/";
		}
		
		String FilePath =SuiteUtility.accessSuiteUtility().getLocalDumpPath()+PathafterQuadPathForTestPlan+"Flashy.xml";
		
		Browser.getBrowserInstance().delay(5);
		Navigator.navigateTo("Vendor Database");
		//SuiteUtility.accessSuiteUtility().clickOnBottomButtonWithLabel("Upload CSV File");
		WebUtility.accessWebUtility().selectFormButton(null, "Upload CSV File");
		TLM.accessTLM().addReport("Toast verification for TP_Q_0032 follows. ", 1);
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Upload");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Please upload a file.");
		try{CommonUtility.getElement("TOAST_CONTENTS").click();}catch(Exception e){}
		
		Browser.getBrowserInstance().delay(2);
		TestplanOR.getElement("CHOOSEFILES_VENDORFILES").sendKeys(FilePath);
		TLM.accessTLM().addReport("Toast verification for TP_Q_0033 follows. ", 1);
		Browser.getBrowserInstance().delay(2);
		WebUtilityNew.accessWebUtilityNew().clickOnLink("Upload");
		SuiteUtility.accessSuiteUtility().verifyToastContent("Flashy.xml is not a valid CSV file.");	
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0032", 1);
	}
}
