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

public class TP_O_69 {
     
	public HashMap<String,String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;
	
	//Testcase attributes
	private final void initializeTestcase() {
		attributeMap=new HashMap<String,String>();
		attributeMap.put("SCHENARIO","Verify that user can add and remove the multiple Item and conformance id under Except option of Conformance checks."+
		"Verify that Except option is added in conformance of testplan settings for Enable all option.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_O_68,TP_O_69");
		attributeMap.put("SVN_REVISION", "");
	}
	public TP_O_69(Browser browser) {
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
	
	 //Step4: Select 'Enable all' option.
	 TestplanNew.accessTestplanNew().setCheckForTestPlanSettingWithID("ConformanceChecks", 1);
	 SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("enable-all");
	 
	 // Step5: Select checkbox of 'Except'.
	 WebElement elem=SuiteUtility.accessSuiteUtility().getSpanElement("Except:");
	 WebElement w=elem.findElement(By.xpath(".//following::input[1]"));
	 SuiteUtility.accessSuiteUtility().setCheckBox(w, 1);
	 
	 //TP_O_68 starts here
	 
     WebElement a=Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[contains(text(),'Except')]//following::div[@data-dojo-attach-point=\"_buttonNode\"][1]"));
       int count1=WebUtility.accessWebUtility().clickElement(a);
	  if(count1==1) {
		  TLM.accessTLM().addReport("Items with conformance ids dropbox should be getting displayed.",1,"EQ",1,1);
	  }
	  else {
		  TLM.accessTLM().addReport("Items with conformance ids dropbox should be getting displayed.",1,"EQ",0,1);
	  }
	//TP_O_68 ends here
	 
	//Step5: Select Except and then Select AVI item with 503 conformance id.
		elem.findElement(By.xpath(".//following::select[1]")).click();
		elem.findElement(By.xpath(".//following::select[1]//option[@value='AVI']")).click();
		elem.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][1]")).click();
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("503: AVI Index is not present for elementary stream");
		
		//Step6: Select Add icon and Select GXF item with 1002 conformance id and click on Save changes.
		List<WebElement> arr=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(@class,'plusIcon')]"));
		for(WebElement ele:arr) {
			if(ele.isDisplayed()) {
				ele.click();
				break;
			}
		}
	    	elem.findElement(By.xpath(".//following::select[2]")).click();
		elem.findElement(By.xpath(".//following::select[2]//option[@value='GXF']")).click();
		elem.findElement(By.xpath(".//following::div[@data-dojo-attach-point='_buttonNode'][2]")).click();
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().clickOnDivWithText("1002: Stream does not end with an EOS packet");
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TLM.accessTLM().addReport("Both the Except options should be added under conformance.", 1,"EQ",1,1);
		
		//Again open the tesplan and go to Testplan settings.
		 TestplanNew.accessTestplanNew().openTestplan("TP69");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 TestplanNew.accessTestplanNew().OpenSettingInTestPlanSettingWithoutCommon("Conformance Checks settings");
		 
		//Select Remove icon for selected AVI item with 503 conformance id and Savechanges.
			List<WebElement> ar=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//span[contains(@class,'minusIcon')]"));
			for(WebElement ele1:ar) {
				if(ele1.isDisplayed()) {
					ele1.click();
					break;
				}
			}
			List<WebElement> ans=Browser.getBrowserInstance().getDriverInstance().findElements(By.xpath("//input[@name='id']"));
			for(WebElement t:ans) {
				if(t.getAttribute("value").contains("1002")) {
					TLM.accessTLM().addReport("GXF item with 1002 conformance id should be getting displayed.",1,"EQ",1,1);
					return ;
				}
			}
				TLM.accessTLM().addReport("GXF item with 1002 conformance id should be getting displayed.",1,"EQ",0,1);
			
	 
	  
  }
  //clean the state
  public final void cleanState() {
	  TLM.accessTLM().addReport("[Testcase  | cleanState] : Execution initiated for testcase for TP_O_69. ", 1);
	  Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP69");
	  SuiteUtility.accessSuiteUtility().DeleteAllTasksAPI();
  }
}
