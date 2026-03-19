package com.interra.baton.testcaseSuite.Testplan;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.Archive;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.apiSpecificLib.RestApiCaller;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_A_1179 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;
	

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that If a restriction of test plan related setting is modified and is saved then it should be displayed correctly after saving the test plan and refreshing or reopening the test plan edit page	");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1179");
		
	}

	public TP_A_1179(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException
	 *             *
	 ************************/
	public final void executeTestcase() throws XmlRpcException {
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_1179 ", 1);		
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
		WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
		WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
		DescriptionValues.put("Name:", "TP_A_1179");
		DescriptionValues.put("Summary:", "Test Plan From Scratch");
		DescriptionValues.put("Description:", "Test Plan Description");
		WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
		WorkflowstageAndDescription.put("Description", DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
		ArrayList<String> arr1 = new ArrayList<String>();		
		arr1.add("Elementary Video Formats");		
		ElementeryFormats.put("Elementary Video Formats",arr1);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		Testplan.accessTestplan().openTestplan("TP_A_1179");	
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");		
		TestplanNew.accessTestplanNew().setCheckForFeature("Blurriness");		
		Browser.getBrowserInstance().delay(1);
		Testplan.accessTestplan().OpenRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		WebElement dropdown = TestplanNew.accessTestplanNew().getRestrictionSelectElementByName("BlurrinessType");
		ArrayList<String> values = new ArrayList<String>();
		
		values.add("Camera Defocus");
		
		SuiteUtility.accessSuiteUtility().selectMultipleValuesInSelect(dropdown, values);
		
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Blurriness Level", 3);
		Browser.getBrowserInstance().delay(3);
		SuiteUtility.accessSuiteUtility().selectOptionInOpenedDropdown("frame(s)");
		WebElement SC4 = TestplanNew.accessTestplanNew().getRestrictionInputElementAfterText("Blurriness Level", 3);
		SC4.getAttribute("name");
		WebUtility.accessWebUtility().setElementText(SC4, "10");	
		
		TestplanNew.accessTestplanNew().clickOnSaveChanges();					
		WebUtility.accessWebUtility().refreshBrowser();
		TestplanNew.accessTestplanNew().selectTestplanSection("Video Quality");		
		int chkState  = TestplanNew.accessTestplanNew().getCheckState("Blurriness");	
		System.out.println("Check state  for Blurriness == "+ chkState );
		Testplan.accessTestplan().clickOnCheckName("Blurriness");
		Testplan.accessTestplan().OpenRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		
		
		WebElement thirdpane = TestplanOR.getDisplayedElement("THIRD_PANE");
		List<String> expected = new ArrayList<>();
		expected.add("Camera Defocus");

		boolean selectStatus = TestplanNew.accessTestplanNew()
		        .validateMultiSelectSelected("BlurrinessType", expected);

		WebElement inp1 = TestplanNew.accessTestplanNew()
		        .getRestrictionInputElementAfterText("Blurriness Level", 3);

		String val1 = inp1.getAttribute("value");

		TLM.accessTLM().addReport(
		    "Validation: Blurriness Level input should be 10",
		    1, "EQ",
		    "10".equals(val1) ? 1 : 0,
		    1
		);

		System.out.println(selectStatus);
		
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		try{
			this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Clean State initiated for TP_A_1179.", 1);
		
			RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1179", null);
		}catch (Exception e) {
			objBrowser.objTLM.addReport("[CLEANUP ERROR] : Failed to delete test plan - " + e.getMessage(), 0);
		}
	}

}
