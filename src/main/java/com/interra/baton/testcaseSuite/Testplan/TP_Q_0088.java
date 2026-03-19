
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


public class TP_Q_0088 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that user is able to save Decimal value in Package bitrate"
				+ "Verify that user is able to save value in bps/kbps/mbps unit for Package bitrate.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "TP_Q_0088, TP_Q_0089");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0088(Browser browser) {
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

		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("PackageBitrate");
		
		WebElement el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Bitrate is");
		WebUtilityNew.accessWebUtilityNew().setElementText(el, "300.25");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Bitrate is", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Kbps");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
			
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("PackageBitrate");
		
		el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Bitrate is");
		
		System.out.println(el.getText());
		if(el.getAttribute("value").equals("300.25"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0088 : VERIFICATION OF BITRATE DECIMAL VALUE.", 1, "EQ",flag, 1);		
		
		
		// TP_Q_0089 starts here
		el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Bitrate is");
		WebUtilityNew.accessWebUtilityNew().setElementText(el, "300");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Bitrate is", 2);
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Mbps");
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Container Description");
		TestplanNew.accessTestplanNew().setCheckForFeature("PackageBitrate");
		
		el = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Bitrate is");
		
		System.out.println(el.getText());
		if(el.getAttribute("value").equals("300"))
			flag =1;
		
//		System.out.println(TestplanNew.accessTestplanNew().getDataAsStringInComponent("Bitrate"));
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//div/span[text()='Mbps']")).size()==1)
			flag++;
		
		TLM.accessTLM().addReport("TP_Q_0089 : VERIFICATION OF BITRATE 300 MBPS VALUE.", 1, "EQ",flag, 2);		
	}
	

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0086", 1);
		
		
	}
}
