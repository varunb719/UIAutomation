package com.interra.baton.testcaseSuite.Testplan;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Writer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;
import java.util.Vector;
import java.util.Map;

import org.apache.poi.hssf.usermodel.HSSFSheet;
import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Alerts;
import com.interra.baton.library.appSpecificLib.Folders;
import com.interra.baton.library.appSpecificLib.ModuleExcel;
import com.interra.baton.library.appSpecificLib.MonitorTask;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.VerificationReport;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

import org.openqa.selenium.By;

public class TP_O_70 {
     
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	//Testcase attributes
	private final void initializeTestcase() {
		attributeMap=new HashMap<String,String>();
		attributeMap.put("SCHENARIO","Verify that Except in conformance of testplan settings is working fine.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_O_70");
		attributeMap.put("SVN_REVISION", "");
	}
	public TP_O_70(Browser browser) {
		objBrowser=browser;
		initializeTestcase();
	    this.objBrowser.objTLM.setAttributes(attributeMap);
		
	}
	
	//Execute Test Case
  public final void executeTestcase() {
	 TLM.accessTLM().addReport("[Testcase | ExecuteTestcase] : Execution initiated for TP_O_69.", 1);
	 
	 //Step1: Goto Planner and create any tesplan.
	 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
		WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
		WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
		DescriptionValues.put("Name:", "TP69");
		DescriptionValues.put("Summary:", "Test Plan From Scratch");
		DescriptionValues.put("Description:", "Test Plan Description");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> arr1 = new ArrayList<String>();
		ArrayList<String> arr2 = new ArrayList<String>();
		ArrayList<String> arr3 = new ArrayList<String>();
		ArrayList<String> arr4 = new ArrayList<String>();
		ArrayList<String> arr5 = new ArrayList<String>();
		arr1.add("Containers");
		arr2.add("Elementary Video Formats");
		arr3.add("Elementary Audio Formats");
		ElementeryFormats.put("Containers",arr1);
		ElementeryFormats.put("Elementary Video Formats",arr2);
		ElementeryFormats.put("Elementary Audio Formats",arr3);
	 Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
	 
	 //Step2: Open the created testplan and goto Testplan settings.
	 TestplanNew.accessTestplanNew().openTestplan("TP69");
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 
	// Step3: Go to Conformance checks under Conformance check settings.
	 TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
	
	 //Step4: Select 'Enable all' option and Schedule the file and observe the errors.a.
	 TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
	 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("enable-all");
	 
	
	 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	
	 Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().get_SAS_StorageLocation()+"\\Baton Regression\\Oliver_Data\\Data1\\TestStreams\\MXFStreams\\2232.mxf","TP69", "Normal");
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
	 Map<String,ArrayList<String>> ourmap=VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
	 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
	 HashMap<String,HashMap<String,HashMap<String,String>>> ourmap1=VerificationReport.accessVerificationReport().getAllErrors();
	 int count=0;
	 for( String s1 : ourmap1.keySet()){
			for( String s2 : ourmap1.get(s1).keySet()){
				if(ourmap1.get(s1).get(s2).get("description").contains("Dynamic Local Tag '0x8004' is present in Primer Pack.")){
					TLM.accessTLM().addReport("4048 conformance errors should be reported.", 1,"EQ",1,1);
					count=1;
					break;
				}
			}
				if(count==1) {
					break;
				}
			}
			if(count==0) {
				TLM.accessTLM().addReport("4048 conformance errors should be reported.", 1,"EQ",0,1);
			}
	 VerificationReport.accessVerificationReport().closeVRInNewWindow(ourmap);
	 
	//Again open the tesplan and go to Testplan settings.
	 TestplanNew.accessTestplanNew().openTestplan("TP69");
	 SuiteUtility.accessSuiteUtility().waitForPageLoading();
	 TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
	
	//  Select checkbox of 'Except' under 'Enable All' of conformance checks.
	 WebElement elem1=SuiteUtility.accessSuiteUtility().getSpanElement("Except:");
	 WebElement w1=elem1.findElement(By.xpath(".//following::input[1]"));
	 SuiteUtility.accessSuiteUtility().setCheckBox(w1, 1);
	
	 
	 // Select MXF item with 4048 conformance id and again schedule the same file and observe the errors..
	elem1.findElement(By.xpath(".//following::select[1]")).click();
	elem1.findElement(By.xpath(".//following::select[1]//option[@value='MXF']")).click();
	elem1.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][1]")).click();
	Browser.getBrowserInstance().delay(3);
	SuiteUtility.accessSuiteUtility().clickOnDivWithText("4048: Dynamic Local Tag found in Primer Pack.");
	
	
	
	 List<WebElement> arr=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(@class,'plusIcon')]"));
		for(WebElement ele:arr) {
			if(ele.isDisplayed()) {
				ele.click();
				break;
			}
		}
		elem1.findElement(By.xpath(".//following::select[2]")).click();
		elem1.findElement(By.xpath(".//following::select[2]//option[@value='MXF']")).click();
		elem1.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][2]")).click();
		
		
	//	SuiteUtility.accessSuiteUtility().clickOnDivWithText("4048:AS02 Compliance Error.");
		Browser.getBrowserInstance().delay(3);
	SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
	SuiteUtility.accessSuiteUtility().waitForPageLoading();
	Folders.accessFolders().scheduleTask(SuiteUtility.accessSuiteUtility().getSharedStreamPath()+"\\MXFStreams\\2232.mxf","TP69", "Normal");
	 MonitorTask.accessMonitorTask().waitForTaskFinished();
	 Map<String,ArrayList<String>> m=VerificationReport.accessVerificationReport().openVRInNewWindow("2232.mxf");
	 VerificationReport.accessVerificationReport().clickRightSectionTab("Errors");
	 HashMap<String,HashMap<String,HashMap<String,String>>> m1=VerificationReport.accessVerificationReport().getAllErrors();
	 for(String s1:m1.keySet()) {
		 if(m1.get(s1).keySet().size()==0) {
			 continue;
		 }
		 else {
			 TLM.accessTLM().addReport("4048 conformance errors should not be reported.", 1,"EQ",0,1);
			 return ;
		 }
	 }
		  TLM.accessTLM().addReport("4048 conformance errors should not be reported.", 1,"EQ",1,1);
	 VerificationReport.accessVerificationReport().closeVRInNewWindow(m);
	  
  }
  //clean the state
  public final void cleanState() {
	  TLM.accessTLM().addReport("[Testcase  | cleanState] : Execution initiated for testcase for TP_O_70. ", 1);
	  Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP69");
	  SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
  }
}


