package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Checkers;
import com.interra.baton.library.appSpecificLib.ContentLoc;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.Profiler;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_A_0290 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	// private RootStructure root;
	private String JSESSIONID = "";
	private String ipPort1 = null;
	private String name=null;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that no Error Should be Reported If Multiple M are Specified only");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_0290");
		attributeMap.put("SVN_REVISION","78188");
	}

	public TP_A_0290 (Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport("[ Testcase | executeTestcase ] : Execution initiated for TP_A_0290.",1);
		int flag=0;
		
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		TestplanNew.accessTestplanNew().openTestplan("Video Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("GOP Structure");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("M and N");
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("M and N");
		
		
		ArrayList<WebElement> elem = TestplanNew.accessTestplanNew().getTestPlanCheckFields("M");
		
		
		WebUtilityNew.accessWebUtilityNew().setElementText(elem.get(0), "78");
		WebUtilityNew.accessWebUtilityNew().setElementText(elem.get(2), "79");
		WebUtilityNew.accessWebUtilityNew().setElementText(elem.get(1), "77");
		
		elem.clear();
		
		elem = TestplanNew.accessTestplanNew().getTestPlanCheckFields("N");
		
		for(WebElement e : elem)
			WebUtilityNew.accessWebUtilityNew().clearElementValue(e);
		
		Browser.getBrowserInstance().delay(1);
	
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		
		//verification of values being saved		
		
		TestplanNew.accessTestplanNew().openTestplan("Video Test Plan");
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Description");
		
		TestplanNew.accessTestplanNew().setCheckForFeature("GOP Structure");
		TestplanNew.accessTestplanNew().openRelatedSettings();
		flag =0;
		
		elem.clear();
		elem = TestplanNew.accessTestplanNew().getTestPlanCheckFields("M");
		
		for(WebElement e : elem)
		{	if((e.getAttribute("value").equals("77") || e.getAttribute("value").equals("78") || e.getAttribute("value").equals("79")))
			{	flag++;
			}
		}
		
		
		elem.clear();
		elem = TestplanNew.accessTestplanNew().getTestPlanCheckFields("N");
		for(WebElement e : elem)
		{
			if(e.getAttribute("value").equals(""))
			{	flag++;
			}
		}
		
		System.out.println("F" + flag);
		TLM.accessTLM().addReport("VERIFICATION OF SAVED VALUES", 1, "EQ", flag, 6);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		
		
		}

}
