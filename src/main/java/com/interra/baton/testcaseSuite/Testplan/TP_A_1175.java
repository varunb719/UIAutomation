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

public class TP_A_1175 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	private Archive objArchive = null;
	

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that A Section criteria Created with name Special characters having \",\" then on Modification of that section Criteria it is getting open in edit mode and is getting modfieid properly");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_A_1175");
		
	}

	public TP_A_1175(Browser browser) {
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
		this.objBrowser.objTLM.addReport(" [ REPORT | executeTestcase ] : : Execution initiated for TP_A_1175 ", 1);		
		//TP_A_1175
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		TreeMap<String, TreeMap<String, String>> WorkflowstageAndDescription=new TreeMap<String, TreeMap<String, String>>();
		TreeMap<String, String> WorkflowstageValues = new TreeMap<String, String>();
		TreeMap<String, String> DescriptionValues = new TreeMap<String, String>();
		WorkflowstageValues.put("Test Plan Level:", "3 (Full Decoding)");
		WorkflowstageValues.put("Select Workflow Stage", "Analog Tape Ingest");
		WorkflowstageValues.put("Select Video Quality Level", "Low Quality");
		WorkflowstageValues.put("Select Audio Quality Level", "High Quality");
		DescriptionValues.put("Name:", "TP_A_1175");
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
		Testplan.accessTestplan().openTestplan("TP_A_1175");	
		
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		HashMap<String, String> data = new HashMap<String, String>();
		data.put("Name", "track1,2");
		data.put("Resolution", "720x480");
		Testplan.accessTestplan().createNewCriteria("Video Quality", data);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();		
		
		HashMap <String, String> data1 = new HashMap <String, String>(); 
		data1.put("Resolution", "1920x1080");
		Testplan.accessTestplan().editCriteria("Video Quality" ,"track1,2" ,data1);
		Testplan.accessTestplan().ClickOnSaveButton_TestPlan();
		
		WebElement editIcon = Testplan.accessTestplan().getCriteriaActionElement("track1,2", "Edit");
		System.out.println(editIcon);
		editIcon.click();	
			
		WebDriverWait wait = new WebDriverWait(Browser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(10));

		WebElement popup = wait.until(ExpectedConditions.visibilityOf(SuiteUtility.accessSuiteUtility().getBatonPopupNew()));

		WebElement resolutionInput = SuiteUtility.accessSuiteUtility().getInputElementValue("NewResolution", "1920x1080");

		String actualValue = resolutionInput.getAttribute("value");

		TLM.accessTLM().addReport("New format Resolution has been available in copy testplan-- Criteria should be modified successfully without error",   1, "EQ", 1,   (actualValue != null && actualValue.contains("1920x1080")) ? 1 : 0
		);
		
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Clean State initiated for TP_A_1175.", 1);
		RestApiCaller.accessRestApiCaller().deletePerticularTestplan("TP_A_1175", null);
	}

}
