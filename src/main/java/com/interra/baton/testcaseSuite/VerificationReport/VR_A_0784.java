package com.interra.baton.testcaseSuite.VerificationReport;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.guiDataBase.TestplanSettingsOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class VR_A_0784 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","<Verify if VAST is not selected in formats of testplan then in criteria Package ection should not be available.>");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "VR_A_0784"); 
		attributeMap.put("SVN_REVISION", "");
	}

	public VR_A_0784 (Browser browser) {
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
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for VR_A_0784.", 1);
		
		/** Goto Planner and create a testplan not having support of VAST. **/
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		DescriptionValues.put("Name:", "VR_A_0784");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		Arraylist4.add("AAC Audio");
		ElementeryFormats.put("Elementary Audio Formats", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);

		/** Go to Audio Quality and click on New criteria and observe resolution and package bitrate. **/
		TestplanNew.accessTestplanNew().editDescriptionAndMap("Audio Quality");
		WebElement elem = TestplanOR.getElement("CREATENEWCRITERA");
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Clicked on Create New Criteria. ", 1, "EQ",
				WebUtility.accessWebUtility().clickElement(elem), 1);

		
		WebElement pack_before = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Package Bitrate");
//		WebElement reso = SuiteUtility.accessSuiteUtility().getDisabledInputElementAfterText("Resolution");
		String xpath = "//*[normalize-space(text())='Resolution']//following::input[not(@readonly)and not(@aria-disabled='false') and not(@type='hidden')][1]";
		WebElement reso_before = null;
		for (WebElement temp : Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath(xpath))) {
			if (temp.isDisplayed()){
				reso_before = temp;
			}
		}
		int flag = 0;
		List<WebElement> elm = Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//*[normalize-space(text())='Package']//following::select[1]/option[text()='VAST']"));
		if(elm.size()==0){
			flag=1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : VAST under package is not dispaly on criteria page.", 1, "EQ", flag, 1);
		
		flag=0;
		if(!pack_before.isEnabled() && !reso_before.isEnabled()){
			flag = 1;
		}
		TLM.accessTLM().addReport("[REPORT | executeTestcase] : Package bitrate and Resolution "
				+ "'The setting is applicable only if VAST is selected in the pacakge'", 1, "EQ", flag, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport("[ Testcase | cleanState ] : Execution initiated for VR_A_0784.",1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("VR_A_0784");
	}

}
