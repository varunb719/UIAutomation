package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_J_0199 {
	public HashMap<String, String> attributeMap = null;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENERIO",
				"Check that new check is displayed to enable/disable thumbnails in testplan settings Note: Check for all supported browsers");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "1");
		attributeMap.put("SVN_REVISION", "89239");
		attributeMap.put("TESTCASE_ID", "TP_J_0199");
	}
	public TP_J_0199(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/************************/
	/*** Execute TestCase ***/
	/************************/
	public final void executeTestcase() {

		String Xpath = null;
		WebElement elem = null;
		WebElement elem1 = null;
		TLM.accessTLM().addReport(" [ TestCase | Execution ] : Execution initiated for TP_J_0199", 1);
		/*** Create all format test plan or open Test plan & Open Video & Image Setting  ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0199");
		TestplanNew.accessTestplanNew().openTestplan("TP_J_0199");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video and Image settings");
		/*** Checking ThumbNails State ***/
		Browser.getBrowserInstance().delay(2);
		Xpath = "//tr[@nameofnode='Thumbnails']//span[text()='Inherit']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
		elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[Report | State is Inherit & Check is enabled]", 1, "EQ",
				(elem.isDisplayed() && elem1.isSelected()) ? 1 : 0, 1);
		/*** Change the State from Inherit to Override ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Thumbnails");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Override");
		/*** Disable check & Save ***/
		TLM.accessTLM().addReport("[Report | Disabling Thumbnails check ]", 1, "EQ", WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath))), 1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		/*** Checking ThumbNails check (Should be Disabled) ***/
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[Report | Check is diabled and saved properly]", 1, "EQ", elem.isSelected() ? 1 : 0, 0);
		/***   Enabling check & save ***/
		TLM.accessTLM().addReport("[Report | Enabling Thumbnails check]", 1, "EQ", WebUtilityNew.accessWebUtilityNew()
				.clickElement(Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath))), 1);
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[Report | Check is Enable and saved properly]", 1, "EQ", elem.isSelected() ? 1 : 0, 1);
		/***  Not putting this code into Clean State as it will consume extra time  ***/
		/***  to change state of ThumbNails ***/
		/***  from override to inherit, Purpose : (To Make it default State)  ***/
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Thumbnails");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Inherit");
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		/***   Verifying Default State  ***/
		Xpath = "//tr[@nameofnode='Thumbnails']//span[text()='Inherit']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		Browser.getBrowserInstance().delay(2);
		Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
		elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[Report | Default State achieved ]", 1, "EQ", elem.isDisplayed() && elem1.isSelected() ? 1 : 0, 1);
	}
	/*********************
	 ** Clean the State **
	 *********************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[Report | Clean State ]: Execution initiated for TP_J_0199", 1);
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0199");
	}
}
