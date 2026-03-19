package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class VR_A_0773 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify that Bits per pixel in Video description is changed to Bit depth in flat view of Test Plan>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "3");
		attributeMap.put("TESTCASE_ID", "VR_A_0773"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0773 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0773.", 1);
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan","VR_A_0773");
		Testplan.accessTestplan().openTestplan("VR_A_0773");
		Testplan.accessTestplan().selectTestplanSection("Video Description");
		HashMap<String, ArrayList<String>> map = new HashMap<String, ArrayList<String>>();
		ArrayList<String> value = new ArrayList<String>();
		value.add("Check");
		value.add("Log");
		map.put("Bit Depth", value);
		Testplan.accessTestplan().selectFeturesLogAndCheck(map);
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Browser.getBrowserInstance().delay(10);
		WebElement elem = TestplanOR.getElement("FLAT_VIEW");
		TLM.accessTLM().addReport(" [ REPORT | Test Case  ] : Clicked on See Flat View button", 1, 
				"EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
		Browser.getBrowserInstance().delay(5);
		
		int flag = 0;
		
		WebElement luma = TestplanOR.getDisplayedElement("Luma_Bit_Depth");
		WebElement chroma = TestplanOR.getDisplayedElement("Chroma_Bit_Depth");
		if(luma.isDisplayed() && chroma.isDisplayed()){
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | Testcase] : Bit depth is displayed with sub check names as Luma Bit Depth and Chroma bit depth.",1,
				"EQ",flag, 1);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0773.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0773");
	}
}
