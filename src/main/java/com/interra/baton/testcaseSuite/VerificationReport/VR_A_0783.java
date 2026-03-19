package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0783 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that resolution and package bitrate is in disable state till VAST is selected under package.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0783"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0783 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 * *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0783.", 1);
		/*** Opening test plan  ***/
		TestplanNew.accessTestplanNew().openTestplan("ALLFORMATTESTPLAN_NEW");
		TestplanNew.accessTestplanNew().editDescriptionAndMap("Audio Quality");
		WebElement elem = TestplanOR.getElement("CREATENEWCRITERA");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Create New Criteria. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elem), 1);

		
		int flag = 0;
		WebElement pack_before = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Package Bitrate");
//		WebElement reso = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Resolution");
		String xpath = "//*[normalize-space(text())='Resolution']//following::input[not(@readonly)and not(@aria-disabled='false') and not(@type='hidden')][1]";
		WebElement reso_before = null;
		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed()){
				reso_before = temp;
			}
		}
		if(!pack_before.isEnabled() && !reso_before.isEnabled()){
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Package bitrate and Resolution "
				+ "'The setting is applicable only if VAST is selected in the pacakge'", 1, "EQ", flag, 1);
		
		WebElement elm = SuiteUtility.accessSuiteUtility().returnSelectOptionAfterLabel("Package", 1, "VAST");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on VAST ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elm), 1);
		
		
		flag =0;
		WebElement pack_after = SuiteUtility.accessSuiteUtility().getInputElementAfterText("Package Bitrate");
//		WebElement reso = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Resolution");
		xpath = "//*[normalize-space(text())='Resolution']//following::input[not(@readonly)and not(@aria-disabled='true') and not(@type='hidden')][1]";
		WebElement reso_after = null;
		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed()){
				reso_after = temp;
			}
		}
		if(pack_after.isEnabled() && reso_after.isEnabled()){
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : On enabling VAST in Package, "
				+ "resolution and package bitrate is enabled.", 1, "EQ", flag, 1);

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0783.",1);
	}
}
