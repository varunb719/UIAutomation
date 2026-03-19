package com.interra.baton.testcaseSuite.Testplan;

import java.io.File;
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

public class TP_J_0217 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that while importing the verification report setting, it impact the testplan setting if override = False is set");
		attributeMap.put("JIRA_ID", "BTN-34075");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "TP_J_0217");
		attributeMap.put("SVN_REVISION", "93073");
	}

	public TP_J_0217(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);
	}

	/************************
	 * Execute the Testcase *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Report | executeTestcase ] : Execution initiated for TP_J_0217", 1);
		Testplan.accessTestplan().RemoveAndImportTestPlan("AllFormatTestPlan");
		Testplan.accessTestplan().copyTestPlanUsingAPI("AllFormatTestPlan", "TP_J_0217");
		Testplan.accessTestplan().openTestplan("TP_J_0217");
		/*** Select option Inherit for Compliance in Common settings ***/
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Frame Rate");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Inherit");
		/*** Select option Inherit for Compliance in MXF settings ***/
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("MXF settings");
		SuiteUtility.accessSuiteUtility().expandDropdownAfterText("Compliance");
		SuiteUtility.accessSuiteUtility().selectValueFromDropdownPopup("Inherit");
		/*** Click on Save Changes ***/
		TestplanNew.accessTestplanNew().clickOnSaveChanges();
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Verification Settings" + File.separator + "TP_J_0217.xml";
		TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Import Verification Settings");
		Testplan.accessTestplan().openTestplan("TP_J_0217");
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("Common settings");
		SuiteUtility.accessSuiteUtility().getCheckBoxAfterText("Frame Rate");
		int flag = 0;
		String xpath = "//span[text()='Frame Rate']//following::input[@value='59.97']";
		WebElement ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if (ele.getAttribute("value").contains("59.97"))
			flag++;
		Testplan.accessTestplan().OpenSettingInTestPlanSetting("MXF settings");
		xpath = "//span[text()='Compliance']//following::span[text()='AS-02 Compliance']";
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if (ele.getText().contains("AS-02 Compliance"))
			;
		flag++;
		TLM.accessTLM().addReport("[Report : TP_J_0217]: Test Plan Inherited  global verification setting", 1, "EQ",
				flag, 2);
		flag = 0;
		/*** checking settings for global settings ***/
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("Common settings");
		xpath = "//span[text()='Frame Rate']";
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		WebUtilityNew.accessWebUtilityNew().clickElement(ele);
		xpath = "//span[text()='Frame Rate']//following::input[@value='59.97']";
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if (ele.getAttribute("value").contains("59.97"))
			flag++;
		Testplan.accessTestplan().OpenSettingInGlobalTestPlanSetting("MXF settings");
		xpath = "//span[text()='Compliance']//following::span[text()='AS-02 Compliance']";
		ele = Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath(xpath));
		if (ele.getText().contains("Override"))
			;
		flag++;
		TLM.accessTLM().addReport(
				"[Report : TP_J_0217]: Global setting has been changed according to 2nd machine verification settings ",
				1, "EQ", flag, 2);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : cleanState initiated for TP_J_0217 ..... ", 1);
		/*** Import By Default Verification setting ***/
		Testplan.accessTestplan().RemoveTestPlanUsingAPI("TP_J_0217");
		Navigator.navigateTo("Verification Settings");
		Browser.getBrowserInstance().delay(5);
		String FilePath = SuiteUtility.accessSuiteUtility().getLocalDumpPath() + File.separator + "batonDump"
				+ File.separator + "Verification Settings" + File.separator + "Default Verification Setting.xml";
		TestplanNew.accessTestplanNew().ImportFile_On_Verification_Page(FilePath);
		SuiteUtility.accessSuiteUtility().CloseBatonPopupNewWithName("Import Verification Settings");
	}
}