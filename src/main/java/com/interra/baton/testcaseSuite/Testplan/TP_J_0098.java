
package com.interra.baton.testcaseSuite.Testplan;

import java.time.Duration;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_J_0098 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	ElementParser elementparser1 = null;
	WebElement wb = null;
	private XmlRpcClient AdminBaton;
	int rows, cols;
	int flag=0;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Verify that Now channel layout are assigned by-default as per channel configuration defined in Audio Channel assignment");
		attributeMap.put("JIRA_ID", "");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0098");
		attributeMap.put("SVN_REVISION", "79867");
	}

	public TP_J_0098(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		
		WebDriverWait wait = new WebDriverWait((WebDriver) objBrowser.getBrowserInstance().getDriverInstance(), Duration.ofSeconds(3));
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_J_0098", 1);
		Browser.getBrowserInstance().delay(2);
		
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
				DescriptionValues.put("Name:", "TP_J_0098");
				DescriptionValues.put("Summary:", "Test Plan From Scratch");
				DescriptionValues.put("Description:", "Test Plan Description");
				WorkflowstageAndDescription.put("Workflowstage", WorkflowstageValues);
				WorkflowstageAndDescription.put("Description", DescriptionValues);
				TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String, ArrayList<String>>();
				ArrayList<String> arr1 = new ArrayList<String>();
				arr1.add("Containers");
				
				ElementeryFormats.put("Containers",arr1);
			 Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, 0);
		} catch(Exception e) {
			TLM.accessTLM().addReport("[MESS | executeTestcase] : Exception in importing test plan. ", 1);
		}
		
		
		Testplan.accessTestplan().testplanSettingsSection("TP_J_0098", "Settings", 1);
		Browser.getBrowserInstance().delay(2);
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		
		WebElement we = objBrowser.getDriverInstance().findElement(By.xpath("//tr[@nameofnode='AudioChannelLayout']//span[text()='Inherit']"));
		WebUtility.accessWebUtility().clickElement(we);
		
		objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='Override']")).click();
		
			
		
		WebElement wb =null;
		//WebUtility.accessWebUtility().editFormElementForLabelForTestplan(wb, "Define program configuration", "DropDown", "4", "Forward", 1);
		WebElement dropdown = objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//td[@nameofnode='AudioChannelLayout']//span[@role='option']"));
		WebUtility.accessWebUtility().clickElement(dropdown);
		
		wb = objBrowser.getDriverInstance().findElement(By.xpath("//div[@class='dijitPopup dijitMenuPopup']//tr//td[text()='8']"));
		WebUtility.accessWebUtility().clickElement(wb);
		
		//clicking on add button
		wb= objBrowser.getDriverInstance().findElement(By.xpath("//div[@data-dojo-attach-point='wipeNode']//tr[@nameofnode='AudioChannelLayout']//span[contains(@class,'plusDijitButton')]"));
		WebUtility.accessWebUtility().clickElement(wb);
				
	
		flag = 0;
		for(WebElement elem: objBrowser.getDriverInstance().findElements(By.xpath("//ul[@class='audioChannelLayout']")))
		{
			if(elem.getText().contains("L,R,C,LFE,SL,SR,BL,BR") )
				flag++;
		}
	
		TLM.accessTLM().addReport(" [ REPORT | TP_J_0098] : Verification of channel configuration for Audio Channel Assignment. " , 1, "EQ", flag, 1);
		
	
		
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ MESS | cleanState ] : Execution initiated for TP_J_0098 ..... ", 1);
	
	}
}