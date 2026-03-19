
package com.interra.baton.testcaseSuite.Testplan;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.Vector;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Home;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;
import com.interra.baton.library.sustainableLib.Table;

public class TP_J_0151 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Error is reported on saving a test plan, in case an invalid expression is set for 'Analyze Sidecar Captions/Subtitles'");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0151");
		attributeMap.put("SVN_REVISION", "77807");
	}
	
	public TP_J_0151(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		int flag = 0;
		int defaultcheckflag = 0;
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0151", 1);
		try {
			//Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
			SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("PLANNER");
			 SuiteUtility.accessSuiteUtility().waitForPageLoading();
			 TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
				TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
				TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
				WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
				WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
				WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
				WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
				DescriptionValues.put("Name:", "TP_J_0151");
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
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		
		Testplan.accessTestplan().openTestplan("TP_J_0151");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Data settings");

//		WebElement wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
//		outer: for (WebElement ele : ElementParser.accessParser().getListOfElements("tr", wb)) {
//			if (ele.getAttribute("nameofnode") != null && ele.getAttribute("nameofnode").equals("AnalyzeSubtitlesWithMedia")) {
//				for (WebElement elem : ElementParser.accessParser().getListOfDescendantElements(ele)) {
//					if (elem.getTagName().equals("span") && elem.getText().equals("Inherit")) {
//						elem.click();
//						this.objBrowser.objTLM.addReport(" [ MESS | TestCase ] :Clicked to open the dropdown", 1, "EQ",
//								1, 1);
//						break outer;
//					}
//				}
//			}
//		}
//		elementparser1 = ElementParser.accessParser().processElementAsForm("DEINTERLACING_METHOD_DROPDPOWN");
//		wb = elementparser1.getElementObj();
//		for (WebElement elem : ElementParser.accessParser().getListOfElements("td", wb)) {
//			if (elem.getText() != null && elem.getText().equals("Override")) {
//				elem.click();
//				break;
//			}
//		}

		Browser.getBrowserInstance().delay(3);
		TestplanNew.accessTestplanNew().selectOverrideForTestPlanSetting("Analyze Sidecar Captions/Subtitles");
		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Analyze Sidecar Captions/Subtitles", "CheckBox","ON", "Forward", 1);
		

		wb = ElementParser.accessParser().processElementAsForm("TESTPLAN_ACTIVENODE_GLOBALSETTINGS").getElementObj();
		for (WebElement ele : ElementParser.accessParser().getListOfElements("input", wb)) {
					if (ele.getAttribute("name")!=null && ele.getAttribute("name").equals("Pattern") ) {
						ele.click();
						ele.sendKeys("*.srt");
						ele.click();
						break;
					}	
		}
		
		Home.accessHome().ClickOnLogOutDropDown();
		Browser.getBrowserInstance().setAPIStepMark(1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		WebElement popup = SuiteUtility.accessSuiteUtility().getBatonPopup();
		
		System.out.println(popup.getText());
	//	if(popup.getText()!=null && popup.getText().contains(" Error: Invalid regular expression: *.srt"))
			if(popup.getText()!=null && popup.getText().contains("Error: Invalid regular expression: *.srt"))
			
		{
			flag = 1;
		}
		
		SuiteUtility.accessSuiteUtility().closeBatonPopup();
		
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0151] : Verification of error in popup" , 1, "EQ", flag, 1);
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0094 ..... ", 1);
	}
}