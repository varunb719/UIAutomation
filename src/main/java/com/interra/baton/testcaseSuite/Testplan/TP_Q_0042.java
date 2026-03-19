
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;


public class TP_Q_0042 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int Row, Col;
	int flag = 0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that the criteria m3u8 bitrate has been changed to bitrate in testplan section criteria."
				+ "Verify that the bitrate criteria gets enabled when user selects the VAST in container section and vice versa.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_Q_0042, TP_Q_0043");
		attributeMap.put("SVN_REVISION", "77807");
	}

	public TP_Q_0042(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_Q_0042", 1);
		int flag =0;
		
		TestplanNew.accessTestplanNew().openTestplan("TP_A_AllFormatTestPlan");
		TestplanNew.accessTestplanNew().editDescriptionAndMap("Video Description");
		TLM.accessTLM().addReport("Clcking on add criteria button", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("CREATENEWCRITERA")),1);
		
		Browser.getBrowserInstance().delay(1);
		
		
		String xpath = "//th[normalize-space(text())='Package Bitrate']";
		if(Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath)).size()>0 && Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//th[normalize-space(text())='m3u8 bitrate']")).size()<1)
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0042 : VERIFICAITON OF M3U8 BITRATE BEING SHOWN AS Package Bitare", 1, "EQ", flag, 1);		
		flag=0;
	
		//TP_Q_0043
		
		if(TestplanOR.getElement("CRITERIA_BITRATE").getAttribute("aria-disabled").equalsIgnoreCase("true"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0043 : VERIFICAITON OF BITRATE CRITERIA BEING DISABLED. ", 1, "EQ", flag, 1);
		
		Select sel = new Select(SuiteUtility.accessSuiteUtility().returnSelectAfterLabel("Package"));
		sel.deselectAll();
		sel.selectByValue("VAST");
		
		
		flag =0;
		if(TestplanOR.getElement("CRITERIA_BITRATE").getAttribute("aria-disabled").equalsIgnoreCase("false"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0043 : VERIFICAITON OF BITRATE CRITERIA BEING ENABLED WHEN VAST IS SELECTED. ", 1, "EQ", flag, 1);
		
		sel = new Select(SuiteUtility.accessSuiteUtility().returnSelectAfterLabel("Container"));
		sel.deselectAll();
		sel.selectByValue("REDCODE");
		
		if(TestplanOR.getElement("CRITERIA_BITRATE").getAttribute("aria-disabled").equalsIgnoreCase("true"))
			flag =1;
		
		TLM.accessTLM().addReport("TP_Q_0043 : VERIFICAITON OF BITRATE CRITERIA BEING DISABLED FRO REDCODE CONTAINER. ", 1, "EQ", flag, 1);
		

	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_Q_0042", 1);
	}
}
