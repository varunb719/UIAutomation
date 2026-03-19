package com.interra.baton.testcaseSuite.Testplan;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.sustainableLib.Browser;
import com.interra.baton.library.sustainableLib.ElementParser;

public class TP_I_0057 {

	private Browser objBrowser;
	public HashMap<String, String> attributeMap;

	public final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Check that 'Do not change override flag during test plan import' setting is displayed in Baton Systems Settings and able to save it");
		attributeMap.put("JIRA_ID", "BTN-34337");
		attributeMap.put("TESTCASE_ID", "TP_I_0057");
		attributeMap.put("SVN_REVISION", "92964");
		attributeMap.put("PRIORITY", "2");
	}

	public TP_I_0057(Browser browser) {
		initializeTestcase();
		TLM.accessTLM().setAttributes(attributeMap);
	}

	public final void executeTestcase() throws XmlRpcException {
		TLM.accessTLM().addReport("[ Report | Execution initiated for Test Case TP_I_0057 ]", 1);
		/*** Open Baton System Setting ***/
		Navigator.navigateTo("Baton System Settings");
		/*** clicking on Edit Button ***/
		Click_On_Edit();
		Browser.getBrowserInstance().delay(5);
		Set_Unset_Check(1);
		String toaster = SuiteUtility.accessSuiteUtility().getToasterMessage();
		Click_On_Save();
		int flag = toaster.contains(
				"You have chosen not to change override flag while importing a test plan into this system. Please make sure this system will always have global settings in sync with other system you want to import test plans from.")
						? 1
						: 0;
		TLM.accessTLM().addReport(
				"[ REPORT | TP_I_0057 ]: Warning is appear: You have chosen not to change override flag while importing a test plan into this system. Please make sure this system will always have global settings in sync with other system you want to import test plans from.",
				1, "EQ", flag, 1);
		/*** Clicking on Save Button ***/

	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport("[ Report | Clean State ]: Execution initiated for TP_I_0057", 1);
		Navigator.navigateTo("Baton System Settings");
		Click_On_Edit();
		Set_Unset_Check(0);
		Click_On_Save();
	}

	/*** clicking on Edit Button ***/
	public void Click_On_Edit() {
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Edit button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Edit"), 1);
		Browser.getBrowserInstance().delay(3);
	}

	/*** Click on Save Button ***/
	public void Click_On_Save() {
		Browser.getBrowserInstance().delay(10);
		WebElement wb = ElementParser.accessParser().processElementAsForm("BOTTOMBUTTON").getElementObj();
		TLM.accessTLM().addReport(" [ REPORT | TestCase ] : Clicked on Save button........", 1, "EQ",
				WebUtility.accessWebUtility().selectFormButton(null, "Save"), 1);
		Browser.getBrowserInstance().delay(3);
	}

	/*** Set and Unset Check box ***/
	public void Set_Unset_Check(int check) {
		/***
		 * Set/ Unset Check Box of "Do not change override flag during test plan import"
		 ***/
		JavascriptExecutor exc = (JavascriptExecutor) Browser.getBrowserInstance().getDriverInstance();
//        WebElement we =  Browser.getBrowserInstance().getDriverInstance().findElement(By.xpath("//input[@name = 'addDCPSetting']"));
		WebElement we = Browser.getBrowserInstance().getDriverInstance()
				.findElement(By.xpath("//button[@name = 'addDCPSetting']"));
		exc.executeScript("arguments[0].scrollIntoView();", we);
		WebElement ele = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Do not change override flag during test plan import");
		SuiteUtility.accessSuiteUtility().setCheckBox(ele, check);
	}
}
