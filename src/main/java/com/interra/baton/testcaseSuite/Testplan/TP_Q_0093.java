
package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileWriter;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.Vector;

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


public class TP_Q_0093 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that on Import testplan Package Bitrate check is properly displayed in testplan.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0093");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0093(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0086", 1);
		int flag =0;

		Testplan.accessTestplan().importTestplan("TP_AllFormat_7_3.xml");
		TestplanNew.accessTestplanNew().openTestplan("TP_AllFormat_7_3");
		Browser.getBrowserInstance().delay(3);
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("PackageBitrate");
		
		WebElement el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Bitrate is");
		WebUtilityNew.accessWebUtilityNew().setElementText(el, "300");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Bitrate is", 1);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("not equal to");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Bitrate is", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Kbps");
				
		el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Package Bitrate"); 
		
		if(el!=null)
			flag++;
		
		TLM.accessTLM().addReport("TP_Q_0093 : Package bitrate verified on import of testplan from 7.3.", 1, "EQ",flag, 1);		
	}
	
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0093", 1);
	}
}
