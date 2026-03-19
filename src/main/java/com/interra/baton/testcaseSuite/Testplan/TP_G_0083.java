package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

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

public class TP_G_0083 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	/***********************
	 * Testcase Attributes *
	 ***********************/
	private final void initializeTestcase() {

		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that  format Arrihde and ARRIRAW are getting displayed in Format Selection under MXF While Creating a New Test plan Having MXF as container,Verify that  format Arrihde and ARRIRAW are getting displayed in in Format Selection under Elementary Video While Creating a New Test plan.");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("TESTCASE_ID", "TP_G_0083,TP_G_0084");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("FIX_VERSION", "");

	}

	public TP_G_0083(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for TP_C_0019 . ",1);
		
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription
		= new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String,
		String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String,
		String>();
		DescriptionValues.put("Name:", "TP_G_0083");
		WorkflowstageAndDescription.put("Workflowstage",
		WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new
		TreeMap<String, ArrayList<String>>();
		ArrayList<String> Arraylist1 = new ArrayList<String>();
		ArrayList<String> Arraylist2 = new ArrayList<String>();
		ArrayList<String> Arraylist3 = new ArrayList<String>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		ArrayList<String> Arraylist5 = new ArrayList<String>();
		Arraylist1.add("Containers");
		Arraylist2.add("Elementary Video Formats");
		Arraylist3.add("Elementary Audio Formats");
		Arraylist4.add("Elementary Image Formats");
		Arraylist5.add("Elementary Text Formats");
		ElementeryFormats.put("Containers", Arraylist1);
		ElementeryFormats.put("Elementary Video Formats", Arraylist2);
		ElementeryFormats.put("Elementary Audio Formats", Arraylist3);
		ElementeryFormats.put("Elementary Image Formats", Arraylist4);
		ElementeryFormats.put("Elementary Text Formats", Arraylist5);
		Testplan.accessTestplan().createTestPlanFromScratch(
		WorkflowstageAndDescription, ElementeryFormats, 0);
		Browser.getBrowserInstance().delay(5);
		 
		
		/***Open the test plan***/
		Browser.getBrowserInstance().delay(3);
		Testplan.accessTestplan().openTestplan("TP_G_0083");
		/**Open Supported Formats in Test Plan Settings.**/
		Navigator.navigateTo("PLANNER");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().testplanSettingsSection("TP_G_0083","Supported Formats",1);
		
		WebElement ARRIHDEVideo = Testplan.accessTestplan().ContainerSupportedFormatExist1("MXF", "ARRIHDEVideo");
		WebElement ARRIRAWVideo  = Testplan.accessTestplan().ContainerSupportedFormatExist1("MXF", "ARRIRAWVideo");
		
		
		
		boolean isARRIHDEVideoDisplayed = ARRIHDEVideo.isDisplayed();
		boolean isARRIRAWVideoDisplayed = ARRIRAWVideo.isDisplayed();

		
		TLM.accessTLM().addReport(
		    "[REPORT | executeTestcase] : formats should be present User should be able to create a MXF with ARRI Video test plan  ",
		    1, "EQ", (isARRIRAWVideoDisplayed && isARRIHDEVideoDisplayed) ? 1 : 0, 1
		);	
		
		
		WebElement ARRIHDEVideoElemenatryVideo = Testplan.accessTestplan().ElemantarySupportedFormatExist("video_format", "ARRIHDEVideo");
		WebElement ARRIRAWVideoElemenatryVideo  = Testplan.accessTestplan().ElemantarySupportedFormatExist("video_format", "ARRIRAWVideo");
		
		
		
		boolean isARRIHDEVideoDisplayedElemenatryVideo = ARRIHDEVideo.isDisplayed();
		boolean isARRIRAWVideoDisplayedElemenatryVideo = ARRIRAWVideo.isDisplayed();

		
		TLM.accessTLM().addReport(
		    "[REPORT | executeTestcase] : formats should be present User should be able to create a elementary ARRI test plan ",
		    1, "EQ", (isARRIHDEVideoDisplayedElemenatryVideo && isARRIRAWVideoDisplayedElemenatryVideo) ? 1 : 0, 1
		);	
	
	
	
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ Testcase | cleanState ] : Execution initiated for TP_C_0019. ", 1);
	
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_G_0083", null);
		
	}
}