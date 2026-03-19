package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_C_0019 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that  format Arrihde and ARRIRAW are getting displayed in Supported format in Elementary video in test plan supported formats , Verify that  format Arrihde and ARRIRAW are getting displayed in Supported format in MXF in test plan support formats");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("TESTCASE_ID", "TP_C_0019,TP_C_0020");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("FIX_VERSION", "");

	}

	public TP_C_0019(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_C_0019 . ",1);
		String Path =  SuiteUtility.accessSuiteUtility().getLocalDumpPath()+"/batonDump/TestPlan/DefaultTestPlan/AllFormatTestPlan.xml" ;
		ArrayList<String> tpList = new ArrayList<>();
		tpList.add(Path); 
		if(Testplan.accessTestplan().isTestplanExists("AllFormatTestPlan")) {
			
		}
		else {
			 
			RestApiCaller.accessRestApiCaller().importTestplan(tpList, null);
			
		}
		
		/***Open the test plan***/
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("AllFormatTestPlan");
		/**Open Supported Formats in Test Plan Settings.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().testplanSettingsSection("AllFormatTestPlan","Supported Formats",1);
		
		WebElement ARRIHDEVideo = Testplan.accessTestplan().ContainerSupportedFormatExist1("MXF", "ARRIHDEVideo");
		WebElement ARRIRAWVideo  = Testplan.accessTestplan().ContainerSupportedFormatExist1("MXF", "ARRIRAWVideo");
		
		
		
		boolean isARRIHDEVideoDisplayed = ARRIHDEVideo.isDisplayed();
		boolean isARRIRAWVideoDisplayed = ARRIRAWVideo.isDisplayed();

		
		TLM.accessTLM().addReport(
		    "[REPORT | executeTestcase] : formats ARRIHDE AND ARRIRAW should be present under MXF Section  ",
		    1, "EQ", (isARRIRAWVideoDisplayed && isARRIHDEVideoDisplayed) ? 1 : 0, 1
		);	
		
		
		WebElement ARRIHDEVideoElemenatryVideo = Testplan.accessTestplan().ElemantarySupportedFormatExist("video_format", "ARRIHDEVideo");
		WebElement ARRIRAWVideoElemenatryVideo  = Testplan.accessTestplan().ElemantarySupportedFormatExist("video_format", "ARRIRAWVideo");
		
		
		
		boolean isARRIHDEVideoDisplayedElemenatryVideo = ARRIHDEVideo.isDisplayed();
		boolean isARRIRAWVideoDisplayedElemenatryVideo = ARRIRAWVideo.isDisplayed();

		
		TLM.accessTLM().addReport(
		    "[REPORT | executeTestcase] : formats ARRIHDE AND ARRIRAW should be present under Video Section ",
		    1, "EQ", (isARRIHDEVideoDisplayedElemenatryVideo && isARRIRAWVideoDisplayedElemenatryVideo) ? 1 : 0, 1
		);	
	
	
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for TP_C_0019. ", 1);
	
		
	}
}