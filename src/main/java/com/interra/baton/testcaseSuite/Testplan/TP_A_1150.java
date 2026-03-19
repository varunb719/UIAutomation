package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1150 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that sensitivity option has been added for Horizonatl lines in dropout." +
		                 "Verify that dropdown available for sensitivity is reflect in color check of Horizontal line error.");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1150,TP_A_1151");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1150(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1150", 1);
		
		/* Copy Testplan */
		Testplan.accessTestplan().RemoveAndImportTestPlan("Video Test Plan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("Video Test Plan", "TP_A_1150");
		/* Open copied Testplan */
		Testplan.accessTestplan().openTestplan("TP_A_1150");
		/* open Video Quality */
		Testplan.accessTestplan().selectTestplanSection("Video Quality");
		/* Enable check of Dropout */
		Testplan.accessTestplan().ClickOnTestPlanCheck("Dropout");
		/* open Related Settings */
		TestplanNew.accessTestplanNew().openRelatedSettings();
		Browser.getBrowserInstance().delay(5);
		/* Enable check of Advance */
		WebElement advanceCheck = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//span[normalize-space(text())='Medium']//following::input[@type='checkbox'][1]"));
		SuiteUtility.accessSuiteUtility().setCheckBox(advanceCheck, 1);

		/* Click on Analog Ingest */
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Analog Ingest");
		/*Validation:1*/
		String xpath = "//span[text()='Horizontal Line Error']/preceding-sibling::span[@class='sensitivityBox']";
		WebElement HorizontalLine = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if(HorizontalLine.isDisplayed()){
			this.objBrowser.objTLM.addReport("Horizontal Line errors has been added.", 1);
		}
		else{
			this.objBrowser.objTLM.addReport("Horizontal Line errors has been added.", 0);
		}
		/* validation:2*/
		String colour = HorizontalLine.getAttribute("style");
		if(HorizontalLine.getAttribute("style").contains("yellow")){
			this.objBrowser.objTLM.addReport("Horizontal Line errors has been added with yellow color bar.", 1);
		}
		else{
			this.objBrowser.objTLM.addReport("Horizontal Line errors has been added with yellow color bar.", 0);
		}
		
		/* validation:3*/
		int flag = 0;
		if(HorizontalLine.getAttribute("title").contains("Medium")){
			flag = 1;
		}
		TLM.accessTLM().addReport("Medium sensitivity is displayed when Hover on yellow colorbar of Horizontal line errors.", 1, "EQ", 1, flag);
		/*TP_A_1151 */
		/* click on dropdown of set sensityvity */
		SuiteUtility.accessSuiteUtility().expandDropdownAfterTextNew("Set Sensitivity for below Sub-Types:");
		/*Select High Sensitivity value from dropdown */
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("High");
		/* click on save changes */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Save Changes");
		/* Validation:1 */
		WebElement HorizontalLineColour = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if(HorizontalLineColour.getAttribute("style").contains("red")){
			this.objBrowser.objTLM.addReport("Red color code selected for Horizontal line errors.", 1);
		}
		else{
			this.objBrowser.objTLM.addReport("Red color code selected for Horizontal line errors.", 0);
		}
			
}
	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1150.", 1);
		/** Delete testplan.  */
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1150");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
}
