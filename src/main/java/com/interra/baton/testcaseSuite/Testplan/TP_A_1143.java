package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcClient;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.TestplanOR;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_A_1143 {
	public HashMap<String, String> attributeMap;
	private Browser objBrowser;
	private XmlRpcClient AdminBaton;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO","Verify that new IMF format has been added in testplan criteria when testplan created/built-in testplan." +
		                 "Verify thet in copy testplan IMF format in criteria has been added.");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("TESTCASE_ID", "TP_A_1143, TP_A_1144");
		attributeMap.put("SVN_REVISION", "");
	}

	public TP_A_1143(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}
	public final void executeTestcase()  {
		
		this.objBrowser.objTLM.addReport(" [ MESS | Execution ] : Execution initiated for TP_A_1143", 1);
		/* Copy Testplan */
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_A_1143");
		/* Open copied Testplan */
		Testplan.accessTestplan().openTestplan("TP_A_1143");
		/* open Video Quality */
		TestplanNew.accessTestplanNew().editDescriptionAndMap("Container Description");
		/* Create new Criteria */
		TLM.accessTLM().addReport("Clcking on add criteria button", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("CREATENEWCRITERA")),1);
		/* paas Name of Criteria */
		WebElement nameInput = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[contains(text(), 'Name *')]//following::input[@data-dojo-attach-point='textbox,focusNode']"));
		WebUtilityNew.accessWebUtilityNew().clickElement(nameInput);
		nameInput.sendKeys("Criteria1");
		/* Select IMF package */
		WebElement packageInput = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[contains(text(),'Package')]//following::option[@value='IMF']"));
		int flag = 0;
		if(packageInput.isDisplayed()){
			flag = 1;
		}
		TLM.accessTLM().addReport("New format IMF has been added under package field.", 1, "EQ", 1, flag);
		/*Select IMF Format */
		WebUtilityNew.accessWebUtilityNew().clickElement(packageInput);
		/*Click on add button */
		SuiteUtility.accessSuiteUtility().clickOnInputButtonUsingValue("Add");
		/* Click on save changes */
		WebUtility.accessWebUtility().clickElement(SuiteUtility.accessSuiteUtility().getInputTag("saveChangesButton"));
		/* Validate changes has saved */
		SuiteUtility.accessSuiteUtility().verifyToastContent("Changes have been saved successfully");
		/* validate New Criteria added */
		WebElement Criteria1 = SuiteUtility.accessSuiteUtility().getSpanElementText("Criteria1");
		flag = 0;
		if(Criteria1.isDisplayed()){
			flag = 1;
		}
		
		TLM.accessTLM().addReport("New Criteria is created.", 1, "EQ", 1, flag);
		
		/* TP_A_1144 */
		Testplan.accessTestplan().copyTestPlanUsingAPI("TP_A_1143", "Copy of TP_A_1143");
		/* Open copied Testplan */
		Testplan.accessTestplan().openTestplan("Copy of TP_A_1143");
		/* open Video Quality */
		TestplanNew.accessTestplanNew().editDescriptionAndMap("Container Description");
		/* Click on edit */
		TLM.accessTLM().addReport("Clcking on edit criteria button", 1, "EQ",
				WebUtilityNew.accessWebUtilityNew().clickElement(TestplanOR.getElement("EDITCRITERIA")),1);
		/* Validate New format IMF has been available in copy testplan */
		flag = 0;
		WebElement NewpackageIMF = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//th[contains(text(),'Package')]//following::option[@value='IMF']"));
		if(NewpackageIMF.isDisplayed()){
			flag = 1;
		}
		
		TLM.accessTLM().addReport("New format IMF has been available in copy testplan.", 1, "EQ", 1, flag);

}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		this.objBrowser.objTLM.addReport(" [ Testcase | cleanState ] : Execution initiated for TP_A_1143.", 1);
		/** Delete testplan.  */
		try
		{
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_A_1143");
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("Copy of TP_A_1143");
		}
		catch(Exception e){
			e.printStackTrace();}
		}
	
}
