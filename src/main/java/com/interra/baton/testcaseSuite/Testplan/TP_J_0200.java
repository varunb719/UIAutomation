package com.interra.baton.testcaseSuite.Testplan;
import java.util.HashMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.Testplan;
import com.interra.baton.library.appSpecificLib.TestplanNew;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class TP_J_0200 {
	public HashMap<String, String> attributeMap = null;
	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENERIO", "Check that if any changes done on global setting"
				+ " for thumbnails, same should be reflected in testplan settings");
		attributeMap.put("JIRA_ID", "NONE");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("SVN_REVISION", "NONE");
		attributeMap.put("TESTCASE_ID", "TP_J_0200");
	}

	public TP_J_0200(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}
	/**********************/
	/** Execute Test Case */
	/**********************/
	public final void executeTestcase(){
		
		/*** Create all format test plan or open Test plan (Manually Created) ***/
		/*** Open Global TestPlan setting  & Verify check of ThumbNails in Global TestPlan setting ***/
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0200");
		TLM.accessTLM().addReport(" [ TestCase | Execution ] : Execution initiated for TP_J_0200", 1);
		Navigator.navigateTo("Test Plan Settings");
		TestplanNew.accessTestplanNew().OpenSettingInGlobalTestPlanSetting("Video and Image settings");
		Browser.getBrowserInstance().delay(2);
		String Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		WebElement elem1 = null;
		TLM.accessTLM().addReport("[ Report | Thumbnails check in Global TestPlan is Selected ] :", 1, "EQ", elem.isSelected() ? 1 : 0 , 1);
		/*** Open any test plan in which thumbNails check is present && Verify thumNails check, let say in Test Plan: (TP_A_AllFormatTestPlan) ***/
		TestplanNew.accessTestplanNew().openTestplan("TP_J_0200");
		TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video and Image settings");
		/*** Checking ThumbNails State  ***/
		Xpath = "//tr[@nameofnode='Thumbnails']//span[text()='Inherit']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		Browser.getBrowserInstance().delay(2);
		Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
		elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("[Report | State is Inherit & Check is enabled]", 1, "EQ",
				elem.isDisplayed() && elem1.isSelected() ? 1 : 0, 1);
		/*** Disabling ThumbNails Check Box in Global Test Plan Settings  ***/
		Navigator.navigateTo("Test Plan Settings");
		TestplanNew.accessTestplanNew().OpenSettingInGlobalTestPlanSetting("Video and Image settings");
      	Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
      	elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
      	TLM.accessTLM().addReport("TP Settings : Thumbnail check already selected ", 1, "EQ",elem.isSelected()?1:0 , 1);
      	TLM.accessTLM().addReport("Disabling ThumbNails Check in Global Test Plan Settings", 1, "EQ", WebUtilityNew.accessWebUtilityNew().scrollIntoViewAndClickElement(elem), 1);
//      	SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
      	SuiteUtility.accessSuiteUtility().clickOnDivWithText("Save");
      	SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
      	/*** Opening a TestPlan in which ThumbNails is present && verifying both thumbNails check ***/
      	TestplanNew.accessTestplanNew().openTestplan("TP_J_0200");
      	TestplanNew.accessTestplanNew().OpenSettingInTestPlanSetting("Video and Image settings");
      	Xpath = "//tr[@nameofnode='Thumbnails']//span[text()='Inherit']";
		elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
		elem1 = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		Browser.getBrowserInstance().delay(2);
		TLM.accessTLM().addReport("[Report | State is Inherit & Check is Disabled (According to Global Test Plan Settings]", 1, "EQ",
				elem.isDisplayed() && !elem1.isSelected() ? 1: 0, 1);
	}

	/*********************
	 ** Clean the State **
	 *********************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_J_0200] :", 1);
		/*** Resetting Global test Plan Setting  ***/
		TLM.accessTLM().addReport("[ Report | Enabling global TestPlan Setting Thumbnails check]", 1);
		Navigator.navigateTo("Test Plan Settings");
		TestplanNew.accessTestplanNew().OpenSettingInGlobalTestPlanSetting("Video and Image settings");
		String Xpath = "//*[text()='Thumbnails']//following::input[@type='checkbox'][1]";
		WebElement elem = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(Xpath));
		TLM.accessTLM().addReport("Enabling Thumb Nails in Global Test Plan Setting ", 1, "EQ", WebUtilityNew.accessWebUtilityNew().clickElement(elem), 1);
		Browser.getBrowserInstance().delay(2);
		SuiteUtility.accessSuiteUtility().clickOnSpanTagWithText("Save");
		SuiteUtility.accessSuiteUtility().closeToastMessageDialog();
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0200");
	}
}