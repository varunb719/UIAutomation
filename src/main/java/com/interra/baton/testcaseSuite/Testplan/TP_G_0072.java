package com.interra.baton.testcaseSuite.Testplan;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.TreeMap;
import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_G_0072 {

	public HashMap<String, String> attributeMap = null;
	public final void initializeTestcase(){
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO", "Check that in inbuild testplan 'AS 10 Shim HIGH_HD_2014 (25fps)' , 'Frame layout' check should be disable under  Video Track properties and 'BWF audio' should be disabled under supported format");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_G_0072");
		attributeMap.put("SVN_REVISION", "89413");
		attributeMap.put("PRIORITY", "1");
	}
	public TP_G_0072(Browser browser){
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	   /***   Start Here  ***/
	public final void  executeTestcase() throws XmlRpcException{

		/***  Create test plan from scratch  ***/ 
		int Confirmationflag = 1;
		TreeMap<String,TreeMap<String,String >> WorkflowstageAndDescription = new TreeMap<String, TreeMap<String,String >>();
		TreeMap<String,String> WorkflowstageValues = new TreeMap<String,String>();
		WorkflowstageValues.put("Test Plan Level:","3 (Full Decoding)");
		TreeMap<String,String>DescriptionValues = new TreeMap<String,String >();
		DescriptionValues.put("Name:","TP_G_0072");
		DescriptionValues.put("Summary:","Summary");
		DescriptionValues.put("Description:","Description");
		WorkflowstageAndDescription.put("Workflowstage",WorkflowstageValues);
		WorkflowstageAndDescription.put("Description",DescriptionValues);
		TreeMap<String, ArrayList<String>> ElementeryFormats = new TreeMap<String,ArrayList<String>>();
		ArrayList<String> Arraylist4 = new ArrayList<String>();
		Arraylist4.add("Elementary Audio Formats");
		ElementeryFormats.put("Containers", Arraylist4);
		Testplan.accessTestplan().createTestPlanFromScratch(WorkflowstageAndDescription, ElementeryFormats, Confirmationflag);
		Browser.getBrowserInstance().delay(4);
		
		Testplan.accessTestplan().openTestplan("TP_G_0072");
		Browser.getBrowserInstance().delay(2);
		
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Audio settings");
		Browser.getBrowserInstance().delay(10);
		String Xpath = null;
		Xpath = "//span[text()='Audio Program Configuration']//following::span[text()='Inherit'][1]";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("State is Inherit ", 1, "EQ", elem.isDisplayed() ? 1 : 0 , 1);
		/***  changing State from Inherit to OverRide  ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Audio Program Configuration");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		Xpath = "//span[text()='Audio Program Configuration']//following::span[text()='Override'][1]";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("State is Override ", 1, "EQ", elem.isDisplayed() ? 1 : 0 , 1);
		/***  Selecting value = 16 from drop down ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define program configuration");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("16");
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("Define program configuration");
		/***  Selecting value = 2 from drop down ***/
		for(int i=0; i<2; i++) {
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical program with:");
			SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("2");
			TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("Define new logical program with:");
		}
		/***  Selecting value = 6 from drop down  ***/
		TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("Define program configuration");
		for(int i=0; i<2; i++) {
			SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Define new logical program with:");
			SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("6");
			TestplanNew.accessTestplanNew().clickOnAddButtonAfterText("Define new logical program with:");
		}
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		ElementParser parser = ElementParser.accessParser().processElementAsForm("AUDIOPROGRAMCONFIGURATION");
		WebElement element = parser.getElementObj();
		int c1 = 0, c2 = 0;
		for(WebElement ele: ElementParser.accessParser().getListOfElements("span", element))
		{
			if(ele.getText().equals("Program of 2 channels:")){
				c1++;
			}
			if(ele.getText().equals("Program of 2 channels:")){
				c2++;
			}
		}
		TLM.accessTLM().addReport("[ Validation Point ] : 2+2+6+6 is verified", 1, "EQ", c1+c2, 4);
		Xpath = "//span[text()='Remove configuration']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Clicking on Remove configuration", 1, "EQ", WebUtility.accessWebUtility().clickElement(elem), 1);
		Browser.getBrowserInstance().delay(4);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
	}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_G_0072", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_G_0072");
	}
}