package com.interra.baton.testcaseSuite.SystemSettings;

import java.util.HashMap;

import org.apache.xmlrpc.XmlRpcException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;

import com.interra.baton.controller.TLM;
import com.interra.baton.guiDataBase.CommonUtility;
import com.interra.baton.library.appSpecificLib.Navigator;
import com.interra.baton.library.appSpecificLib.SuiteUtility;
import com.interra.baton.library.appSpecificLib.WebUtility;
import com.interra.baton.library.appSpecificLib.WebUtilityNew;
import com.interra.baton.library.sustainableLib.Browser;

public class POS_GUI_BH036 {

	public HashMap<String, String> attributeMap;
	private Browser objBrowser;

	private final void initializeTestcase() {
		attributeMap = new HashMap<String, String>();
		attributeMap.put("SCENARIO",
				"Verify that the files are removed from checkers project folder after files are moved to the specfied location.");
		attributeMap.put("JIRA_ID", "BTN-32493");
		attributeMap.put("PRIORITY", "2");
		attributeMap.put("TESTCASE_ID", "POS_GUI_BH036");
		attributeMap.put("SVN_REVISION", "92642");
	}

	public POS_GUI_BH036(Browser browser) {
		objBrowser = browser;
		initializeTestcase();
		objBrowser.objTLM.setAttributes(attributeMap);

	}

	/************************
	 * Execute the Testcase
	 * 
	 * @throws XmlRpcException *
	 ************************/
	public final void executeTestcase() {
		TLM.accessTLM().addReport(" [ Testcase | executeTestcase ] : Execution initiated for POS_GUI_BH036", 1);
		/** Navigate to Baton System Settings under Setup **/
		Navigator.navigateTo("Baton System Settings");
		SuiteUtility.accessSuiteUtility().waitForPageLoading();
		Browser.getBrowserInstance().delay(5);
		WebUtility.accessWebUtility().selectFormButton(null, "Edit");

		/** Navigate to textbox for 'Delete retained files older than' **/
		WebElement elem = SuiteUtility.accessSuiteUtility()
				.getCheckBoxAfterText("Enable Retain downloaded content policy");
		JavascriptExecutor exc = (JavascriptExecutor) objBrowser.getDriverInstance();
		exc.executeScript("arguments[0].scrollIntoView();", elem);
		Browser.getBrowserInstance().delay(5);
		WebUtilityNew.accessWebUtilityNew().setCheckBoxUsingJavaScript(elem, exc, 1);

		/** Navigate to textbox to click such that popup appears. **/

		WebElement localdownload = CommonUtility.getElement("LOCAL_DOWNLOAD_INPUT");
		WebUtility.accessWebUtility().clickElement(localdownload);
		SuiteUtility.accessSuiteUtility().ClickOnAnyButtonOnBatonPopUp("Cancel");

		/** Navigate to textbox to click such that popup appears. **/
		Browser.getBrowserInstance().delay(5);
		int warning = 0;

		WebElement warningelement = CommonUtility.getElement("WARNING_SYMBOL");
		if (warningelement.isDisplayed()) {
			warning = 1;
		}
		TLM.accessTLM().addReport(
				"[REPORT | executeTestcase] : Warning symbol is displayed when location is not entered. ", 1, "EQ",
				warning, 1);
	}

	/*******************
	 * Clean the State *
	 *******************/
	public final void cleanState() {
		TLM.accessTLM().addReport(" [ MESS | cleanState ] : Execution initiated for POS_GUI_BH036", 1);
	}
}