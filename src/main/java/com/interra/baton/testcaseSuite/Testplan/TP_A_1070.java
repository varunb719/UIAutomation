
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;
import java.util.HashMap;
import java.util.TreeMap;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.ReportTemplates;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;
public class TP_A_1070 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that Baton enable \"checks\" of all the features if user clicks  on \"Enable check for all Auto QC features\"  if testplan name is in Unicode."
				+ "Verify that Baton disable checks of all the features if user clicks  on \"Disable check for all Auto QC features\"  if testplan name is in Unicode.");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1070, TP_A_1071");
		attributeMap.put("SVN_REVISION","<75897>");	
	}
	public TP_A_1070(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

/************************
 * Execute the Testcase *
 ************************/
	public final void executeTestcase() {
		this.objBrowser.objTLM.addReport(" [ MESS | executeTestcase ] : Execution initiated for TP_A_1070 ..... ",1);
		int flag =0;
//		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
//		Testplan.accessTestplan().copyTestplan("AllFormatTestPlan", "É«¥«É«§«É","OK");
		 SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
			TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
			TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
			WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
			WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
			WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
			WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
			DescriptionValues.put("Name:", "É«¥«É«§«É");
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
		 SuiteUtility.accessSuiteUtility().waitForPageLoading();
		
		ArrayList<String> array= new ArrayList<String>();
		array.add("Enable check for all Auto QC features");
		TestplanNew.accessTestplanNew().selectTestplanAction("É«¥«É«§«É", array, 1);
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().selectTestplanSection("FFV1 Video");
		flag = 0;
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath("//div[contains(@class,'checkbox')]//input")))
		{	if(!elem.isSelected())
				flag++;
		}
		System.out.println("UnChecked : Flag value is " + flag);
		TLM.accessTLM().addReport("[ TP_E_0044 | TestCase ] VERIFICATION OF ALL CHECKS BEING SELECTED", 1, "EQ", flag, 0);		
		flag=0;
		
		//disabled check	
		array= new ArrayList<String>();
		array.add("Disable check for all Auto QC features");
		TestplanNew.accessTestplanNew().selectTestplanAction("É«¥«É«§«É", array, 0);
		Browser.getBrowserInstance().delay(2);
		TestplanNew.accessTestplanNew().selectTestplanSection("FFV1 Video");
		for(WebElement elem : objBrowser.getDriverInstance().findElements(By.xpath("//div[contains(@class,'checkbox')]//input")))
		{	if(elem.isSelected())
				flag++;
		}
		System.out.println("Checked : Flag value is " + flag);
		TLM.accessTLM().addReport("[ TP_E_0043 | TestCase ] VERIFICATION OF NO CHECKS BEING SELECTED", 1, "EQ", flag, 0);		
		
			
		}		
	public final void cleanState(){  
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_A_1070 ..... ",1); 
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("É«¥«É«§«É");
     }
}